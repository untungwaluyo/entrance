package b3;

import C.c;
import E2.e;
import I2.D;
import L1.d;
import L8.h;
import M2.a;
import O2.b;
import android.app.Service;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.stetho.common.Utf8Charset;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.internal.measurement.A0;
import com.google.android.gms.internal.measurement.B0;
import com.google.android.gms.internal.measurement.C0524b1;
import com.google.android.gms.internal.measurement.C0529c1;
import com.google.android.gms.internal.measurement.C0539e1;
import com.google.android.gms.internal.measurement.C0544f1;
import com.google.android.gms.internal.measurement.C0559i1;
import com.google.android.gms.internal.measurement.C0564j1;
import com.google.android.gms.internal.measurement.C0569k1;
import com.google.android.gms.internal.measurement.C0576l3;
import com.google.android.gms.internal.measurement.C0581m3;
import com.google.android.gms.internal.measurement.C0600q2;
import com.google.android.gms.internal.measurement.C0603r1;
import com.google.android.gms.internal.measurement.C0608s1;
import com.google.android.gms.internal.measurement.C0613t1;
import com.google.android.gms.internal.measurement.C0642z0;
import com.google.android.gms.internal.measurement.M0;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.P0;
import com.google.android.gms.internal.measurement.U;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import y1.C1867d;
import y1.C1868e;

public final class K1 implements A0 {

    /* renamed from: K  reason: collision with root package name */
    public static volatile K1 f8225K;

    /* renamed from: A  reason: collision with root package name */
    public long f8226A;

    /* renamed from: B  reason: collision with root package name */
    public final HashMap f8227B;

    /* renamed from: C  reason: collision with root package name */
    public final HashMap f8228C;

    /* renamed from: D  reason: collision with root package name */
    public final HashMap f8229D;

    /* renamed from: E  reason: collision with root package name */
    public final HashMap f8230E = new HashMap();

    /* renamed from: F  reason: collision with root package name */
    public Y0 f8231F;

    /* renamed from: G  reason: collision with root package name */
    public String f8232G;

    /* renamed from: H  reason: collision with root package name */
    public t1 f8233H;

    /* renamed from: I  reason: collision with root package name */
    public long f8234I;

    /* renamed from: J  reason: collision with root package name */
    public final C1868e f8235J = new C1868e(this);

    /* renamed from: a  reason: collision with root package name */
    public final C0369l0 f8236a;

    /* renamed from: b  reason: collision with root package name */
    public final C0342c0 f8237b;

    /* renamed from: c  reason: collision with root package name */
    public C0377o f8238c;

    /* renamed from: d  reason: collision with root package name */
    public C0348e0 f8239d;

    /* renamed from: e  reason: collision with root package name */
    public A1 f8240e;

    /* renamed from: f  reason: collision with root package name */
    public C0341c f8241f;

    /* renamed from: g  reason: collision with root package name */
    public final C0342c0 f8242g;

    /* renamed from: h  reason: collision with root package name */
    public C0342c0 f8243h;

    /* renamed from: i  reason: collision with root package name */
    public C0382p1 f8244i;
    public final H1 j;

    /* renamed from: k  reason: collision with root package name */
    public C0360i0 f8245k;

    /* renamed from: l  reason: collision with root package name */
    public final C0389s0 f8246l;

    /* renamed from: m  reason: collision with root package name */
    public final AtomicBoolean f8247m = new AtomicBoolean(false);

    /* renamed from: n  reason: collision with root package name */
    public boolean f8248n;

    /* renamed from: o  reason: collision with root package name */
    public long f8249o;

    /* renamed from: p  reason: collision with root package name */
    public ArrayList f8250p;

    /* renamed from: q  reason: collision with root package name */
    public final LinkedList f8251q = new LinkedList();

    /* renamed from: r  reason: collision with root package name */
    public int f8252r;

    /* renamed from: s  reason: collision with root package name */
    public int f8253s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f8254t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f8255u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f8256v;

    /* renamed from: w  reason: collision with root package name */
    public FileLock f8257w;
    public FileChannel x;

    /* renamed from: y  reason: collision with root package name */
    public ArrayList f8258y;

    /* renamed from: z  reason: collision with root package name */
    public ArrayList f8259z;

    /* JADX WARNING: type inference failed for: r0v7, types: [b3.B1, b3.H1] */
    public K1(d dVar) {
        this.f8246l = C0389s0.r(dVar.f3693a, (U) null, (Long) null);
        this.f8226A = -1;
        this.j = new B1(this);
        C0342c0 c0Var = new C0342c0(this, 2);
        c0Var.o();
        this.f8242g = c0Var;
        C0342c0 c0Var2 = new C0342c0(this, 0);
        c0Var2.o();
        this.f8237b = c0Var2;
        C0369l0 l0Var = new C0369l0(this);
        l0Var.o();
        this.f8236a = l0Var;
        this.f8227B = new HashMap();
        this.f8228C = new HashMap();
        this.f8229D = new HashMap();
        c().v(new e(this, dVar));
    }

    public static K1 B(Service service) {
        D.g(service);
        D.g(service.getApplicationContext());
        if (f8225K == null) {
            synchronized (K1.class) {
                try {
                    if (f8225K == null) {
                        f8225K = new K1(new d(service));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8225K;
    }

    public static final void C(C0524b1 b1Var, String str) {
        List h5 = b1Var.h();
        for (int i6 = 0; i6 < h5.size(); i6++) {
            if (str.equals(((C0544f1) h5.get(i6)).q())) {
                b1Var.b();
                ((C0529c1) b1Var.f13543b).E(i6);
                return;
            }
        }
    }

    public static String K(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (!((List) entry.getValue()).isEmpty()) {
                    return (String) ((List) entry.getValue()).get(0);
                }
                return null;
            }
        }
        return null;
    }

    public static final boolean Q(R1 r12) {
        if (!TextUtils.isEmpty(r12.f8353b)) {
            return true;
        }
        return false;
    }

    public static final void R(C0564j1 j1Var) {
        j1Var.b();
        ((C0569k1) j1Var.f13543b).h0(Long.MAX_VALUE);
        j1Var.b();
        ((C0569k1) j1Var.f13543b).i0(Long.MIN_VALUE);
        for (int i6 = 0; i6 < j1Var.Y(); i6++) {
            C0529c1 T1 = ((C0569k1) j1Var.f13543b).T1(i6);
            if (T1.u() < ((C0569k1) j1Var.f13543b).a2()) {
                long u9 = T1.u();
                j1Var.b();
                ((C0569k1) j1Var.f13543b).h0(u9);
            }
            if (T1.u() > ((C0569k1) j1Var.f13543b).c2()) {
                long u10 = T1.u();
                j1Var.b();
                ((C0569k1) j1Var.f13543b).i0(u10);
            }
        }
    }

    public static final void S(F1 f12) {
        if (f12 == null) {
            throw new IllegalStateException("Upload Component not created");
        } else if (!f12.f8087d) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(f12.getClass())));
        }
    }

    public static final Boolean T(R1 r12) {
        Boolean bool = r12.f8366p;
        String str = r12.f8349C;
        if (!TextUtils.isEmpty(str)) {
            int ordinal = ((B0) C1867d.J(str).f24375b).ordinal();
            if (ordinal == 0 || ordinal == 1) {
                return null;
            }
            if (ordinal == 2) {
                return Boolean.TRUE;
            }
            if (ordinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    public static final void c0(C0524b1 b1Var, int i6, String str) {
        List h5 = b1Var.h();
        int i9 = 0;
        while (i9 < h5.size()) {
            if (!"_err".equals(((C0544f1) h5.get(i9)).q())) {
                i9++;
            } else {
                return;
            }
        }
        C0539e1 B9 = C0544f1.B();
        B9.h("_err");
        B9.j((long) i6);
        C0539e1 B10 = C0544f1.B();
        B10.h("_ev");
        B10.i(str);
        b1Var.j((C0544f1) B9.e());
        b1Var.j((C0544f1) B10.e());
    }

    public final void A() {
        c().m();
        k0();
        if (!this.f8248n) {
            this.f8248n = true;
            c().m();
            FileLock fileLock = this.f8257w;
            C0389s0 s0Var = this.f8246l;
            if (fileLock == null || !fileLock.isValid()) {
                ((C0389s0) this.f8238c.f2148b).getClass();
                try {
                    FileChannel channel = new RandomAccessFile(new File(new File(s0Var.f8732a.getFilesDir(), "google_app_measurement.db").getPath()), "rw").getChannel();
                    this.x = channel;
                    FileLock tryLock = channel.tryLock();
                    this.f8257w = tryLock;
                    if (tryLock != null) {
                        a().f8428o.a("Storage concurrent access okay");
                    } else {
                        a().f8421g.a("Storage concurrent data access panic");
                        return;
                    }
                } catch (FileNotFoundException e9) {
                    a().f8421g.b(e9, "Failed to acquire storage lock");
                    return;
                } catch (IOException e10) {
                    a().f8421g.b(e10, "Failed to access storage lock file");
                    return;
                } catch (OverlappingFileLockException e11) {
                    a().j.b(e11, "Storage lock already acquired");
                    return;
                }
            } else {
                a().f8428o.a("Storage concurrent access okay");
            }
            FileChannel fileChannel = this.x;
            c().m();
            int i6 = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                a().f8421g.a("Bad channel to read from");
            } else {
                ByteBuffer allocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0);
                    int read = fileChannel.read(allocate);
                    if (read == 4) {
                        allocate.flip();
                        i6 = allocate.getInt();
                    } else if (read != -1) {
                        a().j.b(Integer.valueOf(read), "Unexpected data length. Bytes read");
                    }
                } catch (IOException e12) {
                    a().f8421g.b(e12, "Failed to read from channel");
                }
            }
            P q5 = s0Var.q();
            q5.n();
            int i9 = q5.f8302f;
            c().m();
            if (i6 > i9) {
                Y a3 = a();
                a3.f8421g.c(Integer.valueOf(i6), Integer.valueOf(i9), "Panic: can't downgrade version. Previous, current version");
            } else if (i6 < i9) {
                FileChannel fileChannel2 = this.x;
                c().m();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    a().f8421g.a("Bad channel to read from");
                } else {
                    ByteBuffer allocate2 = ByteBuffer.allocate(4);
                    allocate2.putInt(i9);
                    allocate2.flip();
                    try {
                        fileChannel2.truncate(0);
                        fileChannel2.write(allocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            a().f8421g.b(Long.valueOf(fileChannel2.size()), "Error writing to channel. Bytes written");
                        }
                        Y a7 = a();
                        a7.f8428o.c(Integer.valueOf(i6), Integer.valueOf(i9), "Storage version upgraded. Previous, current version");
                        return;
                    } catch (IOException e13) {
                        a().f8421g.b(e13, "Failed to write to channel");
                    }
                }
                Y a9 = a();
                a9.f8421g.c(Integer.valueOf(i6), Integer.valueOf(i9), "Storage version upgrade failed. Previous, current version");
            }
        }
    }

    public final int D(String str, h hVar) {
        B0 q5;
        C0369l0 l0Var = this.f8236a;
        B0 H8 = l0Var.H(str);
        D0 d02 = D0.AD_PERSONALIZATION;
        if (H8 == null) {
            hVar.I(d02, C0356h.FAILSAFE);
            return 1;
        }
        C0377o oVar = this.f8238c;
        S(oVar);
        C0345d0 q02 = oVar.q0(str);
        if (q02 != null) {
            C1867d J9 = C1867d.J(q02.s());
            if (((B0) J9.f24375b) == B0.POLICY && (q5 = l0Var.q(str, d02)) != B0.UNINITIALIZED) {
                hVar.I(d02, C0356h.REMOTE_ENFORCED_DEFAULT);
                if (q5 == B0.GRANTED) {
                    return 0;
                }
                return 1;
            }
        }
        hVar.I(d02, C0356h.REMOTE_DEFAULT);
        if (l0Var.G(str, d02)) {
            return 0;
        }
        return 1;
    }

    public final HashMap E(C0529c1 c1Var) {
        Serializable B9;
        HashMap hashMap = new HashMap();
        i0();
        HashMap hashMap2 = new HashMap();
        for (C0544f1 f1Var : c1Var.p()) {
            if (f1Var.q().startsWith("gad_") && (B9 = C0342c0.B(f1Var)) != null) {
                hashMap2.put(f1Var.q(), B9);
            }
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            hashMap.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return hashMap;
    }

    public final void F() {
        c().m();
        if (!this.f8251q.isEmpty()) {
            if (this.f8233H == null) {
                this.f8233H = new t1(this, (A0) this.f8246l);
            }
            if (this.f8233H.f8690c == 0) {
                e().getClass();
                long max = Math.max(0, ((long) ((Integer) H.f8103C0.a((Object) null)).intValue()) - (SystemClock.elapsedRealtime() - this.f8234I));
                Y a3 = a();
                a3.f8428o.b(Long.valueOf(max), "Scheduling notify next app runnable, delay in ms");
                if (this.f8233H == null) {
                    this.f8233H = new t1(this, (A0) this.f8246l);
                }
                this.f8233H.b(max);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:296:0x097d, code lost:
        if (((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).G0() < d0().u(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), b3.H.f8181m0)) goto L_0x0b0a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x097f, code lost:
        r6 = d0().u(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), b3.H.z0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x0991, code lost:
        r10 = r1.f8251q;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0999, code lost:
        if (r6 <= 0) goto L_0x0a71;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:?, code lost:
        r18 = r2;
        r15 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x09bf, code lost:
        if (f0().s0(f(), ((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), false, false, false, true).f8624g <= ((long) r6)) goto L_0x09da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x09c1, code lost:
        r1 = com.google.android.gms.internal.measurement.C0544f1.B();
        r1.h("_tnr");
        r1.j(1);
        r5.j((com.google.android.gms.internal.measurement.C0544f1) r1.e());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x09ec, code lost:
        if (d0().w(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), b3.H.f8134S0) == false) goto L_0x0a0a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x09ee, code lost:
        r1 = j0().f0();
        r2 = com.google.android.gms.internal.measurement.C0544f1.B();
        r2.h("_tu");
        r2.i(r1);
        r5.j((com.google.android.gms.internal.measurement.C0544f1) r2.e());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x0a0a, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x0a0b, code lost:
        r2 = com.google.android.gms.internal.measurement.C0544f1.B();
        r2.h("_tr");
        r2.j(1);
        r5.j((com.google.android.gms.internal.measurement.C0544f1) r2.e());
        r1 = i0().N(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), r9, r5, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:309:0x0a30, code lost:
        if (r1 == null) goto L_0x0b0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:0x0a32, code lost:
        a().t().c(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), r1.f8839a, "Generated trigger URI. appId, uri");
        f0().S(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x0a62, code lost:
        if (r10.contains(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p()) != false) goto L_0x0b0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x0a64, code lost:
        r10.add(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:313:0x0a71, code lost:
        r18 = r2;
        r15 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:314:0x0a86, code lost:
        if (d0().w(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), b3.H.f8134S0) == false) goto L_0x0aa4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:315:0x0a88, code lost:
        r1 = j0().f0();
        r2 = com.google.android.gms.internal.measurement.C0544f1.B();
        r2.h("_tu");
        r2.i(r1);
        r5.j((com.google.android.gms.internal.measurement.C0544f1) r2.e());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:316:0x0aa4, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:317:0x0aa5, code lost:
        r2 = com.google.android.gms.internal.measurement.C0544f1.B();
        r2.h("_tr");
        r2.j(1);
        r5.j((com.google.android.gms.internal.measurement.C0544f1) r2.e());
        r1 = i0().N(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), r9, r5, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:318:0x0aca, code lost:
        if (r1 == null) goto L_0x0b0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x0acc, code lost:
        a().t().c(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), r1.f8839a, "Generated trigger URI. appId, uri");
        f0().S(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p(), r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:320:0x0afc, code lost:
        if (r10.contains(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p()) != false) goto L_0x0b0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:321:0x0afe, code lost:
        r10.add(((com.google.android.gms.internal.measurement.C0569k1) r8.f3689b).p());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:322:0x0b0a, code lost:
        r18 = r2;
        r15 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:323:0x0b0d, code lost:
        r9.Z(r3, (com.google.android.gms.internal.measurement.C0529c1) r5.e());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0150, code lost:
        if (r9.equals("ecommerce_purchase") == false) goto L_0x0189;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x03ca A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x03f1 A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0401 A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0420 A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x043b A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x0508 A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0559 A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x05b5 A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x06dd A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x0ca2 A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:406:0x0cf0 A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:409:0x0d1c A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x019b A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:599:0x02cc A[EDGE_INSN: B:599:0x02cc->B:89:0x02cc ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x021e A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x025b A[SYNTHETIC, Splitter:B:80:0x025b] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x02fe A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x035b A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0361 A[Catch:{ all -> 0x0b2a, all -> 0x011b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean G(long r50, java.lang.String r52) {
        /*
            r49 = this;
            r1 = r49
            java.lang.String r4 = "1"
            java.lang.String r5 = "_ai"
            java.lang.String r6 = "purchase"
            java.lang.String r7 = "items"
            b3.o r8 = r49.f0()
            r8.a0()
            L1.c r8 = new L1.c     // Catch:{ all -> 0x011b }
            r8.<init>(r1)     // Catch:{ all -> 0x011b }
            b3.o r9 = r49.f0()     // Catch:{ all -> 0x011b }
            long r13 = r1.f8226A     // Catch:{ all -> 0x011b }
            r10 = r52
            r11 = r50
            r15 = r8
            r9.Y(r10, r11, r13, r15)     // Catch:{ all -> 0x011b }
            java.lang.Object r9 = r8.f3691d     // Catch:{ all -> 0x011b }
            java.util.ArrayList r9 = (java.util.ArrayList) r9     // Catch:{ all -> 0x011b }
            if (r9 == 0) goto L_0x0030
            boolean r9 = r9.isEmpty()     // Catch:{ all -> 0x011b }
            if (r9 == 0) goto L_0x0033
        L_0x0030:
            r6 = 0
            goto L_0x10d2
        L_0x0033:
            java.lang.Object r9 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r9 = (com.google.android.gms.internal.measurement.C0569k1) r9     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g2 r9 = r9.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.j1 r9 = (com.google.android.gms.internal.measurement.C0564j1) r9     // Catch:{ all -> 0x011b }
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r11 = r9.f13543b     // Catch:{ all -> 0x10cf }
            com.google.android.gms.internal.measurement.k1 r11 = (com.google.android.gms.internal.measurement.C0569k1) r11     // Catch:{ all -> 0x10cf }
            r11.a0()     // Catch:{ all -> 0x10cf }
            r10 = -1
            r11 = -1
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
        L_0x0051:
            java.lang.Object r2 = r8.f3691d     // Catch:{ all -> 0x011b }
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch:{ all -> 0x011b }
            int r2 = r2.size()     // Catch:{ all -> 0x011b }
            java.lang.String r3 = "_et"
            r52 = r15
            java.lang.String r15 = "_fr"
            r19 = r13
            java.lang.String r13 = "_e"
            r20 = r7
            b3.s0 r7 = r1.f8246l
            r21 = r11
            java.lang.String r11 = "_c"
            r22 = r9
            r23 = r10
            if (r12 >= r2) goto L_0x0708
            java.lang.Object r2 = r8.f3691d     // Catch:{ all -> 0x011b }
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r2.get(r12)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r2 = (com.google.android.gms.internal.measurement.C0529c1) r2     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g2 r2 = r2.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.b1 r2 = (com.google.android.gms.internal.measurement.C0524b1) r2     // Catch:{ all -> 0x011b }
            b3.l0 r9 = r49.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r10 = (com.google.android.gms.internal.measurement.C0569k1) r10     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r10.p()     // Catch:{ all -> 0x011b }
            r26 = r12
            java.lang.String r12 = r2.l()     // Catch:{ all -> 0x011b }
            boolean r9 = r9.B(r10, r12)     // Catch:{ all -> 0x011b }
            java.lang.String r10 = "_err"
            if (r9 == 0) goto L_0x0134
            b3.Y r3 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r3 = r3.r()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = "Dropping blocked raw event. appId"
            java.lang.Object r11 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r11 = (com.google.android.gms.internal.measurement.C0569k1) r11     // Catch:{ all -> 0x011b }
            java.lang.String r11 = r11.p()     // Catch:{ all -> 0x011b }
            b3.X r11 = b3.Y.u(r11)     // Catch:{ all -> 0x011b }
            b3.T r7 = r7.m()     // Catch:{ all -> 0x011b }
            java.lang.String r12 = r2.l()     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.a(r12)     // Catch:{ all -> 0x011b }
            r3.c(r11, r7, r9)     // Catch:{ all -> 0x011b }
            b3.l0 r3 = r49.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r7 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r7 = (com.google.android.gms.internal.measurement.C0569k1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.p()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = "measurement.upload.blacklist_internal"
            java.lang.String r3 = r3.b(r7, r9)     // Catch:{ all -> 0x011b }
            boolean r3 = r4.equals(r3)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x011d
            b3.l0 r3 = r49.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r7 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r7 = (com.google.android.gms.internal.measurement.C0569k1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.p()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = "measurement.upload.blacklist_public"
            java.lang.String r3 = r3.b(r7, r9)     // Catch:{ all -> 0x011b }
            boolean r3 = r4.equals(r3)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x00f1
            goto L_0x011d
        L_0x00f1:
            java.lang.String r3 = r2.l()     // Catch:{ all -> 0x011b }
            boolean r3 = r10.equals(r3)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x011d
            r49.j0()     // Catch:{ all -> 0x011b }
            y1.e r3 = r1.f8235J     // Catch:{ all -> 0x011b }
            java.lang.Object r7 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r7 = (com.google.android.gms.internal.measurement.C0569k1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r28 = r7.p()     // Catch:{ all -> 0x011b }
            java.lang.String r30 = "_ev"
            java.lang.String r31 = r2.l()     // Catch:{ all -> 0x011b }
            r32 = 0
            r29 = 11
            r27 = r3
            b3.P1.C(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x011b }
            goto L_0x011d
        L_0x0118:
            r2 = r0
            goto L_0x10e2
        L_0x011b:
            r0 = move-exception
            goto L_0x0118
        L_0x011d:
            r15 = r52
            r27 = r4
            r29 = r5
            r30 = r6
            r13 = r19
            r7 = r20
            r11 = r21
            r9 = r22
            r21 = r23
            r10 = r26
            r2 = 1
            goto L_0x06fc
        L_0x0134:
            java.lang.String r9 = r2.l()     // Catch:{ all -> 0x011b }
            boolean r12 = r9.equals(r6)     // Catch:{ all -> 0x011b }
            r27 = r4
            java.lang.String r4 = "ecommerce_purchase"
            r28 = r3
            java.lang.String r3 = "_iap"
            if (r12 != 0) goto L_0x0152
            boolean r12 = r9.equals(r3)     // Catch:{ all -> 0x011b }
            if (r12 != 0) goto L_0x0152
            boolean r9 = r9.equals(r4)     // Catch:{ all -> 0x011b }
            if (r9 == 0) goto L_0x0189
        L_0x0152:
            com.google.android.gms.internal.measurement.e1 r9 = com.google.android.gms.internal.measurement.C0544f1.B()     // Catch:{ all -> 0x011b }
            java.lang.String r12 = "_ct"
            r9.h(r12)     // Catch:{ all -> 0x011b }
            if (r14 != 0) goto L_0x017a
            java.lang.Object r12 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r12 = (com.google.android.gms.internal.measurement.C0569k1) r12     // Catch:{ all -> 0x011b }
            java.lang.String r12 = r12.p()     // Catch:{ all -> 0x011b }
            boolean r14 = r1.P(r12, r6)     // Catch:{ all -> 0x011b }
            if (r14 == 0) goto L_0x017a
            boolean r3 = r1.P(r12, r3)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x017a
            boolean r3 = r1.P(r12, r4)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x017a
            java.lang.String r3 = "new"
            goto L_0x017c
        L_0x017a:
            java.lang.String r3 = "returning"
        L_0x017c:
            r9.i(r3)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r9.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r3 = (com.google.android.gms.internal.measurement.C0544f1) r3     // Catch:{ all -> 0x011b }
            r2.j(r3)     // Catch:{ all -> 0x011b }
            r14 = 1
        L_0x0189:
            java.lang.String r3 = r2.l()     // Catch:{ all -> 0x011b }
            java.lang.String[] r4 = b3.F0.f8079c     // Catch:{ all -> 0x011b }
            java.lang.String[] r9 = b3.F0.f8077a     // Catch:{ all -> 0x011b }
            java.lang.String r4 = b3.F0.g(r5, r4, r9)     // Catch:{ all -> 0x011b }
            boolean r3 = r3.equals(r4)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0208
            r2.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r3 = (com.google.android.gms.internal.measurement.C0529c1) r3     // Catch:{ all -> 0x011b }
            r3.F(r5)     // Catch:{ all -> 0x011b }
            b3.Y r3 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r3 = r3.t()     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Renaming ad_impression to _ai"
            r3.a(r4)     // Catch:{ all -> 0x011b }
            b3.Y r3 = r49.a()     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.w()     // Catch:{ all -> 0x011b }
            r4 = 5
            boolean r3 = android.util.Log.isLoggable(r3, r4)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0208
            r3 = 0
        L_0x01c2:
            com.google.android.gms.internal.measurement.h2 r4 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r4 = (com.google.android.gms.internal.measurement.C0529c1) r4     // Catch:{ all -> 0x011b }
            int r4 = r4.q()     // Catch:{ all -> 0x011b }
            if (r3 >= r4) goto L_0x0208
            java.lang.String r4 = "ad_platform"
            com.google.android.gms.internal.measurement.f1 r9 = r2.i(r3)     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.q()     // Catch:{ all -> 0x011b }
            boolean r4 = r4.equals(r9)     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x0205
            com.google.android.gms.internal.measurement.f1 r4 = r2.i(r3)     // Catch:{ all -> 0x011b }
            java.lang.String r4 = r4.s()     // Catch:{ all -> 0x011b }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x011b }
            if (r4 != 0) goto L_0x0205
            java.lang.String r4 = "admob"
            com.google.android.gms.internal.measurement.f1 r9 = r2.i(r3)     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.s()     // Catch:{ all -> 0x011b }
            boolean r4 = r4.equalsIgnoreCase(r9)     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x0205
            b3.Y r4 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r4 = r4.f8425l     // Catch:{ all -> 0x011b }
            java.lang.String r9 = "AdMob ad impression logged from app. Potentially duplicative."
            r4.a(r9)     // Catch:{ all -> 0x011b }
        L_0x0205:
            r4 = 1
            int r3 = r3 + r4
            goto L_0x01c2
        L_0x0208:
            b3.l0 r3 = r49.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r4 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r4 = (com.google.android.gms.internal.measurement.C0569k1) r4     // Catch:{ all -> 0x011b }
            java.lang.String r4 = r4.p()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r2.l()     // Catch:{ all -> 0x011b }
            boolean r3 = r3.C(r4, r9)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x023a
            r49.i0()     // Catch:{ all -> 0x011b }
            java.lang.String r4 = r2.l()     // Catch:{ all -> 0x011b }
            I2.D.d(r4)     // Catch:{ all -> 0x011b }
            int r9 = r4.hashCode()     // Catch:{ all -> 0x011b }
            r12 = 95027(0x17333, float:1.33161E-40)
            if (r9 == r12) goto L_0x0232
            goto L_0x0240
        L_0x0232:
            java.lang.String r9 = "_ui"
            boolean r4 = r4.equals(r9)
            if (r4 == 0) goto L_0x0240
        L_0x023a:
            r29 = r5
            r4 = 0
            r9 = 0
            r12 = 0
            goto L_0x024d
        L_0x0240:
            r29 = r5
            r30 = r6
            r32 = r14
            r31 = r15
            r3 = 0
            r15 = r52
            goto L_0x0439
        L_0x024d:
            com.google.android.gms.internal.measurement.h2 r5 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r5 = (com.google.android.gms.internal.measurement.C0529c1) r5     // Catch:{ all -> 0x011b }
            int r5 = r5.q()     // Catch:{ all -> 0x011b }
            r30 = r6
            java.lang.String r6 = "_r"
            if (r4 >= r5) goto L_0x02cc
            com.google.android.gms.internal.measurement.f1 r5 = r2.i(r4)     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.q()     // Catch:{ all -> 0x011b }
            boolean r5 = r11.equals(r5)     // Catch:{ all -> 0x011b }
            if (r5 == 0) goto L_0x028f
            com.google.android.gms.internal.measurement.f1 r5 = r2.i(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g2 r5 = r5.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r5 = (com.google.android.gms.internal.measurement.C0539e1) r5     // Catch:{ all -> 0x011b }
            r32 = r14
            r31 = r15
            r14 = 1
            r5.j(r14)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r5 = (com.google.android.gms.internal.measurement.C0544f1) r5     // Catch:{ all -> 0x011b }
            r2.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r6 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r6 = (com.google.android.gms.internal.measurement.C0529c1) r6     // Catch:{ all -> 0x011b }
            r6.A(r4, r5)     // Catch:{ all -> 0x011b }
            r5 = 1
            r9 = 1
            goto L_0x02c4
        L_0x028f:
            r32 = r14
            r31 = r15
            com.google.android.gms.internal.measurement.f1 r5 = r2.i(r4)     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.q()     // Catch:{ all -> 0x011b }
            boolean r5 = r6.equals(r5)     // Catch:{ all -> 0x011b }
            if (r5 == 0) goto L_0x02c3
            com.google.android.gms.internal.measurement.f1 r5 = r2.i(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g2 r5 = r5.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r5 = (com.google.android.gms.internal.measurement.C0539e1) r5     // Catch:{ all -> 0x011b }
            r14 = 1
            r5.j(r14)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r5 = (com.google.android.gms.internal.measurement.C0544f1) r5     // Catch:{ all -> 0x011b }
            r2.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r6 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r6 = (com.google.android.gms.internal.measurement.C0529c1) r6     // Catch:{ all -> 0x011b }
            r6.A(r4, r5)     // Catch:{ all -> 0x011b }
            r5 = 1
            r12 = 1
            goto L_0x02c4
        L_0x02c3:
            r5 = 1
        L_0x02c4:
            int r4 = r4 + r5
            r6 = r30
            r15 = r31
            r14 = r32
            goto L_0x024d
        L_0x02cc:
            r32 = r14
            r31 = r15
            if (r9 != 0) goto L_0x02fc
            if (r3 == 0) goto L_0x02fc
            b3.Y r4 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r4 = r4.t()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Marking event as conversion"
            b3.T r9 = r7.m()     // Catch:{ all -> 0x011b }
            java.lang.String r14 = r2.l()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.a(r14)     // Catch:{ all -> 0x011b }
            r4.b(r9, r5)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r4 = com.google.android.gms.internal.measurement.C0544f1.B()     // Catch:{ all -> 0x011b }
            r4.h(r11)     // Catch:{ all -> 0x011b }
            r14 = 1
            r4.j(r14)     // Catch:{ all -> 0x011b }
            r2.k(r4)     // Catch:{ all -> 0x011b }
        L_0x02fc:
            if (r12 != 0) goto L_0x0326
            b3.Y r4 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r4 = r4.t()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Marking event as real-time"
            b3.T r7 = r7.m()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r2.l()     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.a(r9)     // Catch:{ all -> 0x011b }
            r4.b(r7, r5)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r4 = com.google.android.gms.internal.measurement.C0544f1.B()     // Catch:{ all -> 0x011b }
            r4.h(r6)     // Catch:{ all -> 0x011b }
            r14 = 1
            r4.j(r14)     // Catch:{ all -> 0x011b }
            r2.k(r4)     // Catch:{ all -> 0x011b }
        L_0x0326:
            b3.o r33 = r49.f0()     // Catch:{ all -> 0x011b }
            long r34 = r49.f()     // Catch:{ all -> 0x011b }
            java.lang.Object r4 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r4 = (com.google.android.gms.internal.measurement.C0569k1) r4     // Catch:{ all -> 0x011b }
            java.lang.String r36 = r4.p()     // Catch:{ all -> 0x011b }
            r37 = 0
            r38 = 1
            r39 = 0
            r40 = 0
            b3.k r4 = r33.s0(r34, r36, r37, r38, r39, r40)     // Catch:{ all -> 0x011b }
            long r4 = r4.f8622e     // Catch:{ all -> 0x011b }
            b3.g r7 = r49.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r9 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r9 = (com.google.android.gms.internal.measurement.C0569k1) r9     // Catch:{ all -> 0x011b }
            java.lang.String r9 = r9.p()     // Catch:{ all -> 0x011b }
            b3.G r12 = b3.H.f8186p     // Catch:{ all -> 0x011b }
            int r7 = r7.u(r9, r12)     // Catch:{ all -> 0x011b }
            long r14 = (long) r7     // Catch:{ all -> 0x011b }
            int r7 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r7 <= 0) goto L_0x0361
            C(r2, r6)     // Catch:{ all -> 0x011b }
            r15 = r52
            goto L_0x0362
        L_0x0361:
            r15 = 1
        L_0x0362:
            java.lang.String r4 = r2.l()     // Catch:{ all -> 0x011b }
            boolean r4 = b3.P1.l0(r4)     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x0439
            if (r3 == 0) goto L_0x0439
            b3.o r33 = r49.f0()     // Catch:{ all -> 0x011b }
            long r34 = r49.f()     // Catch:{ all -> 0x011b }
            java.lang.Object r4 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r4 = (com.google.android.gms.internal.measurement.C0569k1) r4     // Catch:{ all -> 0x011b }
            java.lang.String r36 = r4.p()     // Catch:{ all -> 0x011b }
            r37 = 1
            r38 = 0
            r39 = 0
            r40 = 0
            b3.k r4 = r33.s0(r34, r36, r37, r38, r39, r40)     // Catch:{ all -> 0x011b }
            long r4 = r4.f8620c     // Catch:{ all -> 0x011b }
            b3.g r6 = r49.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r7 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r7 = (com.google.android.gms.internal.measurement.C0569k1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.p()     // Catch:{ all -> 0x011b }
            b3.G r9 = b3.H.f8184o     // Catch:{ all -> 0x011b }
            int r6 = r6.u(r7, r9)     // Catch:{ all -> 0x011b }
            long r6 = (long) r6     // Catch:{ all -> 0x011b }
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L_0x0439
            b3.Y r4 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r4 = r4.r()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Too many conversions. Not logging as conversion. appId"
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            b3.X r6 = b3.Y.u(r6)     // Catch:{ all -> 0x011b }
            r4.b(r6, r5)     // Catch:{ all -> 0x011b }
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = -1
        L_0x03c0:
            com.google.android.gms.internal.measurement.h2 r9 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r9 = (com.google.android.gms.internal.measurement.C0529c1) r9     // Catch:{ all -> 0x011b }
            int r9 = r9.q()     // Catch:{ all -> 0x011b }
            if (r5 >= r9) goto L_0x03ef
            com.google.android.gms.internal.measurement.f1 r9 = r2.i(r5)     // Catch:{ all -> 0x011b }
            java.lang.String r12 = r9.q()     // Catch:{ all -> 0x011b }
            boolean r12 = r11.equals(r12)     // Catch:{ all -> 0x011b }
            if (r12 == 0) goto L_0x03e1
            com.google.android.gms.internal.measurement.g2 r4 = r9.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r4 = (com.google.android.gms.internal.measurement.C0539e1) r4     // Catch:{ all -> 0x011b }
            r7 = r5
        L_0x03df:
            r9 = 1
            goto L_0x03ed
        L_0x03e1:
            java.lang.String r9 = r9.q()     // Catch:{ all -> 0x011b }
            boolean r9 = r10.equals(r9)     // Catch:{ all -> 0x011b }
            if (r9 == 0) goto L_0x03df
            r6 = 1
            goto L_0x03df
        L_0x03ed:
            int r5 = r5 + r9
            goto L_0x03c0
        L_0x03ef:
            if (r6 == 0) goto L_0x03ff
            if (r4 == 0) goto L_0x03fe
            r2.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r4 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r4 = (com.google.android.gms.internal.measurement.C0529c1) r4     // Catch:{ all -> 0x011b }
            r4.E(r7)     // Catch:{ all -> 0x011b }
            goto L_0x0439
        L_0x03fe:
            r4 = 0
        L_0x03ff:
            if (r4 == 0) goto L_0x0420
            com.google.android.gms.internal.measurement.g2 r4 = r4.clone()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r4 = (com.google.android.gms.internal.measurement.C0539e1) r4     // Catch:{ all -> 0x011b }
            r4.h(r10)     // Catch:{ all -> 0x011b }
            r5 = 10
            r4.j(r5)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r4 = r4.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r4 = (com.google.android.gms.internal.measurement.C0544f1) r4     // Catch:{ all -> 0x011b }
            r2.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r5 = (com.google.android.gms.internal.measurement.C0529c1) r5     // Catch:{ all -> 0x011b }
            r5.A(r7, r4)     // Catch:{ all -> 0x011b }
            goto L_0x0439
        L_0x0420:
            b3.Y r4 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r4 = r4.q()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Did not find conversion parameter. appId"
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            b3.X r6 = b3.Y.u(r6)     // Catch:{ all -> 0x011b }
            r4.b(r6, r5)     // Catch:{ all -> 0x011b }
        L_0x0439:
            if (r3 == 0) goto L_0x04fc
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x011b }
            java.util.List r4 = r2.h()     // Catch:{ all -> 0x011b }
            r3.<init>(r4)     // Catch:{ all -> 0x011b }
            r4 = 0
            r5 = -1
            r6 = -1
        L_0x0447:
            int r7 = r3.size()     // Catch:{ all -> 0x011b }
            java.lang.String r9 = "currency"
            java.lang.String r10 = "value"
            if (r4 >= r7) goto L_0x0478
            java.lang.Object r7 = r3.get(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r7 = (com.google.android.gms.internal.measurement.C0544f1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.q()     // Catch:{ all -> 0x011b }
            boolean r7 = r10.equals(r7)     // Catch:{ all -> 0x011b }
            if (r7 == 0) goto L_0x0464
            r5 = r4
        L_0x0462:
            r7 = 1
            goto L_0x0476
        L_0x0464:
            java.lang.Object r7 = r3.get(r4)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r7 = (com.google.android.gms.internal.measurement.C0544f1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r7.q()     // Catch:{ all -> 0x011b }
            boolean r7 = r9.equals(r7)     // Catch:{ all -> 0x011b }
            if (r7 == 0) goto L_0x0462
            r6 = r4
            goto L_0x0462
        L_0x0476:
            int r4 = r4 + r7
            goto L_0x0447
        L_0x0478:
            r4 = -1
            if (r5 != r4) goto L_0x047d
            goto L_0x04fc
        L_0x047d:
            java.lang.Object r4 = r3.get(r5)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r4 = (com.google.android.gms.internal.measurement.C0544f1) r4     // Catch:{ all -> 0x011b }
            boolean r4 = r4.t()     // Catch:{ all -> 0x011b }
            if (r4 != 0) goto L_0x04b3
            java.lang.Object r4 = r3.get(r5)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r4 = (com.google.android.gms.internal.measurement.C0544f1) r4     // Catch:{ all -> 0x011b }
            boolean r4 = r4.x()     // Catch:{ all -> 0x011b }
            if (r4 != 0) goto L_0x04b3
            b3.Y r3 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r3 = r3.f8425l     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Value must be specified with a numeric type."
            r3.a(r4)     // Catch:{ all -> 0x011b }
            r2.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r3 = (com.google.android.gms.internal.measurement.C0529c1) r3     // Catch:{ all -> 0x011b }
            r3.E(r5)     // Catch:{ all -> 0x011b }
            C(r2, r11)     // Catch:{ all -> 0x011b }
            r3 = 18
            c0(r2, r3, r10)     // Catch:{ all -> 0x011b }
            goto L_0x04fc
        L_0x04b3:
            r4 = -1
            if (r6 != r4) goto L_0x04b7
            goto L_0x04df
        L_0x04b7:
            java.lang.Object r3 = r3.get(r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r3 = (com.google.android.gms.internal.measurement.C0544f1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.s()     // Catch:{ all -> 0x011b }
            int r4 = r3.length()     // Catch:{ all -> 0x011b }
            r6 = 3
            if (r4 != r6) goto L_0x04df
            r4 = 0
        L_0x04c9:
            int r6 = r3.length()     // Catch:{ all -> 0x011b }
            if (r4 >= r6) goto L_0x04fc
            int r6 = r3.codePointAt(r4)     // Catch:{ all -> 0x011b }
            boolean r7 = java.lang.Character.isLetter(r6)     // Catch:{ all -> 0x011b }
            if (r7 == 0) goto L_0x04df
            int r6 = java.lang.Character.charCount(r6)     // Catch:{ all -> 0x011b }
            int r4 = r4 + r6
            goto L_0x04c9
        L_0x04df:
            b3.Y r3 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r3 = r3.f8425l     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter."
            r3.a(r4)     // Catch:{ all -> 0x011b }
            r2.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r3 = (com.google.android.gms.internal.measurement.C0529c1) r3     // Catch:{ all -> 0x011b }
            r3.E(r5)     // Catch:{ all -> 0x011b }
            C(r2, r11)     // Catch:{ all -> 0x011b }
            r3 = 19
            c0(r2, r3, r9)     // Catch:{ all -> 0x011b }
        L_0x04fc:
            java.lang.String r3 = r2.l()     // Catch:{ all -> 0x011b }
            boolean r3 = r13.equals(r3)     // Catch:{ all -> 0x011b }
            r4 = 1000(0x3e8, double:4.94E-321)
            if (r3 == 0) goto L_0x0559
            r49.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r3 = (com.google.android.gms.internal.measurement.C0529c1) r3     // Catch:{ all -> 0x011b }
            r6 = r31
            com.google.android.gms.internal.measurement.f1 r3 = b3.C0342c0.u(r3, r6)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x0552
            if (r17 == 0) goto L_0x0548
            long r6 = r17.m()     // Catch:{ all -> 0x011b }
            long r9 = r2.m()     // Catch:{ all -> 0x011b }
            long r6 = r6 - r9
            long r6 = java.lang.Math.abs(r6)     // Catch:{ all -> 0x011b }
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x0548
            com.google.android.gms.internal.measurement.g2 r3 = r17.clone()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.b1 r3 = (com.google.android.gms.internal.measurement.C0524b1) r3     // Catch:{ all -> 0x011b }
            boolean r4 = r1.I(r2, r3)     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x0548
            r9 = r22
            r6 = r23
            r9.a0(r6, r3)     // Catch:{ all -> 0x011b }
            r10 = r6
            r11 = r21
        L_0x0542:
            r16 = 0
            r17 = 0
            goto L_0x05ab
        L_0x0548:
            r9 = r22
            r6 = r23
            r16 = r2
            r10 = r6
            r11 = r19
            goto L_0x05ab
        L_0x0552:
            r9 = r22
            r6 = r23
        L_0x0556:
            r4 = r21
            goto L_0x05a9
        L_0x0559:
            r9 = r22
            r6 = r23
            java.lang.String r3 = "_vs"
            java.lang.String r7 = r2.l()     // Catch:{ all -> 0x011b }
            boolean r3 = r3.equals(r7)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0556
            r49.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r3 = (com.google.android.gms.internal.measurement.C0529c1) r3     // Catch:{ all -> 0x011b }
            r10 = r28
            com.google.android.gms.internal.measurement.f1 r3 = b3.C0342c0.u(r3, r10)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x0556
            if (r16 == 0) goto L_0x05a1
            long r10 = r16.m()     // Catch:{ all -> 0x011b }
            long r12 = r2.m()     // Catch:{ all -> 0x011b }
            long r10 = r10 - r12
            long r10 = java.lang.Math.abs(r10)     // Catch:{ all -> 0x011b }
            int r3 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x05a1
            com.google.android.gms.internal.measurement.g2 r3 = r16.clone()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.b1 r3 = (com.google.android.gms.internal.measurement.C0524b1) r3     // Catch:{ all -> 0x011b }
            boolean r4 = r1.I(r3, r2)     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x05a1
            r4 = r21
            r9.a0(r4, r3)     // Catch:{ all -> 0x011b }
            r11 = r4
            r10 = r6
            goto L_0x0542
        L_0x05a1:
            r4 = r21
            r17 = r2
            r11 = r4
            r10 = r19
            goto L_0x05ab
        L_0x05a9:
            r11 = r4
            r10 = r6
        L_0x05ab:
            com.google.android.gms.internal.measurement.h2 r3 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r3 = (com.google.android.gms.internal.measurement.C0529c1) r3     // Catch:{ all -> 0x011b }
            int r3 = r3.q()     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x06dd
            r49.i0()     // Catch:{ all -> 0x011b }
            java.util.List r3 = r2.h()     // Catch:{ all -> 0x011b }
            android.os.Bundle r3 = b3.C0342c0.t(r3)     // Catch:{ all -> 0x011b }
            r4 = 0
        L_0x05c1:
            com.google.android.gms.internal.measurement.h2 r5 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r5 = (com.google.android.gms.internal.measurement.C0529c1) r5     // Catch:{ all -> 0x011b }
            int r5 = r5.q()     // Catch:{ all -> 0x011b }
            if (r4 >= r5) goto L_0x0682
            com.google.android.gms.internal.measurement.f1 r5 = r2.i(r4)     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r5.q()     // Catch:{ all -> 0x011b }
            r7 = r20
            boolean r6 = r6.equals(r7)     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0655
            java.util.List r6 = r5.z()     // Catch:{ all -> 0x011b }
            boolean r6 = r6.isEmpty()     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x0655
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            java.util.List r5 = r5.z()     // Catch:{ all -> 0x011b }
            int r12 = r5.size()     // Catch:{ all -> 0x011b }
            android.os.Bundle[] r12 = new android.os.Bundle[r12]     // Catch:{ all -> 0x011b }
            r13 = 0
        L_0x05f8:
            int r14 = r5.size()     // Catch:{ all -> 0x011b }
            if (r13 >= r14) goto L_0x064c
            java.lang.Object r14 = r5.get(r13)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r14 = (com.google.android.gms.internal.measurement.C0544f1) r14     // Catch:{ all -> 0x011b }
            r49.i0()     // Catch:{ all -> 0x011b }
            java.util.List r20 = r14.z()     // Catch:{ all -> 0x011b }
            r52 = r5
            android.os.Bundle r5 = b3.C0342c0.t(r20)     // Catch:{ all -> 0x011b }
            java.util.List r14 = r14.z()     // Catch:{ all -> 0x011b }
            java.util.Iterator r14 = r14.iterator()     // Catch:{ all -> 0x011b }
        L_0x0619:
            boolean r20 = r14.hasNext()     // Catch:{ all -> 0x011b }
            if (r20 == 0) goto L_0x063d
            java.lang.Object r20 = r14.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r20 = (com.google.android.gms.internal.measurement.C0544f1) r20     // Catch:{ all -> 0x011b }
            r21 = r10
            java.lang.String r10 = r2.l()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g2 r20 = r20.i()     // Catch:{ all -> 0x011b }
            r22 = r11
            r11 = r20
            com.google.android.gms.internal.measurement.e1 r11 = (com.google.android.gms.internal.measurement.C0539e1) r11     // Catch:{ all -> 0x011b }
            r1.w(r10, r11, r5, r6)     // Catch:{ all -> 0x011b }
            r10 = r21
            r11 = r22
            goto L_0x0619
        L_0x063d:
            r21 = r10
            r22 = r11
            r12[r13] = r5     // Catch:{ all -> 0x011b }
            r5 = 1
            int r13 = r13 + r5
            r5 = r52
            r10 = r21
            r11 = r22
            goto L_0x05f8
        L_0x064c:
            r21 = r10
            r22 = r11
            r3.putParcelableArray(r7, r12)     // Catch:{ all -> 0x011b }
        L_0x0653:
            r5 = 1
            goto L_0x0679
        L_0x0655:
            r21 = r10
            r22 = r11
            java.lang.String r6 = r5.q()     // Catch:{ all -> 0x011b }
            boolean r6 = r6.equals(r7)     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x0653
            java.lang.String r6 = r2.l()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.g2 r5 = r5.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r5 = (com.google.android.gms.internal.measurement.C0539e1) r5     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r10 = (com.google.android.gms.internal.measurement.C0569k1) r10     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r10.p()     // Catch:{ all -> 0x011b }
            r1.w(r6, r5, r3, r10)     // Catch:{ all -> 0x011b }
            goto L_0x0653
        L_0x0679:
            int r4 = r4 + r5
            r20 = r7
            r10 = r21
            r11 = r22
            goto L_0x05c1
        L_0x0682:
            r21 = r10
            r22 = r11
            r7 = r20
            r2.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r4 = r2.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r4 = (com.google.android.gms.internal.measurement.C0529c1) r4     // Catch:{ all -> 0x011b }
            r4.D()     // Catch:{ all -> 0x011b }
            b3.c0 r4 = r49.i0()     // Catch:{ all -> 0x011b }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x011b }
            r5.<init>()     // Catch:{ all -> 0x011b }
            java.util.Set r6 = r3.keySet()     // Catch:{ all -> 0x011b }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x011b }
        L_0x06a3:
            boolean r10 = r6.hasNext()     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x06c9
            java.lang.Object r10 = r6.next()     // Catch:{ all -> 0x011b }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r11 = com.google.android.gms.internal.measurement.C0544f1.B()     // Catch:{ all -> 0x011b }
            r11.h(r10)     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r3.get(r10)     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x06a3
            r4.M(r11, r10)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r10 = r11.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r10 = (com.google.android.gms.internal.measurement.C0544f1) r10     // Catch:{ all -> 0x011b }
            r5.add(r10)     // Catch:{ all -> 0x011b }
            goto L_0x06a3
        L_0x06c9:
            java.util.Iterator r3 = r5.iterator()     // Catch:{ all -> 0x011b }
        L_0x06cd:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x011b }
            if (r4 == 0) goto L_0x06e3
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r4 = (com.google.android.gms.internal.measurement.C0544f1) r4     // Catch:{ all -> 0x011b }
            r2.j(r4)     // Catch:{ all -> 0x011b }
            goto L_0x06cd
        L_0x06dd:
            r21 = r10
            r22 = r11
            r7 = r20
        L_0x06e3:
            java.lang.Object r3 = r8.f3691d     // Catch:{ all -> 0x011b }
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r4 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r4 = (com.google.android.gms.internal.measurement.C0529c1) r4     // Catch:{ all -> 0x011b }
            r10 = r26
            r3.set(r10, r4)     // Catch:{ all -> 0x011b }
            r9.b0(r2)     // Catch:{ all -> 0x011b }
            r2 = 1
            int r13 = r19 + 1
            r11 = r22
            r14 = r32
        L_0x06fc:
            int r12 = r10 + 1
            r10 = r21
            r4 = r27
            r5 = r29
            r6 = r30
            goto L_0x0051
        L_0x0708:
            r10 = r3
            r6 = r15
            r9 = r22
            r5 = r19
            r4 = 0
            r14 = 0
        L_0x0711:
            if (r4 >= r5) goto L_0x0765
            com.google.android.gms.internal.measurement.h2 r12 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r12 = (com.google.android.gms.internal.measurement.C0569k1) r12     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r12 = r12.T1(r4)     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r12.s()     // Catch:{ all -> 0x011b }
            boolean r2 = r13.equals(r2)     // Catch:{ all -> 0x011b }
            if (r2 == 0) goto L_0x0736
            r49.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r2 = b3.C0342c0.u(r12, r6)     // Catch:{ all -> 0x011b }
            if (r2 == 0) goto L_0x0736
            r9.c0(r4)     // Catch:{ all -> 0x011b }
            r2 = -1
            int r5 = r5 + r2
            int r4 = r4 + r2
        L_0x0734:
            r3 = 1
            goto L_0x0763
        L_0x0736:
            r2 = -1
            r49.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r3 = b3.C0342c0.u(r12, r10)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0734
            boolean r12 = r3.t()     // Catch:{ all -> 0x011b }
            if (r12 == 0) goto L_0x074f
            long r19 = r3.u()     // Catch:{ all -> 0x011b }
            java.lang.Long r3 = java.lang.Long.valueOf(r19)     // Catch:{ all -> 0x011b }
            goto L_0x0750
        L_0x074f:
            r3 = 0
        L_0x0750:
            if (r3 == 0) goto L_0x0734
            long r19 = r3.longValue()     // Catch:{ all -> 0x011b }
            r16 = 0
            int r12 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r12 <= 0) goto L_0x0734
            long r19 = r3.longValue()     // Catch:{ all -> 0x011b }
            long r14 = r14 + r19
            goto L_0x0734
        L_0x0763:
            int r4 = r4 + r3
            goto L_0x0711
        L_0x0765:
            r2 = 0
            r1.H(r9, r14, r2)     // Catch:{ all -> 0x011b }
            java.util.List r2 = r9.X()     // Catch:{ all -> 0x011b }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x011b }
        L_0x0771:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "_se"
            if (r3 == 0) goto L_0x0796
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r3 = (com.google.android.gms.internal.measurement.C0529c1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "_s"
            java.lang.String r3 = r3.s()     // Catch:{ all -> 0x011b }
            boolean r3 = r5.equals(r3)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0771
            b3.o r2 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r9.o()     // Catch:{ all -> 0x011b }
            r2.g0(r3, r4)     // Catch:{ all -> 0x011b }
        L_0x0796:
            java.lang.String r2 = "_sid"
            int r2 = b3.C0342c0.a0(r9, r2)     // Catch:{ all -> 0x011b }
            if (r2 < 0) goto L_0x07a3
            r2 = 1
            r1.H(r9, r14, r2)     // Catch:{ all -> 0x011b }
            goto L_0x07cc
        L_0x07a3:
            int r2 = b3.C0342c0.a0(r9, r4)     // Catch:{ all -> 0x011b }
            if (r2 < 0) goto L_0x07cc
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3     // Catch:{ all -> 0x011b }
            r3.e0(r2)     // Catch:{ all -> 0x011b }
            b3.Y r2 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r2 = r2.q()     // Catch:{ all -> 0x011b }
            java.lang.String r3 = "Session engagement user property is in the bundle without session ID. appId"
            java.lang.Object r4 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r4 = (com.google.android.gms.internal.measurement.C0569k1) r4     // Catch:{ all -> 0x011b }
            java.lang.String r4 = r4.p()     // Catch:{ all -> 0x011b }
            b3.X r4 = b3.Y.u(r4)     // Catch:{ all -> 0x011b }
            r2.b(r4, r3)     // Catch:{ all -> 0x011b }
        L_0x07cc:
            java.lang.Object r2 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            b3.p0 r3 = r49.c()     // Catch:{ all -> 0x011b }
            r3.m()     // Catch:{ all -> 0x011b }
            r49.k0()     // Catch:{ all -> 0x011b }
            b3.o r3 = r49.f0()     // Catch:{ all -> 0x011b }
            b3.d0 r3 = r3.q0(r2)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x07fa
            b3.Y r3 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r3 = r3.q()     // Catch:{ all -> 0x011b }
            b3.X r2 = b3.Y.u(r2)     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Cannot fix consent fields without appInfo. appId"
            r3.b(r2, r4)     // Catch:{ all -> 0x011b }
            goto L_0x07fd
        L_0x07fa:
            r1.m(r3, r9)     // Catch:{ all -> 0x011b }
        L_0x07fd:
            java.lang.Object r2 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            b3.p0 r3 = r49.c()     // Catch:{ all -> 0x011b }
            r3.m()     // Catch:{ all -> 0x011b }
            r49.k0()     // Catch:{ all -> 0x011b }
            b3.o r3 = r49.f0()     // Catch:{ all -> 0x011b }
            b3.d0 r3 = r3.q0(r2)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x082b
            b3.Y r3 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r3 = r3.r()     // Catch:{ all -> 0x011b }
            java.lang.String r4 = "Cannot populate ad_campaign_info without appInfo. appId"
            b3.X r2 = b3.Y.u(r2)     // Catch:{ all -> 0x011b }
            r3.b(r2, r4)     // Catch:{ all -> 0x011b }
            goto L_0x082e
        L_0x082b:
            r1.n(r3, r9)     // Catch:{ all -> 0x011b }
        L_0x082e:
            R(r9)     // Catch:{ all -> 0x011b }
            r9.P()     // Catch:{ all -> 0x011b }
            b3.E0 r2 = b3.E0.f8071c     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            b3.E0 r2 = r1.b(r2)     // Catch:{ all -> 0x011b }
            java.lang.Object r3 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.u0()     // Catch:{ all -> 0x011b }
            r4 = 100
            b3.E0 r3 = b3.E0.c(r4, r3)     // Catch:{ all -> 0x011b }
            b3.E0 r2 = r2.j(r3)     // Catch:{ all -> 0x011b }
            b3.o r3 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r4 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r4 = (com.google.android.gms.internal.measurement.C0569k1) r4     // Catch:{ all -> 0x011b }
            java.lang.String r4 = r4.p()     // Catch:{ all -> 0x011b }
            b3.E0 r3 = r3.V(r4)     // Catch:{ all -> 0x011b }
            b3.o r4 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r5 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            r4.U(r5, r2)     // Catch:{ all -> 0x011b }
            b3.D0 r4 = b3.D0.ANALYTICS_STORAGE     // Catch:{ all -> 0x011b }
            boolean r5 = r2.i(r4)     // Catch:{ all -> 0x011b }
            if (r5 != 0) goto L_0x0891
            boolean r5 = r3.i(r4)     // Catch:{ all -> 0x011b }
            if (r5 == 0) goto L_0x0891
            b3.o r3 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r5 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            r3.e0(r5)     // Catch:{ all -> 0x011b }
            goto L_0x08ac
        L_0x0891:
            boolean r5 = r2.i(r4)     // Catch:{ all -> 0x011b }
            if (r5 == 0) goto L_0x08ac
            boolean r3 = r3.i(r4)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x08ac
            b3.o r3 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r5 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            r3.f0(r5)     // Catch:{ all -> 0x011b }
        L_0x08ac:
            b3.D0 r3 = b3.D0.AD_STORAGE     // Catch:{ all -> 0x011b }
            boolean r5 = r2.i(r3)     // Catch:{ all -> 0x011b }
            if (r5 != 0) goto L_0x08d2
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            r5.z1()     // Catch:{ all -> 0x011b }
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            r5.B1()     // Catch:{ all -> 0x011b }
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            r5.S0()     // Catch:{ all -> 0x011b }
        L_0x08d2:
            boolean r5 = r2.i(r4)     // Catch:{ all -> 0x011b }
            if (r5 != 0) goto L_0x08ec
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            r5.D1()     // Catch:{ all -> 0x011b }
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            r5.Z0()     // Catch:{ all -> 0x011b }
        L_0x08ec:
            com.google.android.gms.internal.measurement.M3.a()     // Catch:{ all -> 0x011b }
            b3.g r5 = r49.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            b3.G r10 = b3.H.f8130Q0     // Catch:{ all -> 0x011b }
            boolean r5 = r5.w(r6, r10)     // Catch:{ all -> 0x011b }
            if (r5 == 0) goto L_0x0b2f
            r49.j0()     // Catch:{ all -> 0x011b }
            java.lang.Object r5 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            boolean r5 = b3.P1.J(r5)     // Catch:{ all -> 0x011b }
            if (r5 == 0) goto L_0x0b2f
            java.lang.Object r5 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            b3.E0 r5 = r1.b(r5)     // Catch:{ all -> 0x011b }
            boolean r3 = r5.i(r3)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0b2f
            java.lang.Object r3 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3     // Catch:{ all -> 0x011b }
            boolean r3 = r3.z0()     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x0b2f
            r3 = 0
        L_0x0931:
            int r5 = r9.Y()     // Catch:{ all -> 0x011b }
            if (r3 >= r5) goto L_0x0b2f
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x0b2a }
            com.google.android.gms.internal.measurement.c1 r5 = r5.T1(r3)     // Catch:{ all -> 0x0b2a }
            com.google.android.gms.internal.measurement.g2 r5 = r5.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.b1 r5 = (com.google.android.gms.internal.measurement.C0524b1) r5     // Catch:{ all -> 0x011b }
            java.util.List r6 = r5.h()     // Catch:{ all -> 0x011b }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x011b }
        L_0x094d:
            boolean r10 = r6.hasNext()     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x0b1c
            java.lang.Object r10 = r6.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r10 = (com.google.android.gms.internal.measurement.C0544f1) r10     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r10.q()     // Catch:{ all -> 0x011b }
            boolean r10 = r11.equals(r10)     // Catch:{ all -> 0x011b }
            if (r10 == 0) goto L_0x0b18
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            int r6 = r6.G0()     // Catch:{ all -> 0x011b }
            b3.g r10 = r49.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r12 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r12 = (com.google.android.gms.internal.measurement.C0569k1) r12     // Catch:{ all -> 0x011b }
            java.lang.String r12 = r12.p()     // Catch:{ all -> 0x011b }
            b3.G r13 = b3.H.f8181m0     // Catch:{ all -> 0x011b }
            int r10 = r10.u(r12, r13)     // Catch:{ all -> 0x011b }
            if (r6 < r10) goto L_0x0b0a
            b3.g r6 = r49.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r10 = (com.google.android.gms.internal.measurement.C0569k1) r10     // Catch:{ all -> 0x011b }
            java.lang.String r10 = r10.p()     // Catch:{ all -> 0x011b }
            b3.G r12 = b3.H.z0     // Catch:{ all -> 0x011b }
            int r6 = r6.u(r10, r12)     // Catch:{ all -> 0x011b }
            java.util.LinkedList r10 = r1.f8251q
            java.lang.String r12 = "Generated trigger URI. appId, uri"
            java.lang.String r13 = "_tr"
            java.lang.String r14 = "_tu"
            if (r6 <= 0) goto L_0x0a71
            b3.o r26 = r49.f0()     // Catch:{ all -> 0x011b }
            long r27 = r49.f()     // Catch:{ all -> 0x011b }
            java.lang.Object r15 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r15 = (com.google.android.gms.internal.measurement.C0569k1) r15     // Catch:{ all -> 0x011b }
            java.lang.String r29 = r15.p()     // Catch:{ all -> 0x011b }
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 1
            b3.k r15 = r26.s0(r27, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x011b }
            r18 = r2
            long r1 = r15.f8624g     // Catch:{ all -> 0x011b }
            r15 = r7
            long r6 = (long) r6     // Catch:{ all -> 0x011b }
            int r19 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r19 <= 0) goto L_0x09da
            com.google.android.gms.internal.measurement.e1 r1 = com.google.android.gms.internal.measurement.C0544f1.B()     // Catch:{ all -> 0x011b }
            java.lang.String r2 = "_tnr"
            r1.h(r2)     // Catch:{ all -> 0x011b }
            r6 = 1
            r1.j(r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r1 = r1.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r1 = (com.google.android.gms.internal.measurement.C0544f1) r1     // Catch:{ all -> 0x011b }
            r5.j(r1)     // Catch:{ all -> 0x011b }
            goto L_0x0b0d
        L_0x09da:
            b3.g r1 = r49.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            b3.G r6 = b3.H.f8134S0     // Catch:{ all -> 0x011b }
            boolean r1 = r1.w(r2, r6)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0a0a
            b3.P1 r1 = r49.j0()     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.f0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r2 = com.google.android.gms.internal.measurement.C0544f1.B()     // Catch:{ all -> 0x011b }
            r2.h(r14)     // Catch:{ all -> 0x011b }
            r2.i(r1)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r2 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r2 = (com.google.android.gms.internal.measurement.C0544f1) r2     // Catch:{ all -> 0x011b }
            r5.j(r2)     // Catch:{ all -> 0x011b }
            goto L_0x0a0b
        L_0x0a0a:
            r1 = 0
        L_0x0a0b:
            com.google.android.gms.internal.measurement.e1 r2 = com.google.android.gms.internal.measurement.C0544f1.B()     // Catch:{ all -> 0x011b }
            r2.h(r13)     // Catch:{ all -> 0x011b }
            r6 = 1
            r2.j(r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r2 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r2 = (com.google.android.gms.internal.measurement.C0544f1) r2     // Catch:{ all -> 0x011b }
            r5.j(r2)     // Catch:{ all -> 0x011b }
            b3.c0 r2 = r49.i0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            b3.z1 r1 = r2.N(r6, r9, r5, r1)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0b0d
            b3.Y r2 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r2 = r2.t()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r1.f8839a     // Catch:{ all -> 0x011b }
            r2.c(r6, r7, r12)     // Catch:{ all -> 0x011b }
            b3.o r2 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            r2.S(r6, r1)     // Catch:{ all -> 0x011b }
            java.lang.Object r1 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x011b }
            boolean r1 = r10.contains(r1)     // Catch:{ all -> 0x011b }
            if (r1 != 0) goto L_0x0b0d
            java.lang.Object r1 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x011b }
            r10.add(r1)     // Catch:{ all -> 0x011b }
            goto L_0x0b0d
        L_0x0a71:
            r18 = r2
            r15 = r7
            b3.g r1 = r49.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            b3.G r6 = b3.H.f8134S0     // Catch:{ all -> 0x011b }
            boolean r1 = r1.w(r2, r6)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0aa4
            b3.P1 r1 = r49.j0()     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.f0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.e1 r2 = com.google.android.gms.internal.measurement.C0544f1.B()     // Catch:{ all -> 0x011b }
            r2.h(r14)     // Catch:{ all -> 0x011b }
            r2.i(r1)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r2 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r2 = (com.google.android.gms.internal.measurement.C0544f1) r2     // Catch:{ all -> 0x011b }
            r5.j(r2)     // Catch:{ all -> 0x011b }
            goto L_0x0aa5
        L_0x0aa4:
            r1 = 0
        L_0x0aa5:
            com.google.android.gms.internal.measurement.e1 r2 = com.google.android.gms.internal.measurement.C0544f1.B()     // Catch:{ all -> 0x011b }
            r2.h(r13)     // Catch:{ all -> 0x011b }
            r6 = 1
            r2.j(r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r2 = r2.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r2 = (com.google.android.gms.internal.measurement.C0544f1) r2     // Catch:{ all -> 0x011b }
            r5.j(r2)     // Catch:{ all -> 0x011b }
            b3.c0 r2 = r49.i0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            b3.z1 r1 = r2.N(r6, r9, r5, r1)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0b0d
            b3.Y r2 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r2 = r2.t()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r1.f8839a     // Catch:{ all -> 0x011b }
            r2.c(r6, r7, r12)     // Catch:{ all -> 0x011b }
            b3.o r2 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            r2.S(r6, r1)     // Catch:{ all -> 0x011b }
            java.lang.Object r1 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x011b }
            boolean r1 = r10.contains(r1)     // Catch:{ all -> 0x011b }
            if (r1 != 0) goto L_0x0b0d
            java.lang.Object r1 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1     // Catch:{ all -> 0x011b }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x011b }
            r10.add(r1)     // Catch:{ all -> 0x011b }
            goto L_0x0b0d
        L_0x0b0a:
            r18 = r2
            r15 = r7
        L_0x0b0d:
            com.google.android.gms.internal.measurement.h2 r1 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r1 = (com.google.android.gms.internal.measurement.C0529c1) r1     // Catch:{ all -> 0x011b }
            r9.Z(r3, r1)     // Catch:{ all -> 0x011b }
        L_0x0b16:
            r1 = 1
            goto L_0x0b20
        L_0x0b18:
            r1 = r49
            goto L_0x094d
        L_0x0b1c:
            r18 = r2
            r15 = r7
            goto L_0x0b16
        L_0x0b20:
            int r3 = r3 + r1
            r1 = r49
            r7 = r15
            r2 = r18
            goto L_0x0931
        L_0x0b28:
            r1 = r0
            goto L_0x0b2c
        L_0x0b2a:
            r0 = move-exception
            goto L_0x0b28
        L_0x0b2c:
            r2 = r1
            goto L_0x10e2
        L_0x0b2f:
            r18 = r2
            r15 = r7
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r1 = r9.f13543b     // Catch:{ all -> 0x10cc }
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1     // Catch:{ all -> 0x10cc }
            r1.L1()     // Catch:{ all -> 0x10cc }
            b3.c r26 = r49.h0()     // Catch:{ all -> 0x011b }
            java.lang.String r27 = r9.o()     // Catch:{ all -> 0x011b }
            java.util.List r28 = r9.X()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r1 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1     // Catch:{ all -> 0x10c9 }
            com.google.android.gms.internal.measurement.n2 r1 = r1.U1()     // Catch:{ all -> 0x10c9 }
            java.util.List r29 = java.util.Collections.unmodifiableList(r1)     // Catch:{ all -> 0x10c9 }
            com.google.android.gms.internal.measurement.h2 r1 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1     // Catch:{ all -> 0x10c6 }
            long r1 = r1.a2()     // Catch:{ all -> 0x10c6 }
            java.lang.Long r30 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r1 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1     // Catch:{ all -> 0x10c3 }
            long r1 = r1.c2()     // Catch:{ all -> 0x10c3 }
            java.lang.Long r31 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x011b }
            r1 = r18
            boolean r1 = r1.i(r4)     // Catch:{ all -> 0x011b }
            r2 = 1
            r32 = r1 ^ 1
            java.util.ArrayList r1 = r26.q(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x011b }
            r9.M(r1)     // Catch:{ all -> 0x011b }
            b3.g r1 = r49.d0()     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            boolean r1 = r1.o(r2)     // Catch:{ all -> 0x011b }
            if (r1 == 0) goto L_0x0f4f
            java.util.HashMap r1 = new java.util.HashMap     // Catch:{ all -> 0x011b }
            r1.<init>()     // Catch:{ all -> 0x011b }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x011b }
            r2.<init>()     // Catch:{ all -> 0x011b }
            b3.P1 r3 = r49.j0()     // Catch:{ all -> 0x011b }
            java.security.SecureRandom r3 = r3.k0()     // Catch:{ all -> 0x011b }
            r4 = 0
        L_0x0ba1:
            int r5 = r9.Y()     // Catch:{ all -> 0x011b }
            java.lang.String r6 = "events"
            if (r4 >= r5) goto L_0x0efc
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x0ef9 }
            com.google.android.gms.internal.measurement.c1 r5 = r5.T1(r4)     // Catch:{ all -> 0x0ef9 }
            com.google.android.gms.internal.measurement.g2 r5 = r5.i()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.b1 r5 = (com.google.android.gms.internal.measurement.C0524b1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r7 = r5.l()     // Catch:{ all -> 0x011b }
            java.lang.String r10 = "_ep"
            boolean r7 = r7.equals(r10)     // Catch:{ all -> 0x011b }
            java.lang.String r10 = "_efs"
            java.lang.String r11 = "_sr"
            if (r7 == 0) goto L_0x0c43
            r49.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r7 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r7 = (com.google.android.gms.internal.measurement.C0529c1) r7     // Catch:{ all -> 0x011b }
            java.lang.String r12 = "_en"
            java.io.Serializable r7 = b3.C0342c0.v(r7, r12)     // Catch:{ all -> 0x011b }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x011b }
            java.lang.Object r12 = r1.get(r7)     // Catch:{ all -> 0x011b }
            b3.t r12 = (b3.C0391t) r12     // Catch:{ all -> 0x011b }
            if (r12 != 0) goto L_0x0bf8
            b3.o r12 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r13 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r13 = (com.google.android.gms.internal.measurement.C0569k1) r13     // Catch:{ all -> 0x011b }
            java.lang.String r13 = r13.p()     // Catch:{ all -> 0x011b }
            I2.D.g(r7)     // Catch:{ all -> 0x011b }
            b3.t r12 = r12.M(r6, r13, r7)     // Catch:{ all -> 0x011b }
            if (r12 == 0) goto L_0x0bf8
            r1.put(r7, r12)     // Catch:{ all -> 0x011b }
        L_0x0bf8:
            if (r12 == 0) goto L_0x0c31
            java.lang.Long r6 = r12.f8767i     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x0c31
            java.lang.Long r6 = r12.j     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0c12
            long r13 = r6.longValue()     // Catch:{ all -> 0x011b }
            r19 = 1
            int r7 = (r13 > r19 ? 1 : (r13 == r19 ? 0 : -1))
            if (r7 <= 0) goto L_0x0c12
            r49.i0()     // Catch:{ all -> 0x011b }
            b3.C0342c0.s(r5, r11, r6)     // Catch:{ all -> 0x011b }
        L_0x0c12:
            java.lang.Boolean r6 = r12.f8768k     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0c28
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0c28
            r49.i0()     // Catch:{ all -> 0x011b }
            r6 = 1
            java.lang.Long r11 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x011b }
            b3.C0342c0.s(r5, r10, r11)     // Catch:{ all -> 0x011b }
        L_0x0c28:
            com.google.android.gms.internal.measurement.h2 r6 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r6 = (com.google.android.gms.internal.measurement.C0529c1) r6     // Catch:{ all -> 0x011b }
            r2.add(r6)     // Catch:{ all -> 0x011b }
        L_0x0c31:
            r9.a0(r4, r5)     // Catch:{ all -> 0x011b }
            r47 = r2
            r42 = r3
            r2 = r4
            r43 = r8
            r18 = r15
            r3 = 0
            r4 = 1
            r23 = 1
            goto L_0x0eed
        L_0x0c43:
            b3.l0 r7 = r49.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r12 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r12 = (com.google.android.gms.internal.measurement.C0569k1) r12     // Catch:{ all -> 0x011b }
            java.lang.String r12 = r12.p()     // Catch:{ all -> 0x011b }
            java.lang.String r13 = "measurement.account.time_zone_offset_minutes"
            java.lang.String r13 = r7.b(r12, r13)     // Catch:{ all -> 0x011b }
            boolean r14 = android.text.TextUtils.isEmpty(r13)     // Catch:{ all -> 0x011b }
            if (r14 != 0) goto L_0x0c77
            long r12 = java.lang.Long.parseLong(r13)     // Catch:{ NumberFormatException -> 0x0c60 }
            goto L_0x0c79
        L_0x0c60:
            r0 = move-exception
            r13 = r0
            java.lang.Object r7 = r7.f2148b     // Catch:{ all -> 0x011b }
            b3.s0 r7 = (b3.C0389s0) r7     // Catch:{ all -> 0x011b }
            b3.Y r7 = r7.a()     // Catch:{ all -> 0x011b }
            b3.W r7 = r7.r()     // Catch:{ all -> 0x011b }
            b3.X r12 = b3.Y.u(r12)     // Catch:{ all -> 0x011b }
            java.lang.String r14 = "Unable to parse timezone offset. appId"
            r7.c(r12, r13, r14)     // Catch:{ all -> 0x011b }
        L_0x0c77:
            r12 = 0
        L_0x0c79:
            r49.j0()     // Catch:{ all -> 0x011b }
            long r19 = r5.m()     // Catch:{ all -> 0x011b }
            r21 = 60000(0xea60, double:2.9644E-319)
            long r12 = r12 * r21
            long r19 = r12 + r19
            r21 = 86400000(0x5265c00, double:4.2687272E-316)
            long r19 = r19 / r21
            com.google.android.gms.internal.measurement.h2 r7 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r7 = (com.google.android.gms.internal.measurement.C0529c1) r7     // Catch:{ all -> 0x011b }
            r23 = 1
            java.lang.Long r14 = java.lang.Long.valueOf(r23)     // Catch:{ all -> 0x011b }
            r18 = r15
            java.lang.String r15 = "_dbg"
            boolean r25 = android.text.TextUtils.isEmpty(r15)     // Catch:{ all -> 0x011b }
            if (r25 != 0) goto L_0x0cd8
            java.util.List r7 = r7.p()     // Catch:{ all -> 0x011b }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x011b }
        L_0x0caa:
            boolean r25 = r7.hasNext()     // Catch:{ all -> 0x011b }
            if (r25 == 0) goto L_0x0cd8
            java.lang.Object r25 = r7.next()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.f1 r25 = (com.google.android.gms.internal.measurement.C0544f1) r25     // Catch:{ all -> 0x011b }
            r26 = r7
            java.lang.String r7 = r25.q()     // Catch:{ all -> 0x011b }
            boolean r7 = r15.equals(r7)     // Catch:{ all -> 0x011b }
            if (r7 == 0) goto L_0x0cd5
            long r25 = r25.u()     // Catch:{ all -> 0x011b }
            java.lang.Long r7 = java.lang.Long.valueOf(r25)     // Catch:{ all -> 0x011b }
            boolean r7 = r14.equals(r7)     // Catch:{ all -> 0x011b }
            if (r7 != 0) goto L_0x0cd1
            goto L_0x0cd8
        L_0x0cd1:
            r25 = r10
            r7 = 1
            goto L_0x0cee
        L_0x0cd5:
            r7 = r26
            goto L_0x0caa
        L_0x0cd8:
            b3.l0 r7 = r49.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r15 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r15 = (com.google.android.gms.internal.measurement.C0569k1) r15     // Catch:{ all -> 0x011b }
            java.lang.String r15 = r15.p()     // Catch:{ all -> 0x011b }
            r25 = r10
            java.lang.String r10 = r5.l()     // Catch:{ all -> 0x011b }
            int r7 = r7.D(r15, r10)     // Catch:{ all -> 0x011b }
        L_0x0cee:
            if (r7 > 0) goto L_0x0d1c
            b3.Y r6 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r6 = r6.r()     // Catch:{ all -> 0x011b }
            java.lang.String r10 = "Sample rate must be positive. event, rate"
            java.lang.String r11 = r5.l()     // Catch:{ all -> 0x011b }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x011b }
            r6.c(r11, r7, r10)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r6 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r6 = (com.google.android.gms.internal.measurement.C0529c1) r6     // Catch:{ all -> 0x011b }
            r2.add(r6)     // Catch:{ all -> 0x011b }
            r9.a0(r4, r5)     // Catch:{ all -> 0x011b }
        L_0x0d11:
            r47 = r2
            r42 = r3
            r2 = r4
            r43 = r8
            r3 = 0
        L_0x0d19:
            r4 = 1
            goto L_0x0eed
        L_0x0d1c:
            java.lang.String r10 = r5.l()     // Catch:{ all -> 0x011b }
            java.lang.Object r10 = r1.get(r10)     // Catch:{ all -> 0x011b }
            b3.t r10 = (b3.C0391t) r10     // Catch:{ all -> 0x011b }
            if (r10 != 0) goto L_0x0d81
            b3.o r10 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r15 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r15 = (com.google.android.gms.internal.measurement.C0569k1) r15     // Catch:{ all -> 0x011b }
            java.lang.String r15 = r15.p()     // Catch:{ all -> 0x011b }
            r26 = r14
            java.lang.String r14 = r5.l()     // Catch:{ all -> 0x011b }
            b3.t r10 = r10.M(r6, r15, r14)     // Catch:{ all -> 0x011b }
            if (r10 != 0) goto L_0x0d83
            b3.Y r6 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r6 = r6.r()     // Catch:{ all -> 0x011b }
            java.lang.String r10 = "Event being bundled has no eventAggregate. appId, eventName"
            java.lang.Object r14 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r14 = (com.google.android.gms.internal.measurement.C0569k1) r14     // Catch:{ all -> 0x011b }
            java.lang.String r14 = r14.p()     // Catch:{ all -> 0x011b }
            java.lang.String r15 = r5.l()     // Catch:{ all -> 0x011b }
            r6.c(r14, r15, r10)     // Catch:{ all -> 0x011b }
            b3.t r10 = new b3.t     // Catch:{ all -> 0x011b }
            java.lang.Object r6 = r8.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r28 = r6.p()     // Catch:{ all -> 0x011b }
            java.lang.String r29 = r5.l()     // Catch:{ all -> 0x011b }
            long r36 = r5.m()     // Catch:{ all -> 0x011b }
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r30 = 1
            r32 = 1
            r34 = 1
            r38 = 0
            r27 = r10
            r27.<init>(r28, r29, r30, r32, r34, r36, r38, r40, r41, r42, r43)     // Catch:{ all -> 0x011b }
            goto L_0x0d83
        L_0x0d81:
            r26 = r14
        L_0x0d83:
            r49.i0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r6 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r6 = (com.google.android.gms.internal.measurement.C0529c1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r14 = "_eid"
            java.io.Serializable r6 = b3.C0342c0.v(r6, r14)     // Catch:{ all -> 0x011b }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0d99
            r14 = 1
        L_0x0d97:
            r15 = 1
            goto L_0x0d9b
        L_0x0d99:
            r14 = 0
            goto L_0x0d97
        L_0x0d9b:
            if (r7 != r15) goto L_0x0dc5
            com.google.android.gms.internal.measurement.h2 r6 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r6 = (com.google.android.gms.internal.measurement.C0529c1) r6     // Catch:{ all -> 0x011b }
            r2.add(r6)     // Catch:{ all -> 0x011b }
            if (r14 == 0) goto L_0x0dc0
            java.lang.Long r6 = r10.f8767i     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x0db4
            java.lang.Long r6 = r10.j     // Catch:{ all -> 0x011b }
            if (r6 != 0) goto L_0x0db4
            java.lang.Boolean r6 = r10.f8768k     // Catch:{ all -> 0x011b }
            if (r6 == 0) goto L_0x0dc0
        L_0x0db4:
            r6 = 0
            b3.t r7 = r10.b(r6, r6, r6)     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r5.l()     // Catch:{ all -> 0x011b }
            r1.put(r6, r7)     // Catch:{ all -> 0x011b }
        L_0x0dc0:
            r9.a0(r4, r5)     // Catch:{ all -> 0x011b }
            goto L_0x0d11
        L_0x0dc5:
            int r15 = r3.nextInt(r7)     // Catch:{ all -> 0x011b }
            if (r15 != 0) goto L_0x0e3c
            r49.i0()     // Catch:{ all -> 0x011b }
            long r6 = (long) r7     // Catch:{ all -> 0x011b }
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x011b }
            b3.C0342c0.s(r5, r11, r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r7 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r7 = (com.google.android.gms.internal.measurement.C0529c1) r7     // Catch:{ all -> 0x011b }
            r2.add(r7)     // Catch:{ all -> 0x011b }
            if (r14 == 0) goto L_0x0de6
            r7 = 0
            b3.t r10 = r10.b(r7, r6, r7)     // Catch:{ all -> 0x011b }
        L_0x0de6:
            java.lang.String r6 = r5.l()     // Catch:{ all -> 0x011b }
            long r36 = r5.m()     // Catch:{ all -> 0x011b }
            b3.t r7 = new b3.t     // Catch:{ all -> 0x011b }
            java.lang.Long r38 = java.lang.Long.valueOf(r19)     // Catch:{ all -> 0x0e39 }
            long r11 = r10.f8763e     // Catch:{ all -> 0x0e39 }
            long r13 = r10.f8764f     // Catch:{ all -> 0x0e39 }
            java.lang.String r15 = r10.f8759a     // Catch:{ all -> 0x0e39 }
            r42 = r3
            java.lang.String r3 = r10.f8760b     // Catch:{ all -> 0x0e39 }
            r43 = r8
            r44 = r9
            long r8 = r10.f8761c     // Catch:{ all -> 0x0e39 }
            r45 = r4
            r46 = r5
            long r4 = r10.f8762d     // Catch:{ all -> 0x0e39 }
            r47 = r2
            java.lang.Long r2 = r10.f8767i     // Catch:{ all -> 0x0e39 }
            r48 = r1
            java.lang.Long r1 = r10.j     // Catch:{ all -> 0x0e39 }
            java.lang.Boolean r10 = r10.f8768k     // Catch:{ all -> 0x0e39 }
            r25 = r7
            r26 = r15
            r27 = r3
            r28 = r8
            r30 = r4
            r32 = r11
            r34 = r13
            r39 = r2
            r40 = r1
            r41 = r10
            r25.<init>(r26, r27, r28, r30, r32, r34, r36, r38, r39, r40, r41)     // Catch:{ all -> 0x0e39 }
            r1 = r48
            r1.put(r6, r7)     // Catch:{ all -> 0x011b }
        L_0x0e30:
            r9 = r44
            r2 = r45
            r5 = r46
            r3 = 0
            goto L_0x0ee8
        L_0x0e39:
            r0 = move-exception
            goto L_0x0b28
        L_0x0e3c:
            r47 = r2
            r42 = r3
            r45 = r4
            r46 = r5
            r43 = r8
            r44 = r9
            java.lang.Long r2 = r10.f8766h     // Catch:{ all -> 0x011b }
            if (r2 == 0) goto L_0x0e51
            long r2 = r2.longValue()     // Catch:{ all -> 0x011b }
            goto L_0x0e5b
        L_0x0e51:
            r49.j0()     // Catch:{ all -> 0x011b }
            long r2 = r46.n()     // Catch:{ all -> 0x011b }
            long r12 = r12 + r2
            long r2 = r12 / r21
        L_0x0e5b:
            int r4 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r4 == 0) goto L_0x0ed1
            r49.i0()     // Catch:{ all -> 0x011b }
            r2 = r25
            r3 = r26
            r5 = r46
            b3.C0342c0.s(r5, r2, r3)     // Catch:{ all -> 0x011b }
            r49.i0()     // Catch:{ all -> 0x011b }
            long r2 = (long) r7     // Catch:{ all -> 0x011b }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x011b }
            b3.C0342c0.s(r5, r11, r2)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r5.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.c1 r3 = (com.google.android.gms.internal.measurement.C0529c1) r3     // Catch:{ all -> 0x011b }
            r4 = r47
            r4.add(r3)     // Catch:{ all -> 0x011b }
            if (r14 == 0) goto L_0x0e8a
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x011b }
            r6 = 0
            b3.t r10 = r10.b(r6, r2, r3)     // Catch:{ all -> 0x011b }
        L_0x0e8a:
            java.lang.String r2 = r5.l()     // Catch:{ all -> 0x011b }
            long r36 = r5.m()     // Catch:{ all -> 0x011b }
            b3.t r3 = new b3.t     // Catch:{ all -> 0x011b }
            java.lang.Long r38 = java.lang.Long.valueOf(r19)     // Catch:{ all -> 0x0ece }
            long r6 = r10.f8763e     // Catch:{ all -> 0x0ece }
            long r8 = r10.f8764f     // Catch:{ all -> 0x0ece }
            java.lang.String r11 = r10.f8759a     // Catch:{ all -> 0x0ece }
            java.lang.String r12 = r10.f8760b     // Catch:{ all -> 0x0ece }
            long r13 = r10.f8761c     // Catch:{ all -> 0x0ece }
            r47 = r4
            r46 = r5
            long r4 = r10.f8762d     // Catch:{ all -> 0x0ece }
            java.lang.Long r15 = r10.f8767i     // Catch:{ all -> 0x0ece }
            r48 = r1
            java.lang.Long r1 = r10.j     // Catch:{ all -> 0x0ece }
            java.lang.Boolean r10 = r10.f8768k     // Catch:{ all -> 0x0ece }
            r25 = r3
            r26 = r11
            r27 = r12
            r28 = r13
            r30 = r4
            r32 = r6
            r34 = r8
            r39 = r15
            r40 = r1
            r41 = r10
            r25.<init>(r26, r27, r28, r30, r32, r34, r36, r38, r39, r40, r41)     // Catch:{ all -> 0x0ece }
            r1 = r48
            r1.put(r2, r3)     // Catch:{ all -> 0x011b }
            goto L_0x0e30
        L_0x0ece:
            r0 = move-exception
            goto L_0x0b28
        L_0x0ed1:
            if (r14 == 0) goto L_0x0ee6
            java.lang.String r2 = r46.l()     // Catch:{ all -> 0x011b }
            r3 = 0
            b3.t r4 = r10.b(r6, r3, r3)     // Catch:{ all -> 0x011b }
            r1.put(r2, r4)     // Catch:{ all -> 0x011b }
        L_0x0edf:
            r9 = r44
            r2 = r45
            r5 = r46
            goto L_0x0ee8
        L_0x0ee6:
            r3 = 0
            goto L_0x0edf
        L_0x0ee8:
            r9.a0(r2, r5)     // Catch:{ all -> 0x011b }
            goto L_0x0d19
        L_0x0eed:
            int r2 = r2 + r4
            r4 = r2
            r15 = r18
            r3 = r42
            r8 = r43
            r2 = r47
            goto L_0x0ba1
        L_0x0ef9:
            r0 = move-exception
            goto L_0x0b28
        L_0x0efc:
            r47 = r2
            r43 = r8
            r18 = r15
            r4 = 1
            int r2 = r47.size()     // Catch:{ all -> 0x011b }
            int r3 = r9.Y()     // Catch:{ all -> 0x011b }
            if (r2 >= r3) goto L_0x0f2a
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r2 = r9.f13543b     // Catch:{ all -> 0x0f27 }
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2     // Catch:{ all -> 0x0f27 }
            r2.a0()     // Catch:{ all -> 0x0f27 }
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r2 = r9.f13543b     // Catch:{ all -> 0x0f24 }
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2     // Catch:{ all -> 0x0f24 }
            r3 = r47
            r2.Z(r3)     // Catch:{ all -> 0x0f24 }
            goto L_0x0f2a
        L_0x0f24:
            r0 = move-exception
            goto L_0x0b28
        L_0x0f27:
            r0 = move-exception
            goto L_0x0b28
        L_0x0f2a:
            java.util.Set r1 = r1.entrySet()     // Catch:{ all -> 0x011b }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x011b }
        L_0x0f32:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x011b }
            if (r2 == 0) goto L_0x0f4c
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x011b }
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch:{ all -> 0x011b }
            b3.o r3 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r2 = r2.getValue()     // Catch:{ all -> 0x011b }
            b3.t r2 = (b3.C0391t) r2     // Catch:{ all -> 0x011b }
            r3.N(r6, r2)     // Catch:{ all -> 0x011b }
            goto L_0x0f32
        L_0x0f4c:
            r1 = r43
            goto L_0x0f53
        L_0x0f4f:
            r18 = r15
            r4 = 1
            r1 = r8
        L_0x0f53:
            java.lang.Object r2 = r1.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2     // Catch:{ all -> 0x011b }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x011b }
            b3.o r3 = r49.f0()     // Catch:{ all -> 0x011b }
            b3.d0 r3 = r3.q0(r2)     // Catch:{ all -> 0x011b }
            if (r3 != 0) goto L_0x0f80
            b3.Y r3 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r3 = r3.q()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Bundling raw events w/o app info. appId"
            java.lang.Object r6 = r1.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            b3.X r6 = b3.Y.u(r6)     // Catch:{ all -> 0x011b }
            r3.b(r6, r5)     // Catch:{ all -> 0x011b }
            goto L_0x102e
        L_0x0f80:
            int r5 = r9.Y()     // Catch:{ all -> 0x011b }
            if (r5 <= 0) goto L_0x102e
            b3.s0 r5 = r3.f8507a     // Catch:{ all -> 0x011b }
            b3.p0 r5 = r5.f8738g     // Catch:{ all -> 0x102b }
            b3.C0389s0.l(r5)     // Catch:{ all -> 0x102b }
            r5.m()     // Catch:{ all -> 0x102b }
            long r5 = r3.f8515i     // Catch:{ all -> 0x102b }
            r7 = 0
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 == 0) goto L_0x0f9c
            r9.h(r5)     // Catch:{ all -> 0x011b }
            goto L_0x0f9f
        L_0x0f9c:
            r9.i()     // Catch:{ all -> 0x011b }
        L_0x0f9f:
            b3.s0 r7 = r3.f8507a     // Catch:{ all -> 0x011b }
            b3.p0 r7 = r7.f8738g     // Catch:{ all -> 0x1028 }
            b3.C0389s0.l(r7)     // Catch:{ all -> 0x1028 }
            r7.m()     // Catch:{ all -> 0x1028 }
            long r7 = r3.f8514h     // Catch:{ all -> 0x1028 }
            r10 = 0
            int r12 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r12 != 0) goto L_0x0fb2
            goto L_0x0fb3
        L_0x0fb2:
            r5 = r7
        L_0x0fb3:
            int r7 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r7 == 0) goto L_0x0fbb
            r9.f0(r5)     // Catch:{ all -> 0x011b }
            goto L_0x0fbe
        L_0x0fbb:
            r9.g0()     // Catch:{ all -> 0x011b }
        L_0x0fbe:
            int r5 = r9.Y()     // Catch:{ all -> 0x011b }
            long r5 = (long) r5     // Catch:{ all -> 0x011b }
            r3.h(r5)     // Catch:{ all -> 0x011b }
            b3.s0 r5 = r3.f8507a     // Catch:{ all -> 0x011b }
            b3.p0 r5 = r5.f8738g     // Catch:{ all -> 0x1025 }
            b3.C0389s0.l(r5)     // Catch:{ all -> 0x1025 }
            r5.m()     // Catch:{ all -> 0x1025 }
            long r5 = r3.f8494F     // Catch:{ all -> 0x1025 }
            int r6 = (int) r5
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x1022 }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x1022 }
            r5.j1(r6)     // Catch:{ all -> 0x1022 }
            b3.s0 r5 = r3.f8507a     // Catch:{ all -> 0x011b }
            b3.p0 r5 = r5.f8738g     // Catch:{ all -> 0x101f }
            b3.C0389s0.l(r5)     // Catch:{ all -> 0x101f }
            r5.m()     // Catch:{ all -> 0x101f }
            long r5 = r3.f8513g     // Catch:{ all -> 0x101f }
            int r6 = (int) r5
            r9.A(r6)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x101c }
            long r5 = r5.a2()     // Catch:{ all -> 0x101c }
            r3.L(r5)     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r9.f13543b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x1019 }
            long r5 = r5.c2()     // Catch:{ all -> 0x1019 }
            r3.M(r5)     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r3.u()     // Catch:{ all -> 0x011b }
            if (r5 == 0) goto L_0x100d
            r9.I(r5)     // Catch:{ all -> 0x011b }
            goto L_0x1010
        L_0x100d:
            r9.J()     // Catch:{ all -> 0x011b }
        L_0x1010:
            b3.o r5 = r49.f0()     // Catch:{ all -> 0x011b }
            r6 = 0
            r5.r0(r3, r6)     // Catch:{ all -> 0x011b }
            goto L_0x102e
        L_0x1019:
            r0 = move-exception
            goto L_0x0b28
        L_0x101c:
            r0 = move-exception
            goto L_0x0b28
        L_0x101f:
            r0 = move-exception
            goto L_0x0b28
        L_0x1022:
            r0 = move-exception
            goto L_0x0b28
        L_0x1025:
            r0 = move-exception
            goto L_0x0b28
        L_0x1028:
            r0 = move-exception
            goto L_0x0b28
        L_0x102b:
            r0 = move-exception
            goto L_0x0b28
        L_0x102e:
            int r3 = r9.Y()     // Catch:{ all -> 0x011b }
            if (r3 <= 0) goto L_0x10a8
            r18.getClass()     // Catch:{ all -> 0x011b }
            b3.l0 r3 = r49.e0()     // Catch:{ all -> 0x011b }
            java.lang.Object r5 = r1.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            java.lang.String r5 = r5.p()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.G0 r3 = r3.y(r5)     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x1062
            boolean r5 = r3.p()     // Catch:{ all -> 0x011b }
            if (r5 != 0) goto L_0x1050
            goto L_0x1062
        L_0x1050:
            long r5 = r3.q()     // Catch:{ all -> 0x011b }
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r9.f13543b     // Catch:{ all -> 0x105f }
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3     // Catch:{ all -> 0x105f }
            r3.Q0(r5)     // Catch:{ all -> 0x105f }
            goto L_0x1099
        L_0x105f:
            r0 = move-exception
            goto L_0x0b28
        L_0x1062:
            java.lang.Object r3 = r1.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3     // Catch:{ all -> 0x011b }
            java.lang.String r3 = r3.E()     // Catch:{ all -> 0x011b }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x011b }
            if (r3 == 0) goto L_0x1080
            r9.b()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r3 = r9.f13543b     // Catch:{ all -> 0x107d }
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3     // Catch:{ all -> 0x107d }
            r5 = -1
            r3.Q0(r5)     // Catch:{ all -> 0x107d }
            goto L_0x1099
        L_0x107d:
            r0 = move-exception
            goto L_0x0b28
        L_0x1080:
            b3.Y r3 = r49.a()     // Catch:{ all -> 0x011b }
            b3.W r3 = r3.r()     // Catch:{ all -> 0x011b }
            java.lang.String r5 = "Did not find measurement config or missing version info. appId"
            java.lang.Object r6 = r1.f3689b     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x011b }
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x011b }
            b3.X r6 = b3.Y.u(r6)     // Catch:{ all -> 0x011b }
            r3.b(r6, r5)     // Catch:{ all -> 0x011b }
        L_0x1099:
            b3.o r3 = r49.f0()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.h2 r5 = r9.e()     // Catch:{ all -> 0x011b }
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5     // Catch:{ all -> 0x011b }
            r15 = r52
            r3.v0(r5, r15)     // Catch:{ all -> 0x011b }
        L_0x10a8:
            b3.o r3 = r49.f0()     // Catch:{ all -> 0x011b }
            java.lang.Object r1 = r1.f3690c     // Catch:{ all -> 0x011b }
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch:{ all -> 0x011b }
            r3.C(r1)     // Catch:{ all -> 0x011b }
            b3.o r1 = r49.f0()     // Catch:{ all -> 0x011b }
            r1.D(r2)     // Catch:{ all -> 0x011b }
            b3.o r1 = r49.f0()     // Catch:{ all -> 0x011b }
            r1.b0()     // Catch:{ all -> 0x011b }
            r3 = 1
            goto L_0x10da
        L_0x10c3:
            r0 = move-exception
            goto L_0x0b28
        L_0x10c6:
            r0 = move-exception
            goto L_0x0b28
        L_0x10c9:
            r0 = move-exception
            goto L_0x0b28
        L_0x10cc:
            r0 = move-exception
            goto L_0x0b28
        L_0x10cf:
            r0 = move-exception
            goto L_0x0b28
        L_0x10d2:
            b3.o r1 = r49.f0()     // Catch:{ all -> 0x011b }
            r1.b0()     // Catch:{ all -> 0x011b }
            r3 = 0
        L_0x10da:
            b3.o r1 = r49.f0()
            r1.c0()
            return r3
        L_0x10e2:
            b3.o r1 = r49.f0()
            r1.c0()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.G(long, java.lang.String):boolean");
    }

    public final void H(C0564j1 j1Var, long j5, boolean z9) {
        String str;
        N1 n1;
        String str2;
        Object obj;
        if (true != z9) {
            str = "_lte";
        } else {
            str = "_se";
        }
        C0377o oVar = this.f8238c;
        S(oVar);
        N1 i02 = oVar.i0(j1Var.o(), str);
        if (i02 == null || (obj = i02.f8294e) == null) {
            String o5 = j1Var.o();
            e().getClass();
            n1 = new N1(o5, "auto", str, System.currentTimeMillis(), Long.valueOf(j5));
        } else {
            String o9 = j1Var.o();
            e().getClass();
            n1 = new N1(o9, "auto", str, System.currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j5));
        }
        C0608s1 A9 = C0613t1.A();
        A9.b();
        ((C0613t1) A9.f13543b).C(str);
        e().getClass();
        long currentTimeMillis = System.currentTimeMillis();
        A9.b();
        ((C0613t1) A9.f13543b).B(currentTimeMillis);
        Object obj2 = n1.f8294e;
        long longValue = ((Long) obj2).longValue();
        A9.b();
        ((C0613t1) A9.f13543b).F(longValue);
        C0613t1 t1Var = (C0613t1) A9.e();
        int a02 = C0342c0.a0(j1Var, str);
        if (a02 >= 0) {
            j1Var.b();
            ((C0569k1) j1Var.f13543b).c0(a02, t1Var);
        } else {
            j1Var.b();
            ((C0569k1) j1Var.f13543b).d0(t1Var);
        }
        if (j5 > 0) {
            C0377o oVar2 = this.f8238c;
            S(oVar2);
            oVar2.h0(n1);
            if (true != z9) {
                str2 = "lifetime";
            } else {
                str2 = "session-scoped";
            }
            a().f8428o.c(str2, obj2, "Updated engagement user property. scope, value");
        }
    }

    public final boolean I(C0524b1 b1Var, C0524b1 b1Var2) {
        String str;
        D.b("_e".equals(b1Var.l()));
        i0();
        C0544f1 u9 = C0342c0.u((C0529c1) b1Var.e(), "_sc");
        String str2 = null;
        if (u9 == null) {
            str = null;
        } else {
            str = u9.s();
        }
        i0();
        C0544f1 u10 = C0342c0.u((C0529c1) b1Var2.e(), "_pc");
        if (u10 != null) {
            str2 = u10.s();
        }
        if (str2 == null || !str2.equals(str)) {
            return false;
        }
        D.b("_e".equals(b1Var.l()));
        i0();
        C0544f1 u11 = C0342c0.u((C0529c1) b1Var.e(), "_et");
        if (u11 == null || !u11.t() || u11.u() <= 0) {
            return true;
        }
        long u12 = u11.u();
        i0();
        C0544f1 u13 = C0342c0.u((C0529c1) b1Var2.e(), "_et");
        if (u13 != null && u13.u() > 0) {
            u12 += u13.u();
        }
        i0();
        C0342c0.s(b1Var2, "_et", Long.valueOf(u12));
        i0();
        C0342c0.s(b1Var, "_fr", 1L);
        return true;
    }

    public final boolean J() {
        c().m();
        k0();
        C0377o oVar = this.f8238c;
        S(oVar);
        if (oVar.I("select count(1) > 0 from raw_events", (String[]) null) != 0) {
            return true;
        }
        C0377o oVar2 = this.f8238c;
        S(oVar2);
        if (!TextUtils.isEmpty(oVar2.u())) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01ce  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void L() {
        /*
            r24 = this;
            r0 = r24
            b3.p0 r3 = r24.c()
            r3.m()
            r24.k0()
            long r3 = r0.f8249o
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L_0x004f
            M2.a r3 = r24.e()
            r3.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r7 = r0.f8249o
            long r3 = r3 - r7
            long r3 = java.lang.Math.abs(r3)
            r7 = 3600000(0x36ee80, double:1.7786363E-317)
            long r7 = r7 - r3
            int r3 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x004d
            b3.Y r1 = r24.a()
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            b3.W r1 = r1.f8428o
            java.lang.String r3 = "Upload has been suspended. Will update scheduling later in approximately ms"
            r1.b(r2, r3)
            b3.e0 r1 = r24.g0()
            r1.a()
            b3.A1 r1 = r0.f8240e
            S(r1)
            r1.q()
            return
        L_0x004d:
            r0.f8249o = r5
        L_0x004f:
            b3.s0 r3 = r0.f8246l
            boolean r3 = r3.h()
            if (r3 == 0) goto L_0x03ce
            boolean r3 = r24.J()
            if (r3 != 0) goto L_0x005f
            goto L_0x03ce
        L_0x005f:
            M2.a r3 = r24.e()
            r3.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            r24.d0()
            b3.G r7 = b3.H.f8128P
            r8 = 0
            java.lang.Object r7 = r7.a(r8)
            java.lang.Long r7 = (java.lang.Long) r7
            long r9 = r7.longValue()
            long r9 = java.lang.Math.max(r5, r9)
            b3.o r7 = r0.f8238c
            S(r7)
            java.lang.String r11 = "select count(1) > 0 from raw_events where realtime = 1"
            long r11 = r7.I(r11, r8)
            int r7 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x008f
        L_0x008d:
            r7 = 1
            goto L_0x00a0
        L_0x008f:
            b3.o r7 = r0.f8238c
            S(r7)
            java.lang.String r11 = "select count(1) > 0 from queue where has_realtime = 1"
            long r11 = r7.I(r11, r8)
            int r7 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x009f
            goto L_0x008d
        L_0x009f:
            r7 = 0
        L_0x00a0:
            if (r7 == 0) goto L_0x00e2
            b3.g r11 = r24.d0()
            java.lang.String r12 = "debug.firebase.analytics.app"
            java.lang.String r11 = r11.q(r12)
            boolean r12 = android.text.TextUtils.isEmpty(r11)
            if (r12 != 0) goto L_0x00ce
            java.lang.String r12 = ".none."
            boolean r11 = r12.equals(r11)
            if (r11 != 0) goto L_0x00ce
            r24.d0()
            b3.G r11 = b3.H.f8118K
            java.lang.Object r11 = r11.a(r8)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = java.lang.Math.max(r5, r11)
            goto L_0x00f5
        L_0x00ce:
            r24.d0()
            b3.G r11 = b3.H.f8116J
            java.lang.Object r11 = r11.a(r8)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = java.lang.Math.max(r5, r11)
            goto L_0x00f5
        L_0x00e2:
            r24.d0()
            b3.G r11 = b3.H.f8114I
            java.lang.Object r11 = r11.a(r8)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r11 = java.lang.Math.max(r5, r11)
        L_0x00f5:
            b3.p1 r13 = r0.f8244i
            b3.g0 r13 = r13.f8703i
            long r13 = r13.a()
            b3.p1 r15 = r0.f8244i
            b3.g0 r15 = r15.j
            long r15 = r15.a()
            b3.o r2 = r0.f8238c
            S(r2)
            java.lang.String r1 = "select max(bundle_end_timestamp) from queue"
            long r1 = r2.J(r1, r8, r5)
            b3.o r5 = r0.f8238c
            S(r5)
            java.lang.String r6 = "select max(timestamp) from raw_events"
            r17 = r11
            r11 = 0
            long r5 = r5.J(r6, r8, r11)
            long r1 = java.lang.Math.max(r1, r5)
            b3.c0 r5 = r0.f8242g
            int r6 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r6 != 0) goto L_0x012f
        L_0x0129:
            r1 = 0
            r9 = 0
            goto L_0x01af
        L_0x012f:
            long r1 = r1 - r3
            long r1 = java.lang.Math.abs(r1)
            long r1 = r3 - r1
            long r13 = r13 - r3
            long r11 = java.lang.Math.abs(r13)
            long r11 = r3 - r11
            long r15 = r15 - r3
            long r13 = java.lang.Math.abs(r15)
            long r3 = r3 - r13
            long r9 = r9 + r1
            long r11 = java.lang.Math.max(r11, r3)
            if (r7 == 0) goto L_0x0156
            r6 = 0
            int r13 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r13 <= 0) goto L_0x0156
            long r6 = java.lang.Math.min(r1, r11)
            long r9 = r6 + r17
        L_0x0156:
            S(r5)
            r6 = r17
            boolean r13 = r5.W(r11, r6)
            if (r13 != 0) goto L_0x0163
            long r11 = r11 + r6
            r9 = r11
        L_0x0163:
            r6 = 0
            int r11 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r11 == 0) goto L_0x01a9
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 < 0) goto L_0x01a9
            r1 = 0
        L_0x016e:
            r24.d0()
            b3.G r2 = b3.H.f8131R
            java.lang.Object r2 = r2.a(r8)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r6 = 0
            int r2 = java.lang.Math.max(r6, r2)
            r6 = 20
            int r2 = java.lang.Math.min(r6, r2)
            if (r1 >= r2) goto L_0x0129
            r6 = 1
            long r6 = r6 << r1
            r24.d0()
            b3.G r2 = b3.H.Q
            java.lang.Object r2 = r2.a(r8)
            java.lang.Long r2 = (java.lang.Long) r2
            long r11 = r2.longValue()
            r13 = 0
            long r11 = java.lang.Math.max(r13, r11)
            long r11 = r11 * r6
            long r9 = r9 + r11
            int r2 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r2 <= 0) goto L_0x01ac
        L_0x01a9:
            r1 = 0
            goto L_0x01af
        L_0x01ac:
            r2 = 1
            int r1 = r1 + r2
            goto L_0x016e
        L_0x01af:
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x01ce
            b3.Y r1 = r24.a()
            java.lang.String r2 = "Next upload time is 0"
            b3.W r1 = r1.f8428o
            r1.a(r2)
            b3.e0 r1 = r24.g0()
            r1.a()
            b3.A1 r1 = r0.f8240e
            S(r1)
            r1.q()
            return
        L_0x01ce:
            b3.c0 r1 = r0.f8237b
            S(r1)
            boolean r1 = r1.G()
            if (r1 == 0) goto L_0x0378
            b3.p1 r1 = r0.f8244i
            b3.g0 r1 = r1.f8702h
            long r1 = r1.a()
            r24.d0()
            b3.G r3 = b3.H.f8110G
            java.lang.Object r3 = r3.a(r8)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            r6 = 0
            long r3 = java.lang.Math.max(r6, r3)
            S(r5)
            boolean r5 = r5.W(r1, r3)
            if (r5 != 0) goto L_0x0204
            long r1 = r1 + r3
            long r9 = java.lang.Math.max(r9, r1)
        L_0x0204:
            b3.e0 r1 = r24.g0()
            r1.a()
            M2.a r1 = r24.e()
            r1.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r1
            r1 = 0
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 > 0) goto L_0x0242
            r24.d0()
            b3.G r3 = b3.H.f8120L
            java.lang.Object r3 = r3.a(r8)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            long r9 = java.lang.Math.max(r1, r3)
            b3.p1 r1 = r0.f8244i
            b3.g0 r1 = r1.f8703i
            M2.a r2 = r24.e()
            r2.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            r1.b(r2)
        L_0x0242:
            b3.Y r1 = r24.a()
            java.lang.Long r2 = java.lang.Long.valueOf(r9)
            b3.W r1 = r1.f8428o
            java.lang.String r3 = "Upload scheduled in approximately ms"
            r1.b(r2, r3)
            b3.A1 r1 = r0.f8240e
            S(r1)
            r1.n()
            java.lang.Object r2 = r1.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            r2.getClass()
            android.content.Context r3 = r2.f8732a
            boolean r4 = b3.P1.d0(r3)
            b3.Y r5 = r2.f8737f
            if (r4 != 0) goto L_0x0274
            b3.C0389s0.l(r5)
            java.lang.String r4 = "Receiver not registered/enabled"
            b3.W r6 = r5.f8427n
            r6.a(r4)
        L_0x0274:
            boolean r4 = b3.P1.F(r3)
            if (r4 != 0) goto L_0x0284
            b3.C0389s0.l(r5)
            java.lang.String r4 = "Service not registered/enabled"
            b3.W r6 = r5.f8427n
            r6.a(r4)
        L_0x0284:
            r1.q()
            b3.C0389s0.l(r5)
            java.lang.Long r4 = java.lang.Long.valueOf(r9)
            java.lang.String r6 = "Scheduling upload, millis"
            b3.W r5 = r5.f8428o
            r5.b(r4, r6)
            M2.a r2 = r2.f8741k
            r2.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r19 = r4 + r9
            b3.G r2 = b3.H.f8122M
            java.lang.Object r2 = r2.a(r8)
            java.lang.Long r2 = (java.lang.Long) r2
            long r4 = r2.longValue()
            r6 = 0
            long r4 = java.lang.Math.max(r6, r4)
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 >= 0) goto L_0x02c8
            b3.p r2 = r1.r()
            long r4 = r2.f8690c
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L_0x02c1
            goto L_0x02c8
        L_0x02c1:
            b3.p r2 = r1.r()
            r2.b(r9)
        L_0x02c8:
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 24
            if (r2 < r4) goto L_0x0358
            android.content.ComponentName r2 = new android.content.ComponentName
            java.lang.String r4 = "com.google.android.gms.measurement.AppMeasurementJobService"
            r2.<init>(r3, r4)
            int r1 = r1.t()
            android.os.PersistableBundle r4 = new android.os.PersistableBundle
            r4.<init>()
            java.lang.String r5 = "action"
            java.lang.String r6 = "com.google.android.gms.measurement.UPLOAD"
            r4.putString(r5, r6)
            android.app.job.JobInfo$Builder r5 = new android.app.job.JobInfo$Builder
            r5.<init>(r1, r2)
            android.app.job.JobInfo$Builder r1 = r5.setMinimumLatency(r9)
            long r9 = r9 + r9
            android.app.job.JobInfo$Builder r1 = r1.setOverrideDeadline(r9)
            android.app.job.JobInfo$Builder r1 = r1.setExtras(r4)
            android.app.job.JobInfo r1 = r1.build()
            java.lang.reflect.Method r2 = com.google.android.gms.internal.measurement.F.f13225a
            java.lang.String r2 = "jobscheduler"
            java.lang.Object r2 = r3.getSystemService(r2)
            android.app.job.JobScheduler r2 = (android.app.job.JobScheduler) r2
            r2.getClass()
            java.lang.reflect.Method r4 = com.google.android.gms.internal.measurement.F.f13225a
            if (r4 == 0) goto L_0x0354
            int r3 = r3.checkSelfPermission("android.permission.UPDATE_DEVICE_STATS")
            if (r3 == 0) goto L_0x0313
            goto L_0x0354
        L_0x0313:
            java.lang.reflect.Method r3 = com.google.android.gms.internal.measurement.F.f13226b
            if (r3 == 0) goto L_0x0329
            java.lang.Class<android.os.UserHandle> r5 = android.os.UserHandle.class
            r6 = 0
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x032b }
            java.lang.Object r3 = r3.invoke(r5, r7)     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x032b }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x032b }
            if (r3 == 0) goto L_0x0329
            int r6 = r3.intValue()     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x032b }
            goto L_0x0332
        L_0x0329:
            r6 = 0
            goto L_0x0332
        L_0x032b:
            java.lang.String r3 = "JobSchedulerCompat"
            r5 = 6
            android.util.Log.isLoggable(r3, r5)
            goto L_0x0329
        L_0x0332:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0350 }
            r5 = 4
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0350 }
            r6 = 0
            r5[r6] = r1     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0350 }
            java.lang.String r6 = "com.google.android.gms"
            r7 = 1
            r5[r7] = r6     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0350 }
            r6 = 2
            r5[r6] = r3     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0350 }
            java.lang.String r3 = "UploadAlarm"
            r6 = 3
            r5[r6] = r3     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0350 }
            java.lang.Object r3 = r4.invoke(r2, r5)     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0350 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0350 }
            goto L_0x0377
        L_0x0350:
            r2.schedule(r1)
            goto L_0x0377
        L_0x0354:
            r2.schedule(r1)
            goto L_0x0377
        L_0x0358:
            android.app.AlarmManager r2 = r1.f8002e
            if (r2 == 0) goto L_0x0377
            b3.G r3 = b3.H.f8112H
            java.lang.Object r3 = r3.a(r8)
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            long r21 = java.lang.Math.max(r3, r9)
            android.app.PendingIntent r23 = r1.u()
            r18 = 2
            r17 = r2
            r17.setInexactRepeating(r18, r19, r21, r23)
        L_0x0377:
            return
        L_0x0378:
            b3.Y r1 = r24.a()
            java.lang.String r2 = "No network"
            b3.W r1 = r1.f8428o
            r1.a(r2)
            b3.e0 r1 = r24.g0()
            b3.K1 r2 = r1.f8548a
            r2.k0()
            b3.p0 r3 = r2.c()
            r3.m()
            boolean r3 = r1.f8549b
            if (r3 == 0) goto L_0x0398
            goto L_0x03c5
        L_0x0398:
            b3.s0 r3 = r2.f8246l
            android.content.Context r3 = r3.f8732a
            android.content.IntentFilter r4 = new android.content.IntentFilter
            java.lang.String r5 = "android.net.conn.CONNECTIVITY_CHANGE"
            r4.<init>(r5)
            r3.registerReceiver(r1, r4)
            b3.c0 r3 = r2.f8237b
            S(r3)
            boolean r3 = r3.G()
            r1.f8550c = r3
            b3.Y r2 = r2.a()
            boolean r3 = r1.f8550c
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.String r4 = "Registering connectivity change receiver. Network connected"
            b3.W r2 = r2.f8428o
            r2.b(r3, r4)
            r2 = 1
            r1.f8549b = r2
        L_0x03c5:
            b3.A1 r1 = r0.f8240e
            S(r1)
            r1.q()
            return
        L_0x03ce:
            b3.Y r1 = r24.a()
            java.lang.String r2 = "Nothing to upload or uploading impossible"
            b3.W r1 = r1.f8428o
            r1.a(r2)
            b3.e0 r1 = r24.g0()
            r1.a()
            b3.A1 r1 = r0.f8240e
            S(r1)
            r1.q()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.L():void");
    }

    public final void M() {
        c().m();
        if (this.f8254t || this.f8255u || this.f8256v) {
            Y a3 = a();
            a3.f8428o.d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f8254t), Boolean.valueOf(this.f8255u), Boolean.valueOf(this.f8256v));
            return;
        }
        a().f8428o.a("Stopping uploading service(s)");
        ArrayList arrayList = this.f8250p;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ArrayList arrayList2 = this.f8250p;
            D.g(arrayList2);
            arrayList2.clear();
        }
    }

    public final Boolean N(C0345d0 d0Var) {
        try {
            long P9 = d0Var.P();
            C0389s0 s0Var = this.f8246l;
            if (P9 != -2147483648L) {
                if (d0Var.P() == ((long) b.a(s0Var.f8732a).b(0, d0Var.D()).versionCode)) {
                    return Boolean.TRUE;
                }
            } else {
                String str = b.a(s0Var.f8732a).b(0, d0Var.D()).versionName;
                String N9 = d0Var.N();
                if (N9 != null && N9.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final R1 O(String str) {
        String str2 = str;
        C0377o oVar = this.f8238c;
        S(oVar);
        C0345d0 q02 = oVar.q0(str2);
        if (q02 == null || TextUtils.isEmpty(q02.N())) {
            a().f8427n.b(str2, "No app data available; dropping");
            return null;
        }
        Boolean N9 = N(q02);
        if (N9 == null || N9.booleanValue()) {
            String G9 = q02.G();
            String N10 = q02.N();
            long P9 = q02.P();
            C0389s0 s0Var = q02.f8507a;
            C0381p0 p0Var = s0Var.f8738g;
            C0389s0.l(p0Var);
            p0Var.m();
            String str3 = q02.f8517l;
            C0381p0 p0Var2 = s0Var.f8738g;
            C0389s0.l(p0Var2);
            p0Var2.m();
            long j5 = q02.f8518m;
            C0381p0 p0Var3 = s0Var.f8738g;
            C0389s0.l(p0Var3);
            p0Var3.m();
            long j9 = q02.f8519n;
            C0381p0 p0Var4 = s0Var.f8738g;
            C0389s0.l(p0Var4);
            p0Var4.m();
            boolean z9 = q02.f8520o;
            String J9 = q02.J();
            C0381p0 p0Var5 = s0Var.f8738g;
            C0389s0.l(p0Var5);
            p0Var5.m();
            boolean z10 = q02.f8521p;
            Boolean w7 = q02.w();
            long b9 = q02.b();
            C0381p0 p0Var6 = s0Var.f8738g;
            C0389s0.l(p0Var6);
            p0Var6.m();
            ArrayList arrayList = q02.f8524s;
            String g5 = b(str).g();
            boolean y8 = q02.y();
            C0381p0 p0Var7 = s0Var.f8738g;
            C0389s0.l(p0Var7);
            p0Var7.m();
            long j10 = j9;
            long j11 = q02.f8527v;
            E0 b10 = b(str);
            boolean z11 = z10;
            String str4 = n0(str).f8707b;
            C0381p0 p0Var8 = s0Var.f8738g;
            C0389s0.l(p0Var8);
            p0Var8.m();
            int i6 = q02.x;
            C0381p0 p0Var9 = s0Var.f8738g;
            C0389s0.l(p0Var9);
            p0Var9.m();
            long j12 = j11;
            String str5 = str4;
            return new R1(str, G9, N10, P9, str3, j5, j10, (String) null, z9, false, J9, 0, 0, z11, false, w7, b9, (List) arrayList, g5, "", (String) null, y8, j12, b10.f8073b, str5, i6, q02.f8490B, q02.C(), q02.s(), 0, q02.t());
        }
        Y a3 = a();
        a3.f8421g.b(Y.u(str), "App version does not match; dropping. appId");
        return null;
    }

    public final boolean P(String str, String str2) {
        C0377o oVar = this.f8238c;
        S(oVar);
        C0391t M8 = oVar.M("events", str, str2);
        if (M8 == null || M8.f8761c < 1) {
            return true;
        }
        return false;
    }

    public final void U(M1 m12, R1 r12) {
        long j5;
        int i6;
        int i9;
        M1 m13 = m12;
        R1 r13 = r12;
        c().m();
        k0();
        if (Q(r12)) {
            if (!r13.f8359h) {
                a0(r13);
                return;
            }
            P1 j02 = j0();
            String str = m13.f8281b;
            int s02 = j02.s0(str);
            C1868e eVar = this.f8235J;
            if (s02 != 0) {
                j0();
                d0();
                String r7 = P1.r(str, true, 24);
                if (str != null) {
                    i9 = str.length();
                } else {
                    i9 = 0;
                }
                j0();
                P1.C(eVar, r13.f8352a, s02, "_ev", r7, i9);
                return;
            }
            int z9 = j0().z(m12.a(), str);
            if (z9 != 0) {
                j0();
                d0();
                String r9 = P1.r(str, true, 24);
                Object a3 = m12.a();
                if (a3 == null || (!(a3 instanceof String) && !(a3 instanceof CharSequence))) {
                    i6 = 0;
                } else {
                    i6 = a3.toString().length();
                }
                j0();
                P1.C(eVar, r13.f8352a, z9, "_ev", r9, i6);
                return;
            }
            Object A9 = j0().A(m12.a(), str);
            if (A9 != null) {
                boolean equals = "_sid".equals(str);
                long j9 = 0;
                String str2 = r13.f8352a;
                if (equals) {
                    D.g(str2);
                    C0377o oVar = this.f8238c;
                    S(oVar);
                    N1 i02 = oVar.i0(str2, "_sno");
                    if (i02 != null) {
                        Object obj = i02.f8294e;
                        if (obj instanceof Long) {
                            j5 = ((Long) obj).longValue();
                            U(new M1(m13.f8282c, Long.valueOf(j5 + 1), "_sno", m13.f8285f), r13);
                        }
                    }
                    if (i02 != null) {
                        a().j.b(i02.f8294e, "Retrieved last session number from database does not contain a valid (long) value");
                    }
                    C0377o oVar2 = this.f8238c;
                    S(oVar2);
                    C0391t M8 = oVar2.M("events", str2, "_s");
                    if (M8 != null) {
                        Y a7 = a();
                        long j10 = M8.f8761c;
                        a7.f8428o.b(Long.valueOf(j10), "Backfill the session number. Last used session number");
                        j5 = j10;
                    } else {
                        j5 = 0;
                    }
                    U(new M1(m13.f8282c, Long.valueOf(j5 + 1), "_sno", m13.f8285f), r13);
                }
                D.g(str2);
                String str3 = m13.f8285f;
                D.g(str3);
                N1 n1 = r5;
                String str4 = str2;
                N1 n12 = new N1(str2, str3, str, m13.f8282c, A9);
                Y a9 = a();
                C0389s0 s0Var = this.f8246l;
                T t2 = s0Var.j;
                String str5 = n1.f8292c;
                a9.f8428o.c(t2.c(str5), A9, "Setting user property");
                C0377o oVar3 = this.f8238c;
                S(oVar3);
                oVar3.a0();
                try {
                    boolean equals2 = "_id".equals(str5);
                    Object obj2 = n1.f8294e;
                    if (equals2) {
                        C0377o oVar4 = this.f8238c;
                        S(oVar4);
                        N1 i03 = oVar4.i0(str4, "_id");
                        if (i03 != null && !obj2.equals(i03.f8294e)) {
                            C0377o oVar5 = this.f8238c;
                            S(oVar5);
                            oVar5.g0(str4, "_lair");
                        }
                    }
                    a0(r13);
                    C0377o oVar6 = this.f8238c;
                    S(oVar6);
                    boolean h02 = oVar6.h0(n1);
                    if ("_sid".equals(str)) {
                        C0342c0 c0Var = this.f8242g;
                        S(c0Var);
                        String str6 = r13.f8371u;
                        if (!TextUtils.isEmpty(str6)) {
                            j9 = c0Var.X(str6.getBytes(Charset.forName(Utf8Charset.NAME)));
                        }
                        long j11 = j9;
                        C0377o oVar7 = this.f8238c;
                        S(oVar7);
                        C0345d0 q02 = oVar7.q0(str4);
                        if (q02 != null) {
                            q02.A(j11);
                            if (q02.o()) {
                                C0377o oVar8 = this.f8238c;
                                S(oVar8);
                                oVar8.r0(q02, false);
                            }
                        }
                    }
                    C0377o oVar9 = this.f8238c;
                    S(oVar9);
                    oVar9.b0();
                    if (!h02) {
                        a().f8421g.c(s0Var.j.c(str5), obj2, "Too many unique user properties are set. Ignoring user property");
                        j0();
                        P1.C(eVar, str4, 9, (String) null, (String) null, 0);
                    }
                    C0377o oVar10 = this.f8238c;
                    S(oVar10);
                    oVar10.c0();
                } catch (Throwable th) {
                    C0377o oVar11 = this.f8238c;
                    S(oVar11);
                    oVar11.c0();
                    throw th;
                }
            }
        }
    }

    public final void V(String str, R1 r12) {
        long j5;
        c().m();
        k0();
        if (Q(r12)) {
            if (!r12.f8359h) {
                a0(r12);
                return;
            }
            Boolean T7 = T(r12);
            if (!"_npa".equals(str) || T7 == null) {
                Y a3 = a();
                C0389s0 s0Var = this.f8246l;
                a3.f8427n.b(s0Var.j.c(str), "Removing user property");
                C0377o oVar = this.f8238c;
                S(oVar);
                oVar.a0();
                try {
                    a0(r12);
                    boolean equals = "_id".equals(str);
                    String str2 = r12.f8352a;
                    if (equals) {
                        C0377o oVar2 = this.f8238c;
                        S(oVar2);
                        D.g(str2);
                        oVar2.g0(str2, "_lair");
                    }
                    C0377o oVar3 = this.f8238c;
                    S(oVar3);
                    D.g(str2);
                    oVar3.g0(str2, str);
                    C0377o oVar4 = this.f8238c;
                    S(oVar4);
                    oVar4.b0();
                    a().f8427n.b(s0Var.j.c(str), "User property removed");
                    C0377o oVar5 = this.f8238c;
                    S(oVar5);
                    oVar5.c0();
                } catch (Throwable th) {
                    C0377o oVar6 = this.f8238c;
                    S(oVar6);
                    oVar6.c0();
                    throw th;
                }
            } else {
                a().f8427n.a("Falling back to manifest metadata value for ad personalization");
                e().getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (true != T7.booleanValue()) {
                    j5 = 0;
                } else {
                    j5 = 1;
                }
                U(new M1(currentTimeMillis, Long.valueOf(j5), "_npa", "auto"), r12);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x0278 A[Catch:{ RuntimeException -> 0x0213, all -> 0x01cb }] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x029e A[Catch:{ NameNotFoundException -> 0x02c2, all -> 0x02b3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x02b6 A[SYNTHETIC, Splitter:B:117:0x02b6] */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x034a A[Catch:{ NameNotFoundException -> 0x02c2, all -> 0x02b3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x0367 A[Catch:{ NameNotFoundException -> 0x02c2, all -> 0x02b3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x03d2 A[Catch:{ NameNotFoundException -> 0x02c2, all -> 0x02b3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0101 A[Catch:{ all -> 0x00bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0107 A[Catch:{ all -> 0x00bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0111 A[SYNTHETIC, Splitter:B:49:0x0111] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x011e A[Catch:{ all -> 0x00bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x012c A[Catch:{ all -> 0x00bc }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W(b3.R1 r28) {
        /*
            r27 = this;
            r1 = r27
            r2 = r28
            b3.s0 r3 = r1.f8246l
            java.lang.String r4 = "_sysu"
            java.lang.String r5 = "_sys"
            java.lang.String r6 = "_pfo"
            java.lang.String r0 = "com.android.vending"
            java.lang.String r7 = "_npa"
            java.lang.String r8 = "_uwa"
            b3.p0 r9 = r27.c()
            r9.m()
            r27.k0()
            I2.D.g(r28)
            java.lang.String r9 = r2.f8352a
            I2.D.d(r9)
            boolean r10 = Q(r28)
            if (r10 != 0) goto L_0x002b
            return
        L_0x002b:
            b3.o r10 = r1.f8238c
            S(r10)
            b3.d0 r10 = r10.q0(r9)
            r11 = 0
            r12 = 0
            if (r10 == 0) goto L_0x0063
            java.lang.String r14 = r10.G()
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            if (r14 == 0) goto L_0x0063
            java.lang.String r14 = r2.f8353b
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            if (r14 != 0) goto L_0x0063
            r10.f(r12)
            b3.o r14 = r1.f8238c
            S(r14)
            r14.r0(r10, r11)
            b3.l0 r10 = r1.f8236a
            S(r10)
            r10.m()
            u.e r10 = r10.f8639i
            r10.remove(r9)
        L_0x0063:
            boolean r10 = r2.f8359h
            if (r10 != 0) goto L_0x006b
            r27.a0(r28)
            return
        L_0x006b:
            long r14 = r2.f8362l
            int r10 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r10 != 0) goto L_0x007c
            M2.a r10 = r27.e()
            r10.getClass()
            long r14 = java.lang.System.currentTimeMillis()
        L_0x007c:
            r10 = 1
            int r12 = r2.f8363m
            if (r12 == 0) goto L_0x0097
            if (r12 == r10) goto L_0x0097
            b3.Y r13 = r27.a()
            b3.X r11 = b3.Y.u(r9)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r10 = "Incorrect app type, assuming installed app. appId, appType"
            b3.W r13 = r13.j
            r13.c(r11, r12, r10)
            r12 = 0
        L_0x0097:
            b3.o r10 = r1.f8238c
            S(r10)
            r10.a0()
            b3.o r10 = r1.f8238c     // Catch:{ all -> 0x00bc }
            S(r10)     // Catch:{ all -> 0x00bc }
            b3.N1 r10 = r10.i0(r9, r7)     // Catch:{ all -> 0x00bc }
            java.lang.Boolean r11 = T(r28)     // Catch:{ all -> 0x00bc }
            r13 = r3
            r22 = r4
            if (r10 == 0) goto L_0x00c0
            java.lang.String r3 = "auto"
            java.lang.String r4 = r10.f8291b     // Catch:{ all -> 0x00bc }
            boolean r3 = r3.equals(r4)     // Catch:{ all -> 0x00bc }
            if (r3 == 0) goto L_0x00f4
            goto L_0x00c0
        L_0x00bc:
            r0 = move-exception
            r4 = r1
            goto L_0x0407
        L_0x00c0:
            if (r11 == 0) goto L_0x00ef
            b3.M1 r3 = new b3.M1     // Catch:{ all -> 0x00bc }
            java.lang.String r20 = "_npa"
            boolean r4 = r11.booleanValue()     // Catch:{ all -> 0x00bc }
            r7 = 1
            if (r7 == r4) goto L_0x00d0
            r16 = 0
            goto L_0x00d2
        L_0x00d0:
            r16 = 1
        L_0x00d2:
            java.lang.Long r19 = java.lang.Long.valueOf(r16)     // Catch:{ all -> 0x00bc }
            java.lang.String r21 = "auto"
            r16 = r3
            r17 = r14
            r16.<init>(r17, r19, r20, r21)     // Catch:{ all -> 0x00bc }
            if (r10 == 0) goto L_0x00eb
            java.lang.Object r4 = r10.f8294e     // Catch:{ all -> 0x00bc }
            java.lang.Long r7 = r3.f8283d     // Catch:{ all -> 0x00bc }
            boolean r4 = r4.equals(r7)     // Catch:{ all -> 0x00bc }
            if (r4 != 0) goto L_0x00f4
        L_0x00eb:
            r1.U(r3, r2)     // Catch:{ all -> 0x00bc }
            goto L_0x00f4
        L_0x00ef:
            if (r10 == 0) goto L_0x00f4
            r1.V(r7, r2)     // Catch:{ all -> 0x00bc }
        L_0x00f4:
            b3.g r3 = r27.d0()     // Catch:{ all -> 0x00bc }
            b3.G r4 = b3.H.f8159d1     // Catch:{ all -> 0x00bc }
            r7 = 0
            boolean r3 = r3.w(r7, r4)     // Catch:{ all -> 0x00bc }
            if (r3 == 0) goto L_0x0107
            long r3 = r2.f8350D     // Catch:{ all -> 0x00bc }
            r1.Z(r2, r3)     // Catch:{ all -> 0x00bc }
            goto L_0x010a
        L_0x0107:
            r1.Z(r2, r14)     // Catch:{ all -> 0x00bc }
        L_0x010a:
            r27.a0(r28)     // Catch:{ all -> 0x00bc }
            java.lang.String r3 = "events"
            if (r12 != 0) goto L_0x011e
            b3.o r4 = r1.f8238c     // Catch:{ all -> 0x00bc }
            S(r4)     // Catch:{ all -> 0x00bc }
            java.lang.String r10 = "_f"
            b3.t r3 = r4.M(r3, r9, r10)     // Catch:{ all -> 0x00bc }
            r4 = 0
            goto L_0x012a
        L_0x011e:
            b3.o r4 = r1.f8238c     // Catch:{ all -> 0x00bc }
            S(r4)     // Catch:{ all -> 0x00bc }
            java.lang.String r10 = "_v"
            b3.t r3 = r4.M(r3, r9, r10)     // Catch:{ all -> 0x00bc }
            r4 = 1
        L_0x012a:
            if (r3 != 0) goto L_0x03d2
            r10 = 3600000(0x36ee80, double:1.7786363E-317)
            long r16 = r14 / r10
            r18 = 1
            long r16 = r16 + r18
            long r16 = r16 * r10
            java.lang.String r3 = "_dac"
            java.lang.String r10 = "_et"
            java.lang.String r11 = "_r"
            java.lang.String r12 = "_c"
            boolean r7 = r2.f8365o
            if (r4 != 0) goto L_0x0383
            b3.M1 r4 = new b3.M1     // Catch:{ all -> 0x00bc }
            java.lang.String r20 = "_fot"
            java.lang.Long r19 = java.lang.Long.valueOf(r16)     // Catch:{ all -> 0x00bc }
            java.lang.String r21 = "auto"
            r16 = r4
            r17 = r14
            r16.<init>(r17, r19, r20, r21)     // Catch:{ all -> 0x00bc }
            r1.U(r4, r2)     // Catch:{ all -> 0x00bc }
            b3.p0 r4 = r27.c()     // Catch:{ all -> 0x00bc }
            r4.m()     // Catch:{ all -> 0x00bc }
            b3.i0 r4 = r1.f8245k     // Catch:{ all -> 0x00bc }
            I2.D.g(r4)     // Catch:{ all -> 0x00bc }
            b3.s0 r2 = r4.f8610b
            if (r9 == 0) goto L_0x016d
            boolean r16 = r9.isEmpty()     // Catch:{ all -> 0x01cb }
            if (r16 == 0) goto L_0x0175
        L_0x016d:
            r26 = r9
            r25 = r13
            r23 = r14
            goto L_0x0240
        L_0x0175:
            r23 = r14
            b3.p0 r14 = r2.f8738g     // Catch:{ all -> 0x01cb }
            android.content.Context r15 = r2.f8732a
            b3.C0389s0.l(r14)     // Catch:{ all -> 0x01cb }
            r14.m()     // Catch:{ all -> 0x01cb }
            boolean r14 = r4.a()     // Catch:{ all -> 0x01cb }
            r25 = r13
            b3.Y r13 = r2.f8737f
            if (r14 != 0) goto L_0x0199
            b3.C0389s0.l(r13)     // Catch:{ all -> 0x00bc }
            b3.W r0 = r13.f8426m     // Catch:{ all -> 0x00bc }
            java.lang.String r2 = "Install Referrer Reporter is not available"
            r0.a(r2)     // Catch:{ all -> 0x00bc }
            r26 = r9
            goto L_0x024c
        L_0x0199:
            D1.b r14 = new D1.b     // Catch:{ all -> 0x01cb }
            r14.<init>((b3.C0360i0) r4, (java.lang.String) r9)     // Catch:{ all -> 0x01cb }
            b3.p0 r2 = r2.f8738g     // Catch:{ all -> 0x01cb }
            b3.C0389s0.l(r2)     // Catch:{ all -> 0x01cb }
            r2.m()     // Catch:{ all -> 0x01cb }
            android.content.Intent r2 = new android.content.Intent     // Catch:{ all -> 0x01cb }
            java.lang.String r1 = "com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE"
            r2.<init>(r1)     // Catch:{ all -> 0x01cb }
            android.content.ComponentName r1 = new android.content.ComponentName     // Catch:{ all -> 0x01cb }
            r26 = r9
            java.lang.String r9 = "com.google.android.finsky.externalreferrer.GetInstallReferrerService"
            r1.<init>(r0, r9)     // Catch:{ all -> 0x01cb }
            r2.setComponent(r1)     // Catch:{ all -> 0x01cb }
            android.content.pm.PackageManager r1 = r15.getPackageManager()     // Catch:{ all -> 0x01cb }
            if (r1 != 0) goto L_0x01d0
            b3.C0389s0.l(r13)     // Catch:{ all -> 0x01cb }
            b3.W r0 = r13.f8424k     // Catch:{ all -> 0x01cb }
            java.lang.String r1 = "Failed to obtain Package Manager to verify binding conditions for Install Referrer"
            r0.a(r1)     // Catch:{ all -> 0x01cb }
            goto L_0x024c
        L_0x01cb:
            r0 = move-exception
            r4 = r27
            goto L_0x0407
        L_0x01d0:
            r9 = 0
            java.util.List r1 = r1.queryIntentServices(r2, r9)     // Catch:{ all -> 0x01cb }
            if (r1 == 0) goto L_0x0235
            boolean r16 = r1.isEmpty()     // Catch:{ all -> 0x01cb }
            if (r16 != 0) goto L_0x0235
            java.lang.Object r1 = r1.get(r9)     // Catch:{ all -> 0x01cb }
            android.content.pm.ResolveInfo r1 = (android.content.pm.ResolveInfo) r1     // Catch:{ all -> 0x01cb }
            android.content.pm.ServiceInfo r1 = r1.serviceInfo     // Catch:{ all -> 0x01cb }
            if (r1 == 0) goto L_0x024c
            java.lang.String r9 = r1.packageName     // Catch:{ all -> 0x01cb }
            java.lang.String r1 = r1.name     // Catch:{ all -> 0x01cb }
            if (r1 == 0) goto L_0x022a
            boolean r0 = r0.equals(r9)     // Catch:{ all -> 0x01cb }
            if (r0 == 0) goto L_0x022a
            boolean r0 = r4.a()     // Catch:{ all -> 0x01cb }
            if (r0 == 0) goto L_0x022a
            android.content.Intent r0 = new android.content.Intent     // Catch:{ all -> 0x01cb }
            r0.<init>(r2)     // Catch:{ all -> 0x01cb }
            L2.a r1 = L2.a.b()     // Catch:{ RuntimeException -> 0x0213 }
            r2 = 1
            boolean r0 = r1.a(r15, r0, r14, r2)     // Catch:{ RuntimeException -> 0x0213 }
            b3.C0389s0.l(r13)     // Catch:{ RuntimeException -> 0x0213 }
            b3.W r1 = r13.f8428o     // Catch:{ RuntimeException -> 0x0213 }
            java.lang.String r2 = "Install Referrer Service is"
            if (r0 == 0) goto L_0x0215
            java.lang.String r0 = "available"
            goto L_0x0217
        L_0x0213:
            r0 = move-exception
            goto L_0x021b
        L_0x0215:
            java.lang.String r0 = "not available"
        L_0x0217:
            r1.b(r0, r2)     // Catch:{ RuntimeException -> 0x0213 }
            goto L_0x024c
        L_0x021b:
            b3.C0389s0.l(r13)     // Catch:{ all -> 0x01cb }
            b3.W r1 = r13.f8421g     // Catch:{ all -> 0x01cb }
            java.lang.String r2 = "Exception occurred while binding to Install Referrer Service"
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x01cb }
            r1.b(r0, r2)     // Catch:{ all -> 0x01cb }
            goto L_0x024c
        L_0x022a:
            b3.C0389s0.l(r13)     // Catch:{ all -> 0x01cb }
            b3.W r0 = r13.j     // Catch:{ all -> 0x01cb }
            java.lang.String r1 = "Play Store version 8.3.73 or higher required for Install Referrer"
            r0.a(r1)     // Catch:{ all -> 0x01cb }
            goto L_0x024c
        L_0x0235:
            b3.C0389s0.l(r13)     // Catch:{ all -> 0x01cb }
            b3.W r0 = r13.f8426m     // Catch:{ all -> 0x01cb }
            java.lang.String r1 = "Play Service for fetching Install Referrer is unavailable on device"
            r0.a(r1)     // Catch:{ all -> 0x01cb }
            goto L_0x024c
        L_0x0240:
            b3.Y r0 = r2.f8737f     // Catch:{ all -> 0x01cb }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x01cb }
            b3.W r0 = r0.f8424k     // Catch:{ all -> 0x01cb }
            java.lang.String r1 = "Install Referrer Reporter was called with invalid app package name"
            r0.a(r1)     // Catch:{ all -> 0x01cb }
        L_0x024c:
            b3.p0 r0 = r27.c()     // Catch:{ all -> 0x01cb }
            r0.m()     // Catch:{ all -> 0x01cb }
            r27.k0()     // Catch:{ all -> 0x01cb }
            android.os.Bundle r1 = new android.os.Bundle     // Catch:{ all -> 0x01cb }
            r1.<init>()     // Catch:{ all -> 0x01cb }
            r13 = 1
            r1.putLong(r12, r13)     // Catch:{ all -> 0x01cb }
            r1.putLong(r11, r13)     // Catch:{ all -> 0x01cb }
            r11 = 0
            r1.putLong(r8, r11)     // Catch:{ all -> 0x01cb }
            r1.putLong(r6, r11)     // Catch:{ all -> 0x01cb }
            r1.putLong(r5, r11)     // Catch:{ all -> 0x01cb }
            r2 = r22
            r1.putLong(r2, r11)     // Catch:{ all -> 0x01cb }
            r1.putLong(r10, r13)     // Catch:{ all -> 0x01cb }
            if (r7 == 0) goto L_0x027b
            r1.putLong(r3, r13)     // Catch:{ all -> 0x01cb }
        L_0x027b:
            I2.D.g(r26)     // Catch:{ all -> 0x01cb }
            r4 = r27
            b3.o r0 = r4.f8238c     // Catch:{ all -> 0x02b3 }
            S(r0)     // Catch:{ all -> 0x02b3 }
            I2.D.d(r26)     // Catch:{ all -> 0x02b3 }
            r0.m()     // Catch:{ all -> 0x02b3 }
            r0.n()     // Catch:{ all -> 0x02b3 }
            r3 = r26
            long r11 = r0.A(r3)     // Catch:{ all -> 0x02b3 }
            r7 = r25
            android.content.Context r0 = r7.f8732a     // Catch:{ all -> 0x02b3 }
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch:{ all -> 0x02b3 }
            if (r0 != 0) goto L_0x02b6
            b3.Y r0 = r27.a()     // Catch:{ all -> 0x02b3 }
            b3.W r0 = r0.f8421g     // Catch:{ all -> 0x02b3 }
            java.lang.String r2 = "PackageManager is null, first open report might be inaccurate. appId"
            b3.X r3 = b3.Y.u(r3)     // Catch:{ all -> 0x02b3 }
            r0.b(r3, r2)     // Catch:{ all -> 0x02b3 }
            r9 = r28
        L_0x02af:
            r2 = 0
            goto L_0x0363
        L_0x02b3:
            r0 = move-exception
            goto L_0x0407
        L_0x02b6:
            android.content.Context r0 = r7.f8732a     // Catch:{ NameNotFoundException -> 0x02c2 }
            L1.d r0 = O2.b.a(r0)     // Catch:{ NameNotFoundException -> 0x02c2 }
            r9 = 0
            android.content.pm.PackageInfo r0 = r0.b(r9, r3)     // Catch:{ NameNotFoundException -> 0x02c2 }
            goto L_0x02d3
        L_0x02c2:
            r0 = move-exception
            b3.Y r9 = r27.a()     // Catch:{ all -> 0x02b3 }
            b3.W r9 = r9.f8421g     // Catch:{ all -> 0x02b3 }
            java.lang.String r10 = "Package info is null, first open report might be inaccurate. appId"
            b3.X r13 = b3.Y.u(r3)     // Catch:{ all -> 0x02b3 }
            r9.c(r13, r0, r10)     // Catch:{ all -> 0x02b3 }
            r0 = 0
        L_0x02d3:
            if (r0 == 0) goto L_0x0328
            long r9 = r0.firstInstallTime     // Catch:{ all -> 0x02b3 }
            r13 = 0
            int r15 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r15 == 0) goto L_0x0328
            long r13 = r0.lastUpdateTime     // Catch:{ all -> 0x02b3 }
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 == 0) goto L_0x0307
            b3.g r0 = r27.d0()     // Catch:{ all -> 0x02b3 }
            b3.G r9 = b3.H.f8117J0     // Catch:{ all -> 0x02b3 }
            r10 = 0
            boolean r0 = r0.w(r10, r9)     // Catch:{ all -> 0x02b3 }
            if (r0 == 0) goto L_0x0301
            r13 = 0
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 != 0) goto L_0x02ff
            r13 = 1
            r1.putLong(r8, r13)     // Catch:{ all -> 0x02b3 }
            r0 = 0
            r11 = 0
            goto L_0x0309
        L_0x02ff:
            r0 = 0
            goto L_0x0309
        L_0x0301:
            r13 = 1
            r1.putLong(r8, r13)     // Catch:{ all -> 0x02b3 }
            goto L_0x02ff
        L_0x0307:
            r10 = 0
            r0 = 1
        L_0x0309:
            b3.M1 r8 = new b3.M1     // Catch:{ all -> 0x02b3 }
            java.lang.String r20 = "_fi"
            r9 = 1
            if (r9 == r0) goto L_0x0313
            r13 = 0
            goto L_0x0315
        L_0x0313:
            r13 = 1
        L_0x0315:
            java.lang.Long r19 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x02b3 }
            java.lang.String r21 = "auto"
            r16 = r8
            r17 = r23
            r16.<init>(r17, r19, r20, r21)     // Catch:{ all -> 0x02b3 }
            r9 = r28
            r4.U(r8, r9)     // Catch:{ all -> 0x02b3 }
            goto L_0x032b
        L_0x0328:
            r9 = r28
            r10 = 0
        L_0x032b:
            android.content.Context r0 = r7.f8732a     // Catch:{ NameNotFoundException -> 0x0337 }
            L1.d r0 = O2.b.a(r0)     // Catch:{ NameNotFoundException -> 0x0337 }
            r7 = 0
            android.content.pm.ApplicationInfo r7 = r0.a(r7, r3)     // Catch:{ NameNotFoundException -> 0x0337 }
            goto L_0x0348
        L_0x0337:
            r0 = move-exception
            b3.Y r7 = r27.a()     // Catch:{ all -> 0x02b3 }
            b3.W r7 = r7.f8421g     // Catch:{ all -> 0x02b3 }
            java.lang.String r8 = "Application info is null, first open report might be inaccurate. appId"
            b3.X r3 = b3.Y.u(r3)     // Catch:{ all -> 0x02b3 }
            r7.c(r3, r0, r8)     // Catch:{ all -> 0x02b3 }
            r7 = r10
        L_0x0348:
            if (r7 == 0) goto L_0x02af
            int r0 = r7.flags     // Catch:{ all -> 0x02b3 }
            r3 = 1
            r0 = r0 & r3
            if (r0 == 0) goto L_0x0356
            r13 = 1
            r1.putLong(r5, r13)     // Catch:{ all -> 0x02b3 }
            goto L_0x0358
        L_0x0356:
            r13 = 1
        L_0x0358:
            int r0 = r7.flags     // Catch:{ all -> 0x02b3 }
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x02af
            r1.putLong(r2, r13)     // Catch:{ all -> 0x02b3 }
            goto L_0x02af
        L_0x0363:
            int r0 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r0 < 0) goto L_0x036a
            r1.putLong(r6, r11)     // Catch:{ all -> 0x02b3 }
        L_0x036a:
            b3.w r0 = new b3.w     // Catch:{ all -> 0x02b3 }
            java.lang.String r17 = "_f"
            b3.v r2 = new b3.v     // Catch:{ all -> 0x02b3 }
            r2.<init>(r1)     // Catch:{ all -> 0x02b3 }
            java.lang.String r19 = "auto"
            r16 = r0
            r18 = r2
            r20 = r23
            r16.<init>(r17, r18, r19, r20)     // Catch:{ all -> 0x02b3 }
            r4.i(r0, r9)     // Catch:{ all -> 0x02b3 }
            goto L_0x03f6
        L_0x0383:
            r4 = r1
            r9 = r2
            r23 = r14
            b3.M1 r0 = new b3.M1     // Catch:{ all -> 0x02b3 }
            java.lang.String r20 = "_fvt"
            java.lang.Long r19 = java.lang.Long.valueOf(r16)     // Catch:{ all -> 0x02b3 }
            java.lang.String r21 = "auto"
            r16 = r0
            r17 = r23
            r16.<init>(r17, r19, r20, r21)     // Catch:{ all -> 0x02b3 }
            r4.U(r0, r9)     // Catch:{ all -> 0x02b3 }
            b3.p0 r0 = r27.c()     // Catch:{ all -> 0x02b3 }
            r0.m()     // Catch:{ all -> 0x02b3 }
            r27.k0()     // Catch:{ all -> 0x02b3 }
            android.os.Bundle r0 = new android.os.Bundle     // Catch:{ all -> 0x02b3 }
            r0.<init>()     // Catch:{ all -> 0x02b3 }
            r1 = 1
            r0.putLong(r12, r1)     // Catch:{ all -> 0x02b3 }
            r0.putLong(r11, r1)     // Catch:{ all -> 0x02b3 }
            r0.putLong(r10, r1)     // Catch:{ all -> 0x02b3 }
            if (r7 == 0) goto L_0x03ba
            r0.putLong(r3, r1)     // Catch:{ all -> 0x02b3 }
        L_0x03ba:
            b3.w r1 = new b3.w     // Catch:{ all -> 0x02b3 }
            java.lang.String r17 = "_v"
            b3.v r2 = new b3.v     // Catch:{ all -> 0x02b3 }
            r2.<init>(r0)     // Catch:{ all -> 0x02b3 }
            java.lang.String r19 = "auto"
            r16 = r1
            r18 = r2
            r20 = r23
            r16.<init>(r17, r18, r19, r20)     // Catch:{ all -> 0x02b3 }
            r4.i(r1, r9)     // Catch:{ all -> 0x02b3 }
            goto L_0x03f6
        L_0x03d2:
            r4 = r1
            r9 = r2
            r23 = r14
            boolean r0 = r9.f8360i     // Catch:{ all -> 0x02b3 }
            if (r0 == 0) goto L_0x03f6
            android.os.Bundle r0 = new android.os.Bundle     // Catch:{ all -> 0x02b3 }
            r0.<init>()     // Catch:{ all -> 0x02b3 }
            b3.w r1 = new b3.w     // Catch:{ all -> 0x02b3 }
            java.lang.String r17 = "_cd"
            b3.v r2 = new b3.v     // Catch:{ all -> 0x02b3 }
            r2.<init>(r0)     // Catch:{ all -> 0x02b3 }
            java.lang.String r19 = "auto"
            r16 = r1
            r18 = r2
            r20 = r23
            r16.<init>(r17, r18, r19, r20)     // Catch:{ all -> 0x02b3 }
            r4.i(r1, r9)     // Catch:{ all -> 0x02b3 }
        L_0x03f6:
            b3.o r0 = r4.f8238c     // Catch:{ all -> 0x02b3 }
            S(r0)     // Catch:{ all -> 0x02b3 }
            r0.b0()     // Catch:{ all -> 0x02b3 }
            b3.o r0 = r4.f8238c
            S(r0)
            r0.c0()
            return
        L_0x0407:
            b3.o r1 = r4.f8238c
            S(r1)
            r1.c0()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.W(b3.R1):void");
    }

    public final void X(C0347e eVar, R1 r12) {
        C0397w wVar;
        D.d(eVar.f8538a);
        D.g(eVar.f8539b);
        D.g(eVar.f8540c);
        D.d(eVar.f8540c.f8281b);
        c().m();
        k0();
        if (Q(r12)) {
            if (!r12.f8359h) {
                a0(r12);
                return;
            }
            C0347e eVar2 = new C0347e(eVar);
            boolean z9 = false;
            eVar2.f8542e = false;
            C0377o oVar = this.f8238c;
            S(oVar);
            oVar.a0();
            try {
                C0377o oVar2 = this.f8238c;
                S(oVar2);
                String str = eVar2.f8538a;
                D.g(str);
                C0347e m02 = oVar2.m0(str, eVar2.f8540c.f8281b);
                C0389s0 s0Var = this.f8246l;
                if (m02 != null) {
                    if (!m02.f8539b.equals(eVar2.f8539b)) {
                        a().j.d("Updating a conditional user property with different origin. name, origin, origin (from DB)", s0Var.j.c(eVar2.f8540c.f8281b), eVar2.f8539b, m02.f8539b);
                    }
                }
                if (m02 != null && m02.f8542e) {
                    eVar2.f8539b = m02.f8539b;
                    eVar2.f8541d = m02.f8541d;
                    eVar2.f8545h = m02.f8545h;
                    eVar2.f8543f = m02.f8543f;
                    eVar2.f8546i = m02.f8546i;
                    eVar2.f8542e = true;
                    M1 m12 = eVar2.f8540c;
                    eVar2.f8540c = new M1(m02.f8540c.f8282c, m12.a(), m12.f8281b, m02.f8540c.f8285f);
                } else if (TextUtils.isEmpty(eVar2.f8543f)) {
                    M1 m13 = eVar2.f8540c;
                    eVar2.f8540c = new M1(eVar2.f8541d, m13.a(), m13.f8281b, eVar2.f8540c.f8285f);
                    eVar2.f8542e = true;
                    z9 = true;
                }
                if (eVar2.f8542e) {
                    M1 m14 = eVar2.f8540c;
                    String str2 = eVar2.f8538a;
                    D.g(str2);
                    String str3 = eVar2.f8539b;
                    String str4 = m14.f8281b;
                    long j5 = m14.f8282c;
                    Object a3 = m14.a();
                    D.g(a3);
                    N1 n1 = new N1(str2, str3, str4, j5, a3);
                    Object obj = n1.f8294e;
                    String str5 = n1.f8292c;
                    C0377o oVar3 = this.f8238c;
                    S(oVar3);
                    if (oVar3.h0(n1)) {
                        a().f8427n.d("User property updated immediately", eVar2.f8538a, s0Var.j.c(str5), obj);
                    } else {
                        a().f8421g.d("(2)Too many active user properties, ignoring", Y.u(eVar2.f8538a), s0Var.j.c(str5), obj);
                    }
                    if (z9 && (wVar = eVar2.f8546i) != null) {
                        l(new C0397w(wVar, eVar2.f8541d), r12);
                    }
                }
                C0377o oVar4 = this.f8238c;
                S(oVar4);
                if (oVar4.l0(eVar2)) {
                    a().f8427n.d("Conditional property added", eVar2.f8538a, s0Var.j.c(eVar2.f8540c.f8281b), eVar2.f8540c.a());
                } else {
                    a().f8421g.d("Too many conditional properties, ignoring", Y.u(eVar2.f8538a), s0Var.j.c(eVar2.f8540c.f8281b), eVar2.f8540c.a());
                }
                C0377o oVar5 = this.f8238c;
                S(oVar5);
                oVar5.b0();
                C0377o oVar6 = this.f8238c;
                S(oVar6);
                oVar6.c0();
            } catch (Throwable th) {
                C0377o oVar7 = this.f8238c;
                S(oVar7);
                oVar7.c0();
                throw th;
            }
        }
    }

    public final void Y(C0347e eVar, R1 r12) {
        Bundle bundle;
        D.d(eVar.f8538a);
        D.g(eVar.f8540c);
        D.d(eVar.f8540c.f8281b);
        c().m();
        k0();
        if (Q(r12)) {
            if (!r12.f8359h) {
                a0(r12);
                return;
            }
            C0377o oVar = this.f8238c;
            S(oVar);
            oVar.a0();
            try {
                a0(r12);
                String str = eVar.f8538a;
                D.g(str);
                C0377o oVar2 = this.f8238c;
                S(oVar2);
                C0347e m02 = oVar2.m0(str, eVar.f8540c.f8281b);
                C0389s0 s0Var = this.f8246l;
                if (m02 != null) {
                    a().f8427n.c(eVar.f8538a, s0Var.j.c(eVar.f8540c.f8281b), "Removing conditional user property");
                    C0377o oVar3 = this.f8238c;
                    S(oVar3);
                    oVar3.n0(str, eVar.f8540c.f8281b);
                    if (m02.f8542e) {
                        C0377o oVar4 = this.f8238c;
                        S(oVar4);
                        oVar4.g0(str, eVar.f8540c.f8281b);
                    }
                    C0397w wVar = eVar.f8547k;
                    if (wVar != null) {
                        C0395v vVar = wVar.f8795b;
                        if (vVar != null) {
                            bundle = vVar.f();
                        } else {
                            bundle = null;
                        }
                        C0397w P9 = j0().P(wVar.f8794a, bundle, m02.f8539b, wVar.f8797d, true);
                        D.g(P9);
                        l(P9, r12);
                    }
                } else {
                    a().j.c(Y.u(eVar.f8538a), s0Var.j.c(eVar.f8540c.f8281b), "Conditional user property doesn't exist");
                }
                C0377o oVar5 = this.f8238c;
                S(oVar5);
                oVar5.b0();
                C0377o oVar6 = this.f8238c;
                S(oVar6);
                oVar6.c0();
            } catch (Throwable th) {
                C0377o oVar7 = this.f8238c;
                S(oVar7);
                oVar7.c0();
                throw th;
            }
        }
    }

    public final void Z(R1 r12, long j5) {
        boolean z9;
        C0377o oVar = this.f8238c;
        S(oVar);
        String str = r12.f8352a;
        D.g(str);
        C0345d0 q02 = oVar.q0(str);
        if (q02 != null) {
            j0();
            String G9 = q02.G();
            String str2 = r12.f8353b;
            boolean isEmpty = TextUtils.isEmpty(str2);
            boolean isEmpty2 = TextUtils.isEmpty(G9);
            if (!isEmpty && !isEmpty2) {
                D.g(str2);
                if (!str2.equals(G9)) {
                    a().j.b(Y.u(q02.D()), "New GMP App Id passed in. Removing cached database data. appId");
                    C0377o oVar2 = this.f8238c;
                    S(oVar2);
                    C0389s0 s0Var = (C0389s0) oVar2.f2148b;
                    String D9 = q02.D();
                    oVar2.n();
                    oVar2.m();
                    D.d(D9);
                    try {
                        SQLiteDatabase d02 = oVar2.d0();
                        String[] strArr = {D9};
                        int delete = d02.delete("events", "app_id=?", strArr) + d02.delete("user_attributes", "app_id=?", strArr) + d02.delete("conditional_properties", "app_id=?", strArr) + d02.delete("apps", "app_id=?", strArr) + d02.delete("raw_events", "app_id=?", strArr) + d02.delete("raw_events_metadata", "app_id=?", strArr) + d02.delete("event_filters", "app_id=?", strArr) + d02.delete("property_filters", "app_id=?", strArr) + d02.delete("audience_filter_values", "app_id=?", strArr) + d02.delete("consent_settings", "app_id=?", strArr) + d02.delete("default_event_params", "app_id=?", strArr) + d02.delete("trigger_uris", "app_id=?", strArr);
                        C0581m3 m3Var = (C0581m3) C0576l3.f13581b.f13582a.f5284a;
                        if (s0Var.f8735d.w((String) null, H.f8174j1)) {
                            delete += d02.delete("no_data_mode_events", "app_id=?", strArr);
                        }
                        if (delete > 0) {
                            Y y8 = s0Var.f8737f;
                            C0389s0.l(y8);
                            y8.f8428o.c(D9, Integer.valueOf(delete), "Deleted application data. app, records");
                        }
                    } catch (SQLiteException e9) {
                        Y y9 = s0Var.f8737f;
                        C0389s0.l(y9);
                        y9.f8421g.c(Y.u(D9), e9, "Error deleting application data. appId, error");
                    }
                    q02 = null;
                }
            }
        }
        if (q02 != null) {
            boolean z10 = true;
            if (q02.P() == -2147483648L || q02.P() == r12.j) {
                z9 = false;
            } else {
                z9 = true;
            }
            String N9 = q02.N();
            if (q02.P() != -2147483648L || N9 == null || N9.equals(r12.f8354c)) {
                z10 = false;
            }
            if (z10 || z9) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", N9);
                C0397w wVar = new C0397w("_au", new C0395v(bundle), "auto", j5);
                if (d0().w((String) null, H.f8161e1)) {
                    i(wVar, r12);
                } else {
                    j(wVar, r12);
                }
            }
        }
    }

    public final Y a() {
        C0389s0 s0Var = this.f8246l;
        D.g(s0Var);
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        return y8;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:98:0x029b, code lost:
        if (r11 != false) goto L_0x029f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01f0  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01f6  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0233  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0235  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x024a  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x028f  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x029b  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x029e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final b3.C0345d0 a0(b3.R1 r14) {
        /*
            r13 = this;
            b3.p0 r0 = r13.c()
            r0.m()
            r13.k0()
            I2.D.g(r14)
            java.lang.String r2 = r14.f8352a
            I2.D.d(r2)
            java.lang.String r0 = r14.f8370t
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0024
            java.util.HashMap r1 = r13.f8229D
            b3.I1 r3 = new b3.I1
            r3.<init>(r13, r0)
            r1.put(r2, r3)
        L_0x0024:
            b3.o r0 = r13.f8238c
            S(r0)
            b3.d0 r0 = r0.q0(r2)
            b3.E0 r1 = r13.b(r2)
            java.lang.String r3 = r14.f8369s
            r4 = 100
            b3.E0 r3 = b3.E0.c(r4, r3)
            b3.E0 r1 = r1.j(r3)
            b3.D0 r3 = b3.D0.AD_STORAGE
            boolean r4 = r1.i(r3)
            java.lang.String r5 = ""
            boolean r8 = r14.f8364n
            if (r4 == 0) goto L_0x0050
            b3.p1 r4 = r13.f8244i
            java.lang.String r4 = r4.r(r2, r8)
            goto L_0x0051
        L_0x0050:
            r4 = r5
        L_0x0051:
            b3.D0 r6 = b3.D0.ANALYTICS_STORAGE
            r9 = 0
            r10 = 1
            if (r0 != 0) goto L_0x0077
            b3.d0 r0 = new b3.d0
            b3.s0 r5 = r13.f8246l
            r0.<init>(r5, r2)
            boolean r2 = r1.i(r6)
            if (r2 == 0) goto L_0x006b
            java.lang.String r2 = r13.o(r1)
            r0.F(r2)
        L_0x006b:
            boolean r1 = r1.i(r3)
            if (r1 == 0) goto L_0x0074
            r0.I(r4)
        L_0x0074:
            r11 = 0
            goto L_0x0147
        L_0x0077:
            boolean r7 = r1.i(r3)
            if (r7 == 0) goto L_0x012e
            if (r4 == 0) goto L_0x012e
            b3.s0 r7 = r0.f8507a
            b3.p0 r11 = r7.f8738g
            b3.C0389s0.l(r11)
            r11.m()
            java.lang.String r11 = r0.f8511e
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L_0x012e
            b3.p0 r7 = r7.f8738g
            b3.C0389s0.l(r7)
            r7.m()
            java.lang.String r7 = r0.f8511e
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            r0.I(r4)
            if (r8 == 0) goto L_0x0115
            b3.p1 r4 = r13.f8244i
            r4.getClass()
            boolean r3 = r1.i(r3)
            if (r3 == 0) goto L_0x00b4
            android.util.Pair r3 = r4.q(r2)
            goto L_0x00bb
        L_0x00b4:
            android.util.Pair r3 = new android.util.Pair
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.<init>(r5, r4)
        L_0x00bb:
            java.lang.Object r3 = r3.first
            java.lang.String r4 = "00000000-0000-0000-0000-000000000000"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x0115
            if (r7 != 0) goto L_0x0115
            boolean r3 = r1.i(r6)
            if (r3 == 0) goto L_0x00d6
            java.lang.String r1 = r13.o(r1)
            r0.F(r1)
            r11 = 0
            goto L_0x00d7
        L_0x00d6:
            r11 = 1
        L_0x00d7:
            b3.o r1 = r13.f8238c
            S(r1)
            java.lang.String r3 = "_id"
            b3.N1 r1 = r1.i0(r2, r3)
            if (r1 == 0) goto L_0x0147
            b3.o r1 = r13.f8238c
            S(r1)
            java.lang.String r3 = "_lair"
            b3.N1 r1 = r1.i0(r2, r3)
            if (r1 != 0) goto L_0x0147
            M2.a r1 = r13.e()
            r1.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            b3.N1 r12 = new b3.N1
            r3 = 1
            java.lang.Long r7 = java.lang.Long.valueOf(r3)
            java.lang.String r3 = "auto"
            java.lang.String r4 = "_lair"
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r7)
            b3.o r1 = r13.f8238c
            S(r1)
            r1.h0(r12)
            goto L_0x0147
        L_0x0115:
            java.lang.String r2 = r0.E()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x0074
            boolean r2 = r1.i(r6)
            if (r2 == 0) goto L_0x0074
            java.lang.String r1 = r13.o(r1)
            r0.F(r1)
            goto L_0x0074
        L_0x012e:
            java.lang.String r2 = r0.E()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x0074
            boolean r2 = r1.i(r6)
            if (r2 == 0) goto L_0x0074
            java.lang.String r1 = r13.o(r1)
            r0.F(r1)
            goto L_0x0074
        L_0x0147:
            java.lang.String r1 = r14.f8353b
            r0.H(r1)
            java.lang.String r1 = r14.f8361k
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x0157
            r0.K(r1)
        L_0x0157:
            r1 = 0
            long r3 = r14.f8356e
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 == 0) goto L_0x0162
            r0.S(r3)
        L_0x0162:
            java.lang.String r1 = r14.f8354c
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x016d
            r0.O(r1)
        L_0x016d:
            long r1 = r14.j
            r0.Q(r1)
            java.lang.String r1 = r14.f8355d
            if (r1 == 0) goto L_0x0179
            r0.R(r1)
        L_0x0179:
            long r1 = r14.f8357f
            r0.a(r1)
            boolean r1 = r14.f8359h
            r0.d(r1)
            java.lang.String r1 = r14.f8358g
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x018e
            r0.v(r1)
        L_0x018e:
            b3.s0 r1 = r0.f8507a
            b3.p0 r2 = r1.f8738g
            b3.C0389s0.l(r2)
            r2.m()
            boolean r2 = r0.Q
            boolean r3 = r0.f8521p
            if (r3 == r8) goto L_0x01a0
            r3 = 1
            goto L_0x01a1
        L_0x01a0:
            r3 = 0
        L_0x01a1:
            r2 = r2 | r3
            r0.Q = r2
            r0.f8521p = r8
            b3.p0 r2 = r1.f8738g
            b3.C0389s0.l(r2)
            r2.m()
            boolean r2 = r0.Q
            java.lang.Boolean r3 = r0.f8522q
            java.lang.Boolean r4 = r14.f8366p
            boolean r3 = java.util.Objects.equals(r3, r4)
            r3 = r3 ^ r10
            r2 = r2 | r3
            r0.Q = r2
            r0.f8522q = r4
            long r2 = r14.f8367q
            r0.c(r2)
            b3.p0 r2 = r1.f8738g
            b3.C0389s0.l(r2)
            r2.m()
            boolean r2 = r0.Q
            java.lang.String r3 = r0.f8525t
            java.lang.String r4 = r14.f8371u
            boolean r3 = java.util.Objects.equals(r3, r4)
            r3 = r3 ^ r10
            r2 = r2 | r3
            r0.Q = r2
            r0.f8525t = r4
            com.google.android.gms.internal.measurement.o3 r2 = com.google.android.gms.internal.measurement.C0591o3.f13602b
            S3.g r3 = r2.f13603a
            java.lang.Object r3 = r3.f5284a
            com.google.android.gms.internal.measurement.p3 r3 = (com.google.android.gms.internal.measurement.C0596p3) r3
            b3.g r3 = r13.d0()
            b3.G r4 = b3.H.f8123M0
            r5 = 0
            boolean r3 = r3.w(r5, r4)
            if (r3 == 0) goto L_0x01f6
            java.util.List r2 = r14.f8368r
            r0.x(r2)
            goto L_0x020b
        L_0x01f6:
            S3.g r2 = r2.f13603a
            java.lang.Object r2 = r2.f5284a
            com.google.android.gms.internal.measurement.p3 r2 = (com.google.android.gms.internal.measurement.C0596p3) r2
            b3.g r2 = r13.d0()
            b3.G r3 = b3.H.f8121L0
            boolean r2 = r2.w(r5, r3)
            if (r2 == 0) goto L_0x020b
            r0.x(r5)
        L_0x020b:
            b3.p0 r2 = r1.f8738g
            b3.C0389s0.l(r2)
            r2.m()
            boolean r2 = r0.Q
            boolean r3 = r0.f8526u
            boolean r4 = r14.f8372v
            if (r3 == r4) goto L_0x021d
            r3 = 1
            goto L_0x021e
        L_0x021d:
            r3 = 0
        L_0x021e:
            r2 = r2 | r3
            r0.Q = r2
            r0.f8526u = r4
            b3.p0 r2 = r1.f8738g
            b3.C0389s0.l(r2)
            r2.m()
            boolean r2 = r0.Q
            java.lang.String r3 = r0.f8491C
            java.lang.String r4 = r14.f8348B
            if (r3 == r4) goto L_0x0235
            r3 = 1
            goto L_0x0236
        L_0x0235:
            r3 = 0
        L_0x0236:
            r2 = r2 | r3
            r0.Q = r2
            r0.f8491C = r4
            com.google.android.gms.internal.measurement.M3.a()
            b3.g r2 = r13.d0()
            b3.G r3 = b3.H.f8130Q0
            boolean r2 = r2.w(r5, r3)
            if (r2 == 0) goto L_0x0262
            b3.p0 r2 = r1.f8738g
            b3.C0389s0.l(r2)
            r2.m()
            boolean r2 = r0.Q
            int r3 = r0.x
            int r4 = r14.f8375z
            if (r3 == r4) goto L_0x025c
            r3 = 1
            goto L_0x025d
        L_0x025c:
            r3 = 0
        L_0x025d:
            r2 = r2 | r3
            r0.Q = r2
            r0.x = r4
        L_0x0262:
            long r2 = r14.f8373w
            r0.z(r2)
            b3.p0 r2 = r1.f8738g
            b3.C0389s0.l(r2)
            r2.m()
            boolean r2 = r0.Q
            java.lang.String r3 = r0.f8495G
            java.lang.String r4 = r14.f8349C
            if (r3 == r4) goto L_0x0279
            r3 = 1
            goto L_0x027a
        L_0x0279:
            r3 = 0
        L_0x027a:
            r2 = r2 | r3
            r0.Q = r2
            r0.f8495G = r4
            b3.p0 r1 = r1.f8738g
            b3.C0389s0.l(r1)
            r1.m()
            boolean r1 = r0.Q
            int r2 = r0.f8497I
            int r14 = r14.f8351E
            if (r2 == r14) goto L_0x0290
            r9 = 1
        L_0x0290:
            r1 = r1 | r9
            r0.Q = r1
            r0.f8497I = r14
            boolean r14 = r0.o()
            if (r14 != 0) goto L_0x029e
            if (r11 == 0) goto L_0x02a7
            goto L_0x029f
        L_0x029e:
            r10 = r11
        L_0x029f:
            b3.o r14 = r13.f8238c
            S(r14)
            r14.r0(r0, r10)
        L_0x02a7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.a0(b3.R1):b3.d0");
    }

    public final E0 b(String str) {
        E0 e0 = E0.f8071c;
        c().m();
        k0();
        HashMap hashMap = this.f8227B;
        E0 e02 = (E0) hashMap.get(str);
        if (e02 == null) {
            C0377o oVar = this.f8238c;
            S(oVar);
            e02 = oVar.H(str);
            if (e02 == null) {
                e02 = E0.f8071c;
            }
            c().m();
            k0();
            hashMap.put(str, e02);
            C0377o oVar2 = this.f8238c;
            S(oVar2);
            oVar2.T(str, e02);
        }
        return e02;
    }

    public final List b0(Bundle bundle, R1 r12) {
        List list;
        int[] iArr;
        Bundle bundle2 = bundle;
        R1 r13 = r12;
        c().m();
        M3.a();
        C0353g d02 = d0();
        String str = r13.f8352a;
        if (!d02.w(str, H.f8130Q0) || str == null) {
            return new ArrayList();
        }
        if (bundle2 != null) {
            int[] intArray = bundle2.getIntArray("uriSources");
            long[] longArray = bundle2.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    a().f8421g.a("Uri sources and timestamps do not match");
                } else {
                    int i6 = 0;
                    while (i6 < intArray.length) {
                        C0377o oVar = this.f8238c;
                        S(oVar);
                        C0389s0 s0Var = (C0389s0) oVar.f2148b;
                        int i9 = intArray[i6];
                        long j5 = longArray[i6];
                        D.d(str);
                        oVar.m();
                        oVar.n();
                        try {
                            iArr = intArray;
                            try {
                                int delete = oVar.d0().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i9), String.valueOf(j5)});
                                Y y8 = s0Var.f8737f;
                                C0389s0.l(y8);
                                W w7 = y8.f8428o;
                                StringBuilder sb = new StringBuilder(String.valueOf(delete).length() + 46);
                                sb.append("Pruned ");
                                sb.append(delete);
                                sb.append(" trigger URIs. appId, source, timestamp");
                                w7.d(sb.toString(), str, Integer.valueOf(i9), Long.valueOf(j5));
                            } catch (SQLiteException e9) {
                                e = e9;
                            }
                        } catch (SQLiteException e10) {
                            e = e10;
                            iArr = intArray;
                            Y y9 = s0Var.f8737f;
                            C0389s0.l(y9);
                            y9.f8421g.c(Y.u(str), e, "Error pruning trigger URIs. appId");
                            i6++;
                            intArray = iArr;
                        }
                        i6++;
                        intArray = iArr;
                    }
                }
            }
        }
        C0377o oVar2 = this.f8238c;
        S(oVar2);
        String str2 = r13.f8352a;
        D.d(str2);
        oVar2.m();
        oVar2.n();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = oVar2.d0().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str2}, (String) null, (String) null, "rowid", (String) null);
            list = arrayList;
            if (cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    arrayList.add(new z1(cursor.getInt(2), cursor.getLong(1), string));
                } while (cursor.moveToNext());
                list = arrayList;
            }
        } catch (SQLiteException e11) {
            Y y10 = ((C0389s0) oVar2.f2148b).f8737f;
            C0389s0.l(y10);
            y10.f8421g.c(Y.u(str2), e11, "Error querying trigger uris. appId");
            list = Collections.emptyList();
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursor != null) {
            cursor.close();
        }
        return list;
    }

    public final C0381p0 c() {
        C0389s0 s0Var = this.f8246l;
        D.g(s0Var);
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        return p0Var;
    }

    public final Context d() {
        return this.f8246l.f8732a;
    }

    public final C0353g d0() {
        C0389s0 s0Var = this.f8246l;
        D.g(s0Var);
        return s0Var.f8735d;
    }

    public final a e() {
        C0389s0 s0Var = this.f8246l;
        D.g(s0Var);
        return s0Var.f8741k;
    }

    public final C0369l0 e0() {
        C0369l0 l0Var = this.f8236a;
        S(l0Var);
        return l0Var;
    }

    public final long f() {
        e().getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C0382p1 p1Var = this.f8244i;
        p1Var.n();
        p1Var.m();
        C0354g0 g0Var = p1Var.f8704k;
        long a3 = g0Var.a();
        if (a3 == 0) {
            P1 p12 = ((C0389s0) p1Var.f2148b).f8740i;
            C0389s0.j(p12);
            a3 = ((long) p12.k0().nextInt(86400000)) + 1;
            g0Var.b(a3);
        }
        return ((((currentTimeMillis + a3) / 1000) / 60) / 60) / 24;
    }

    public final C0377o f0() {
        C0377o oVar = this.f8238c;
        S(oVar);
        return oVar;
    }

    public final F3.e g() {
        return this.f8246l.f8734c;
    }

    public final C0348e0 g0() {
        C0348e0 e0Var = this.f8239d;
        if (e0Var != null) {
            return e0Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final void h(C0397w wVar, String str) {
        R1 r12;
        C0397w wVar2 = wVar;
        String str2 = str;
        C0377o oVar = this.f8238c;
        S(oVar);
        C0345d0 q02 = oVar.q0(str2);
        if (q02 == null || TextUtils.isEmpty(q02.N())) {
            a().f8427n.b(str2, "No app data available; dropping event");
            return;
        }
        Boolean N9 = N(q02);
        if (N9 == null) {
            if (!"_ui".equals(wVar2.f8794a)) {
                Y a3 = a();
                a3.j.b(Y.u(str), "Could not find package. appId");
            }
        } else if (!N9.booleanValue()) {
            Y a7 = a();
            a7.f8421g.b(Y.u(str), "App version does not match; dropping event. appId");
            return;
        }
        String G9 = q02.G();
        String N10 = q02.N();
        long P9 = q02.P();
        C0389s0 s0Var = q02.f8507a;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        String str3 = q02.f8517l;
        C0381p0 p0Var2 = s0Var.f8738g;
        C0389s0.l(p0Var2);
        p0Var2.m();
        long j5 = q02.f8518m;
        C0381p0 p0Var3 = s0Var.f8738g;
        C0389s0.l(p0Var3);
        p0Var3.m();
        long j9 = q02.f8519n;
        C0381p0 p0Var4 = s0Var.f8738g;
        C0389s0.l(p0Var4);
        p0Var4.m();
        boolean z9 = q02.f8520o;
        String J9 = q02.J();
        long j10 = j9;
        C0381p0 p0Var5 = s0Var.f8738g;
        C0389s0.l(p0Var5);
        p0Var5.m();
        boolean z10 = q02.f8521p;
        Boolean w7 = q02.w();
        long b9 = q02.b();
        C0381p0 p0Var6 = s0Var.f8738g;
        C0389s0.l(p0Var6);
        p0Var6.m();
        ArrayList arrayList = q02.f8524s;
        String g5 = b(str2).g();
        boolean y8 = q02.y();
        boolean z11 = z10;
        C0381p0 p0Var7 = s0Var.f8738g;
        C0389s0.l(p0Var7);
        p0Var7.m();
        ArrayList arrayList2 = arrayList;
        long j11 = q02.f8527v;
        boolean z12 = z9;
        E0 b10 = b(str2);
        ArrayList arrayList3 = arrayList2;
        String str4 = n0(str2).f8707b;
        C0381p0 p0Var8 = s0Var.f8738g;
        C0389s0.l(p0Var8);
        p0Var8.m();
        int i6 = q02.x;
        C0381p0 p0Var9 = s0Var.f8738g;
        C0389s0.l(p0Var9);
        p0Var9.m();
        long j12 = j11;
        String str5 = str;
        String str6 = str3;
        long j13 = j5;
        String str7 = str4;
        long j14 = j10;
        R1 r13 = r12;
        ArrayList arrayList4 = arrayList3;
        long j15 = j12;
        new R1(str5, G9, N10, P9, str6, j13, j14, (String) null, z12, false, J9, 0, 0, z11, false, w7, b9, (List) arrayList4, g5, "", (String) null, y8, j15, b10.f8073b, str7, i6, q02.f8490B, q02.C(), q02.s(), 0, q02.t());
        i(wVar2, r13);
    }

    public final C0341c h0() {
        C0341c cVar = this.f8241f;
        S(cVar);
        return cVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x010b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(b3.C0397w r10, b3.R1 r11) {
        /*
            r9 = this;
            java.lang.String r0 = r11.f8352a
            I2.D.d(r0)
            b3.Z r10 = b3.Z.a(r10)
            b3.P1 r1 = r9.j0()
            b3.o r2 = r9.f8238c
            S(r2)
            java.lang.Object r3 = r2.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            r2.m()
            r2.n()
            r4 = 0
            android.database.sqlite.SQLiteDatabase r5 = r2.d0()     // Catch:{ SQLiteException -> 0x0080, all -> 0x007d }
            java.lang.String r6 = "select parameters from default_event_params where app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r0}     // Catch:{ SQLiteException -> 0x0080, all -> 0x007d }
            android.database.Cursor r5 = r5.rawQuery(r6, r7)     // Catch:{ SQLiteException -> 0x0080, all -> 0x007d }
            boolean r6 = r5.moveToFirst()     // Catch:{ SQLiteException -> 0x0040 }
            if (r6 != 0) goto L_0x0042
            b3.Y r2 = r3.f8737f     // Catch:{ SQLiteException -> 0x0040 }
            b3.C0389s0.l(r2)     // Catch:{ SQLiteException -> 0x0040 }
            b3.W r2 = r2.f8428o     // Catch:{ SQLiteException -> 0x0040 }
            java.lang.String r6 = "Default event parameters not found"
            r2.a(r6)     // Catch:{ SQLiteException -> 0x0040 }
            goto L_0x008e
        L_0x003e:
            r10 = move-exception
            goto L_0x007a
        L_0x0040:
            r2 = move-exception
            goto L_0x0082
        L_0x0042:
            r6 = 0
            byte[] r6 = r5.getBlob(r6)     // Catch:{ SQLiteException -> 0x0040 }
            com.google.android.gms.internal.measurement.b1 r7 = com.google.android.gms.internal.measurement.C0529c1.z()     // Catch:{ IOException -> 0x0068 }
            com.google.android.gms.internal.measurement.g2 r6 = b3.C0342c0.Z(r7, r6)     // Catch:{ IOException -> 0x0068 }
            com.google.android.gms.internal.measurement.b1 r6 = (com.google.android.gms.internal.measurement.C0524b1) r6     // Catch:{ IOException -> 0x0068 }
            com.google.android.gms.internal.measurement.h2 r6 = r6.e()     // Catch:{ IOException -> 0x0068 }
            com.google.android.gms.internal.measurement.c1 r6 = (com.google.android.gms.internal.measurement.C0529c1) r6     // Catch:{ IOException -> 0x0068 }
            b3.K1 r2 = r2.f8030c     // Catch:{ SQLiteException -> 0x0040 }
            r2.i0()     // Catch:{ SQLiteException -> 0x0040 }
            java.util.List r2 = r6.p()     // Catch:{ SQLiteException -> 0x0040 }
            android.os.Bundle r2 = b3.C0342c0.t(r2)     // Catch:{ SQLiteException -> 0x0040 }
            r5.close()
            goto L_0x0094
        L_0x0068:
            r2 = move-exception
            b3.Y r6 = r3.f8737f     // Catch:{ SQLiteException -> 0x0040 }
            b3.C0389s0.l(r6)     // Catch:{ SQLiteException -> 0x0040 }
            b3.W r6 = r6.f8421g     // Catch:{ SQLiteException -> 0x0040 }
            java.lang.String r7 = "Failed to retrieve default event parameters. appId"
            b3.X r8 = b3.Y.u(r0)     // Catch:{ SQLiteException -> 0x0040 }
            r6.c(r8, r2, r7)     // Catch:{ SQLiteException -> 0x0040 }
            goto L_0x008e
        L_0x007a:
            r4 = r5
            goto L_0x0109
        L_0x007d:
            r10 = move-exception
            goto L_0x0109
        L_0x0080:
            r2 = move-exception
            r5 = r4
        L_0x0082:
            b3.Y r3 = r3.f8737f     // Catch:{ all -> 0x003e }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x003e }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x003e }
            java.lang.String r6 = "Error selecting default event parameters"
            r3.b(r2, r6)     // Catch:{ all -> 0x003e }
        L_0x008e:
            if (r5 == 0) goto L_0x0093
            r5.close()
        L_0x0093:
            r2 = r4
        L_0x0094:
            java.lang.Object r3 = r10.f8439e
            android.os.Bundle r3 = (android.os.Bundle) r3
            r1.x(r3, r2)
            b3.P1 r1 = r9.j0()
            b3.g r2 = r9.d0()
            r2.getClass()
            b3.G r3 = b3.H.f8145Y
            int r0 = r2.u(r0, r3)
            r2 = 100
            int r0 = java.lang.Math.min(r0, r2)
            r2 = 25
            int r0 = java.lang.Math.max(r0, r2)
            r1.v(r10, r0)
            b3.w r10 = r10.c()
            b3.g r0 = r9.d0()
            b3.G r1 = b3.H.f8169h1
            boolean r0 = r0.w(r4, r1)
            if (r0 == 0) goto L_0x00cc
            goto L_0x0105
        L_0x00cc:
            java.lang.String r0 = r10.f8794a
            java.lang.String r1 = "_cmp"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0105
            b3.v r0 = r10.f8795b
            android.os.Bundle r1 = r0.f8782a
            java.lang.String r2 = "_cis"
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "referrer API v2"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x0105
            android.os.Bundle r0 = r0.f8782a
            java.lang.String r1 = "gclid"
            java.lang.String r5 = r0.getString(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L_0x0105
            b3.M1 r0 = new b3.M1
            java.lang.String r6 = "_lgclid"
            long r3 = r10.f8797d
            java.lang.String r7 = "auto"
            r2 = r0
            r2.<init>(r3, r5, r6, r7)
            r9.U(r0, r11)
        L_0x0105:
            r9.j(r10, r11)
            return
        L_0x0109:
            if (r4 == 0) goto L_0x010e
            r4.close()
        L_0x010e:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.i(b3.w, b3.R1):void");
    }

    public final C0342c0 i0() {
        C0342c0 c0Var = this.f8242g;
        S(c0Var);
        return c0Var;
    }

    public final void j(C0397w wVar, R1 r12) {
        Y0 y02;
        List list;
        C0389s0 s0Var;
        List list2;
        List<C0347e> list3;
        String str;
        R1 r13 = r12;
        D.g(r12);
        String str2 = r13.f8352a;
        D.d(str2);
        c().m();
        k0();
        Z a3 = Z.a(wVar);
        c().m();
        if (this.f8231F == null || (str = this.f8232G) == null || !str.equals(str2)) {
            y02 = null;
        } else {
            y02 = this.f8231F;
        }
        P1.e0(y02, (Bundle) a3.f8439e, false);
        C0397w c9 = a3.c();
        i0();
        if (!TextUtils.isEmpty(r13.f8353b)) {
            if (!r13.f8359h) {
                a0(r13);
                return;
            }
            List list4 = r13.f8368r;
            if (list4 != null) {
                String str3 = c9.f8794a;
                if (list4.contains(str3)) {
                    Bundle f9 = c9.f8795b.f();
                    f9.putLong("ga_safelisted", 1);
                    c9 = new C0397w(str3, new C0395v(f9), c9.f8796c, c9.f8797d);
                } else {
                    a().f8427n.d("Dropping non-safelisted event. appId, event name, origin", str2, c9.f8794a, c9.f8796c);
                    return;
                }
            }
            C0377o oVar = this.f8238c;
            S(oVar);
            oVar.a0();
            try {
                String str4 = c9.f8794a;
                if ("_s".equals(str4)) {
                    C0377o oVar2 = this.f8238c;
                    S(oVar2);
                    if (!oVar2.B(str2, "_s") && c9.f8795b.f8782a.getLong("_sid") != 0) {
                        C0377o oVar3 = this.f8238c;
                        S(oVar3);
                        if (!oVar3.B(str2, "_f")) {
                            C0377o oVar4 = this.f8238c;
                            S(oVar4);
                            if (!oVar4.B(str2, "_v")) {
                                C0377o oVar5 = this.f8238c;
                                S(oVar5);
                                e().getClass();
                                oVar5.G(str2, Long.valueOf(System.currentTimeMillis() - 15000), "_sid", k(c9, str2));
                            }
                        }
                        C0377o oVar6 = this.f8238c;
                        S(oVar6);
                        oVar6.G(str2, (Long) null, "_sid", k(c9, str2));
                    }
                }
                C0377o oVar7 = this.f8238c;
                S(oVar7);
                D.d(str2);
                oVar7.m();
                oVar7.n();
                long j5 = wVar.f8797d;
                int i6 = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
                if (i6 < 0) {
                    Y y8 = ((C0389s0) oVar7.f2148b).f8737f;
                    C0389s0.l(y8);
                    y8.j.c(Y.u(str2), Long.valueOf(j5), "Invalid time querying timed out conditional properties");
                    list = Collections.emptyList();
                } else {
                    list = oVar7.p0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j5)});
                }
                Iterator it = list.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    s0Var = this.f8246l;
                    if (!hasNext) {
                        break;
                    }
                    C0347e eVar = (C0347e) it.next();
                    if (eVar != null) {
                        a().f8428o.d("User property timed out", eVar.f8538a, s0Var.j.c(eVar.f8540c.f8281b), eVar.f8540c.a());
                        C0397w wVar2 = eVar.f8544g;
                        if (wVar2 != null) {
                            l(new C0397w(wVar2, j5), r13);
                        }
                        C0377o oVar8 = this.f8238c;
                        S(oVar8);
                        oVar8.n0(str2, eVar.f8540c.f8281b);
                    }
                }
                C0377o oVar9 = this.f8238c;
                S(oVar9);
                D.d(str2);
                oVar9.m();
                oVar9.n();
                if (i6 < 0) {
                    Y y9 = ((C0389s0) oVar9.f2148b).f8737f;
                    C0389s0.l(y9);
                    y9.j.c(Y.u(str2), Long.valueOf(j5), "Invalid time querying expired conditional properties");
                    list2 = Collections.emptyList();
                } else {
                    list2 = oVar9.p0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j5)});
                }
                ArrayList arrayList = new ArrayList(list2.size());
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    C0347e eVar2 = (C0347e) it2.next();
                    if (eVar2 != null) {
                        Iterator it3 = it2;
                        a().f8428o.d("User property expired", eVar2.f8538a, s0Var.j.c(eVar2.f8540c.f8281b), eVar2.f8540c.a());
                        C0377o oVar10 = this.f8238c;
                        S(oVar10);
                        oVar10.g0(str2, eVar2.f8540c.f8281b);
                        C0397w wVar3 = eVar2.f8547k;
                        if (wVar3 != null) {
                            arrayList.add(wVar3);
                        }
                        C0377o oVar11 = this.f8238c;
                        S(oVar11);
                        oVar11.n0(str2, eVar2.f8540c.f8281b);
                        it2 = it3;
                    }
                }
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    l(new C0397w((C0397w) it4.next(), j5), r13);
                }
                C0377o oVar12 = this.f8238c;
                S(oVar12);
                D.d(str2);
                D.d(str4);
                oVar12.m();
                oVar12.n();
                if (i6 < 0) {
                    C0389s0 s0Var2 = (C0389s0) oVar12.f2148b;
                    Y y10 = s0Var2.f8737f;
                    C0389s0.l(y10);
                    y10.j.d("Invalid time querying triggered conditional properties", Y.u(str2), s0Var2.j.a(str4), Long.valueOf(j5));
                    list3 = Collections.emptyList();
                } else {
                    list3 = oVar12.p0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j5)});
                }
                ArrayList arrayList2 = new ArrayList(list3.size());
                for (C0347e eVar3 : list3) {
                    if (eVar3 != null) {
                        M1 m12 = eVar3.f8540c;
                        String str5 = eVar3.f8538a;
                        D.g(str5);
                        String str6 = eVar3.f8539b;
                        String str7 = m12.f8281b;
                        Object a7 = m12.a();
                        D.g(a7);
                        N1 n1 = new N1(str5, str6, str7, j5, a7);
                        Object obj = n1.f8294e;
                        String str8 = n1.f8292c;
                        C0377o oVar13 = this.f8238c;
                        S(oVar13);
                        if (oVar13.h0(n1)) {
                            a().f8428o.d("User property triggered", eVar3.f8538a, s0Var.j.c(str8), obj);
                        } else {
                            a().f8421g.d("Too many active user properties, ignoring", Y.u(eVar3.f8538a), s0Var.j.c(str8), obj);
                        }
                        C0397w wVar4 = eVar3.f8546i;
                        if (wVar4 != null) {
                            arrayList2.add(wVar4);
                        }
                        eVar3.f8540c = new M1(n1);
                        eVar3.f8542e = true;
                        C0377o oVar14 = this.f8238c;
                        S(oVar14);
                        oVar14.l0(eVar3);
                    }
                }
                l(c9, r13);
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    l(new C0397w((C0397w) it5.next(), j5), r13);
                }
                C0377o oVar15 = this.f8238c;
                S(oVar15);
                oVar15.b0();
                C0377o oVar16 = this.f8238c;
                S(oVar16);
                oVar16.c0();
            } catch (Throwable th) {
                C0377o oVar17 = this.f8238c;
                S(oVar17);
                oVar17.c0();
                throw th;
            }
        }
    }

    public final P1 j0() {
        C0389s0 s0Var = this.f8246l;
        D.g(s0Var);
        P1 p12 = s0Var.f8740i;
        C0389s0.j(p12);
        return p12;
    }

    public final Bundle k(C0397w wVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", wVar.f8795b.f8782a.getLong("_sid"));
        C0377o oVar = this.f8238c;
        S(oVar);
        N1 i02 = oVar.i0(str, "_sno");
        if (i02 != null) {
            Object obj = i02.f8294e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    public final void k0() {
        if (!this.f8247m.get()) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x04f8: MOVE  (r9v54 java.lang.String) = (r28v0 java.lang.String)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:192:0x0540 */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x033d A[Catch:{ all -> 0x02c2, all -> 0x0237 }] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0382 A[Catch:{ all -> 0x02c2, all -> 0x0237 }] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0385 A[Catch:{ all -> 0x02c2, all -> 0x0237 }] */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x03ea A[SYNTHETIC, Splitter:B:147:0x03ea] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0411 A[Catch:{ all -> 0x02c2, all -> 0x0237 }] */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x059c A[Catch:{ all -> 0x02c2, all -> 0x0237 }] */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x05e0 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x067d A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x06ba A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x06c3 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x06c9 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x06d1 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x06d7 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x06df A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x06e5  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x06f0  */
    /* JADX WARNING: Removed duplicated region for block: B:251:0x06ff A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x0705 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x0736 A[SYNTHETIC, Splitter:B:256:0x0736] */
    /* JADX WARNING: Removed duplicated region for block: B:303:0x07e9 A[SYNTHETIC, Splitter:B:303:0x07e9] */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x0815 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:311:0x081a A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:315:0x0826 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x082d A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:338:0x08ba A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:341:0x08ca A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:348:0x08f0 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:349:0x08f5 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:352:0x0908 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:376:0x09e6 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:383:0x0a06 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:387:0x0a68 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:395:0x0a91 A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:399:0x0aaa A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:420:0x0baf A[Catch:{ NumberFormatException -> 0x0898, all -> 0x065a }] */
    /* JADX WARNING: Removed duplicated region for block: B:432:0x0c58 A[Catch:{ SQLiteException -> 0x0c6e }] */
    /* JADX WARNING: Removed duplicated region for block: B:435:0x0c71  */
    /* JADX WARNING: Removed duplicated region for block: B:471:0x0bbd A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01fd A[SYNTHETIC, Splitter:B:59:0x01fd] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0264 A[Catch:{ all -> 0x02c2, all -> 0x0237 }] */
    public final void l(b3.C0397w r47, b3.R1 r48) {
        /*
            r46 = this;
            r1 = r46
            r2 = r48
            java.lang.String r3 = "events"
            java.lang.String r4 = "raw_events"
            java.lang.String r5 = "_sno"
            I2.D.g(r48)
            long r6 = r2.f8367q
            java.lang.String r8 = r2.f8369s
            long r9 = r2.f8356e
            java.lang.String r11 = r2.f8371u
            java.lang.String r12 = r2.f8354c
            java.lang.String r13 = r2.f8355d
            java.lang.String r15 = r2.f8352a
            I2.D.d(r15)
            long r31 = java.lang.System.nanoTime()
            b3.p0 r14 = r46.c()
            r14.m()
            r46.k0()
            r46.i0()
            java.lang.String r14 = r2.f8353b
            boolean r16 = android.text.TextUtils.isEmpty(r14)
            if (r16 == 0) goto L_0x0039
            goto L_0x0109
        L_0x0039:
            r33 = r6
            boolean r6 = r2.f8359h
            if (r6 != 0) goto L_0x0043
            r1.a0(r2)
            return
        L_0x0043:
            b3.l0 r7 = r46.e0()
            r35 = r6
            r16 = r14
            r14 = r47
            java.lang.String r6 = r14.f8794a
            boolean r7 = r7.B(r15, r6)
            r36 = r8
            java.lang.String r8 = "_err"
            r37 = r9
            b3.s0 r9 = r1.f8246l
            y1.e r10 = r1.f8235J
            if (r7 == 0) goto L_0x010a
            b3.Y r2 = r46.a()
            b3.W r2 = r2.r()
            b3.X r3 = b3.Y.u(r15)
            b3.T r4 = r9.m()
            java.lang.String r4 = r4.a(r6)
            java.lang.String r5 = "Dropping blocked event. appId"
            r2.c(r3, r4, r5)
            b3.l0 r2 = r46.e0()
            java.lang.String r3 = "measurement.upload.blacklist_internal"
            java.lang.String r2 = r2.b(r15, r3)
            java.lang.String r3 = "1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x00b1
            b3.l0 r2 = r46.e0()
            java.lang.String r4 = "measurement.upload.blacklist_public"
            java.lang.String r2 = r2.b(r15, r4)
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x009b
            goto L_0x00b1
        L_0x009b:
            boolean r2 = r8.equals(r6)
            if (r2 != 0) goto L_0x0109
            r46.j0()
            r19 = 0
            r16 = 11
            java.lang.String r17 = "_ev"
            r14 = r10
            r18 = r6
            b3.P1.C(r14, r15, r16, r17, r18, r19)
            return
        L_0x00b1:
            b3.o r2 = r46.f0()
            b3.d0 r2 = r2.q0(r15)
            if (r2 == 0) goto L_0x0109
            b3.s0 r3 = r2.f8507a
            b3.p0 r4 = r3.f8738g
            b3.C0389s0.l(r4)
            r4.m()
            long r4 = r2.f8506S
            b3.p0 r3 = r3.f8738g
            b3.C0389s0.l(r3)
            r3.m()
            long r6 = r2.f8505R
            long r3 = java.lang.Math.max(r4, r6)
            M2.a r5 = r46.e()
            r5.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            long r3 = java.lang.Math.abs(r5)
            r46.d0()
            b3.G r5 = b3.H.f8126O
            r6 = 0
            java.lang.Object r5 = r5.a(r6)
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L_0x0109
            b3.Y r3 = r46.a()
            b3.W r3 = r3.s()
            java.lang.String r4 = "Fetching config for blocked app"
            r3.a(r4)
            r1.y(r2)
        L_0x0109:
            return
        L_0x010a:
            b3.Z r6 = b3.Z.a(r47)
            b3.P1 r7 = r46.j0()
            b3.g r14 = r46.d0()
            r14.getClass()
            r39 = r11
            b3.G r11 = b3.H.f8145Y
            int r11 = r14.u(r15, r11)
            r14 = 100
            int r11 = java.lang.Math.min(r11, r14)
            r14 = 25
            int r11 = java.lang.Math.max(r11, r14)
            r7.v(r6, r11)
            b3.g r7 = r46.d0()
            b3.G r11 = b3.H.f8168h0
            int r7 = r7.u(r15, r11)
            r11 = 35
            int r7 = java.lang.Math.min(r7, r11)
            r11 = 10
            int r7 = java.lang.Math.max(r7, r11)
            java.util.TreeSet r11 = new java.util.TreeSet
            java.lang.Object r14 = r6.f8439e
            android.os.Bundle r14 = (android.os.Bundle) r14
            r40 = r12
            java.util.Set r12 = r14.keySet()
            r11.<init>(r12)
            java.util.Iterator r11 = r11.iterator()
        L_0x0159:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x017d
            java.lang.Object r12 = r11.next()
            java.lang.String r12 = (java.lang.String) r12
            r17 = r11
            java.lang.String r11 = "items"
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L_0x017a
            b3.P1 r11 = r46.j0()
            android.os.Parcelable[] r12 = r14.getParcelableArray(r12)
            r11.w(r12, r7)
        L_0x017a:
            r11 = r17
            goto L_0x0159
        L_0x017d:
            b3.w r6 = r6.c()
            java.lang.String r7 = r6.f8794a
            b3.Y r11 = r46.a()
            java.lang.String r11 = r11.w()
            r12 = 2
            boolean r11 = android.util.Log.isLoggable(r11, r12)
            if (r11 == 0) goto L_0x01a7
            b3.Y r11 = r46.a()
            b3.W r11 = r11.t()
            b3.T r12 = r9.m()
            java.lang.String r12 = r12.d(r6)
            java.lang.String r14 = "Logging event"
            r11.b(r12, r14)
        L_0x01a7:
            b3.o r11 = r46.f0()
            r11.a0()
            r1.a0(r2)     // Catch:{ all -> 0x01cd }
            java.lang.String r11 = "ecommerce_purchase"
            boolean r11 = r11.equals(r7)     // Catch:{ all -> 0x01cd }
            java.lang.String r14 = "refund"
            if (r11 != 0) goto L_0x01c9
            java.lang.String r11 = "purchase"
            boolean r11 = r11.equals(r7)     // Catch:{ all -> 0x01cd }
            if (r11 != 0) goto L_0x01c9
            boolean r11 = r14.equals(r7)     // Catch:{ all -> 0x01cd }
            if (r11 == 0) goto L_0x01cb
        L_0x01c9:
            r11 = 1
            goto L_0x01d2
        L_0x01cb:
            r11 = 0
            goto L_0x01d2
        L_0x01cd:
            r0 = move-exception
            r7 = r1
        L_0x01cf:
            r1 = r0
            goto L_0x0cf8
        L_0x01d2:
            java.lang.String r12 = "_iap"
            boolean r12 = r12.equals(r7)     // Catch:{ all -> 0x01cd }
            r41 = r13
            java.lang.String r13 = "value"
            r42 = r3
            b3.v r3 = r6.f8795b
            if (r12 != 0) goto L_0x01f1
            if (r11 == 0) goto L_0x01e6
            r11 = 1
            goto L_0x01f1
        L_0x01e6:
            r43 = r4
            r28 = r5
        L_0x01ea:
            r27 = r13
            r13 = r15
            r44 = r16
            goto L_0x0375
        L_0x01f1:
            java.lang.String r12 = "_ltv_"
            java.lang.String r1 = r3.c()     // Catch:{ all -> 0x0237 }
            r43 = r4
            android.os.Bundle r4 = r3.f8782a
            if (r11 == 0) goto L_0x0259
            java.lang.Double r11 = r3.b()     // Catch:{ all -> 0x0237 }
            double r17 = r11.doubleValue()     // Catch:{ all -> 0x0237 }
            r19 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r17 = r17 * r19
            r21 = 0
            int r11 = (r17 > r21 ? 1 : (r17 == r21 ? 0 : -1))
            if (r11 != 0) goto L_0x021e
            r11 = r5
            long r4 = r4.getLong(r13)     // Catch:{ all -> 0x0237 }
            double r4 = (double) r4     // Catch:{ all -> 0x0237 }
            double r17 = r4 * r19
            goto L_0x021f
        L_0x021b:
            r7 = r46
            goto L_0x01cf
        L_0x021e:
            r11 = r5
        L_0x021f:
            r4 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r19 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r19 > 0) goto L_0x0239
            r4 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            int r19 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r19 < 0) goto L_0x0239
            long r4 = java.lang.Math.round(r17)     // Catch:{ all -> 0x0237 }
            boolean r14 = r14.equals(r7)     // Catch:{ all -> 0x0237 }
            if (r14 == 0) goto L_0x025e
            long r4 = -r4
            goto L_0x025e
        L_0x0237:
            r0 = move-exception
            goto L_0x021b
        L_0x0239:
            b3.Y r1 = r46.a()     // Catch:{ all -> 0x0237 }
            b3.W r1 = r1.r()     // Catch:{ all -> 0x0237 }
            java.lang.String r2 = "Data lost. Currency value is too big. appId"
            b3.X r3 = b3.Y.u(r15)     // Catch:{ all -> 0x0237 }
            java.lang.Double r4 = java.lang.Double.valueOf(r17)     // Catch:{ all -> 0x0237 }
            r1.c(r3, r4, r2)     // Catch:{ all -> 0x0237 }
            b3.o r1 = r46.f0()     // Catch:{ all -> 0x0237 }
            r1.b0()     // Catch:{ all -> 0x0237 }
        L_0x0255:
            r7 = r46
            goto L_0x0652
        L_0x0259:
            r11 = r5
            long r4 = r4.getLong(r13)     // Catch:{ all -> 0x0cf5 }
        L_0x025e:
            boolean r14 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0237 }
            if (r14 != 0) goto L_0x0371
            java.util.Locale r14 = java.util.Locale.US     // Catch:{ all -> 0x0237 }
            java.lang.String r1 = r1.toUpperCase(r14)     // Catch:{ all -> 0x0237 }
            java.lang.String r14 = "[A-Z]{3}"
            boolean r14 = r1.matches(r14)     // Catch:{ all -> 0x0237 }
            if (r14 == 0) goto L_0x0371
            java.lang.String r1 = r12.concat(r1)     // Catch:{ all -> 0x0237 }
            b3.o r12 = r46.f0()     // Catch:{ all -> 0x0237 }
            b3.N1 r12 = r12.i0(r15, r1)     // Catch:{ all -> 0x0237 }
            if (r12 == 0) goto L_0x0286
            java.lang.Object r12 = r12.f8294e     // Catch:{ all -> 0x0237 }
            boolean r14 = r12 instanceof java.lang.Long     // Catch:{ all -> 0x0237 }
            if (r14 != 0) goto L_0x028b
        L_0x0286:
            r47 = r15
            r12 = r16
            goto L_0x02c8
        L_0x028b:
            java.lang.Long r12 = (java.lang.Long) r12     // Catch:{ all -> 0x0237 }
            long r17 = r12.longValue()     // Catch:{ all -> 0x0237 }
            b3.N1 r12 = new b3.N1     // Catch:{ all -> 0x0237 }
            java.lang.String r14 = r6.f8796c     // Catch:{ all -> 0x0237 }
            M2.a r19 = r46.e()     // Catch:{ all -> 0x0237 }
            r19.getClass()     // Catch:{ all -> 0x02c2 }
            long r19 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x02c2 }
            long r17 = r17 + r4
            java.lang.Long r4 = java.lang.Long.valueOf(r17)     // Catch:{ all -> 0x0237 }
            r5 = r16
            r16 = r14
            r14 = r12
            r47 = r15
            r17 = r1
            r18 = r19
            r20 = r4
            r14.<init>(r15, r16, r17, r18, r20)     // Catch:{ all -> 0x0237 }
            r44 = r5
            r28 = r11
            r27 = r13
            r13 = r47
            goto L_0x0333
        L_0x02c0:
            r1 = r0
            goto L_0x02c4
        L_0x02c2:
            r0 = move-exception
            goto L_0x02c0
        L_0x02c4:
            r7 = r46
            goto L_0x0cf8
        L_0x02c8:
            b3.o r14 = r46.f0()     // Catch:{ all -> 0x0237 }
            b3.g r15 = r46.d0()     // Catch:{ all -> 0x0237 }
            r44 = r12
            b3.G r12 = b3.H.f8137U     // Catch:{ all -> 0x0237 }
            r27 = r13
            r13 = r47
            int r12 = r15.u(r13, r12)     // Catch:{ all -> 0x0237 }
            int r12 = r12 + -1
            I2.D.d(r13)     // Catch:{ all -> 0x0237 }
            r14.m()     // Catch:{ all -> 0x0237 }
            r14.n()     // Catch:{ all -> 0x0237 }
            android.database.sqlite.SQLiteDatabase r15 = r14.d0()     // Catch:{ SQLiteException -> 0x02fe }
            r28 = r11
            java.lang.String r11 = "delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);"
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch:{ SQLiteException -> 0x02fb }
            java.lang.String[] r12 = new java.lang.String[]{r13, r13, r12}     // Catch:{ SQLiteException -> 0x02fb }
            r15.execSQL(r11, r12)     // Catch:{ SQLiteException -> 0x02fb }
            goto L_0x0317
        L_0x02fb:
            r0 = move-exception
        L_0x02fc:
            r11 = r0
            goto L_0x0302
        L_0x02fe:
            r0 = move-exception
            r28 = r11
            goto L_0x02fc
        L_0x0302:
            java.lang.Object r12 = r14.f2148b     // Catch:{ all -> 0x036e }
            b3.s0 r12 = (b3.C0389s0) r12     // Catch:{ all -> 0x036e }
            b3.Y r12 = r12.a()     // Catch:{ all -> 0x0237 }
            b3.W r12 = r12.q()     // Catch:{ all -> 0x0237 }
            java.lang.String r14 = "Error pruning currencies. appId"
            b3.X r15 = b3.Y.u(r13)     // Catch:{ all -> 0x0237 }
            r12.c(r15, r11, r14)     // Catch:{ all -> 0x0237 }
        L_0x0317:
            b3.N1 r12 = new b3.N1     // Catch:{ all -> 0x0237 }
            java.lang.String r11 = r6.f8796c     // Catch:{ all -> 0x0237 }
            M2.a r14 = r46.e()     // Catch:{ all -> 0x0237 }
            r14.getClass()     // Catch:{ all -> 0x036b }
            long r18 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x036b }
            java.lang.Long r20 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0237 }
            r14 = r12
            r15 = r13
            r16 = r11
            r17 = r1
            r14.<init>(r15, r16, r17, r18, r20)     // Catch:{ all -> 0x0237 }
        L_0x0333:
            b3.o r1 = r46.f0()     // Catch:{ all -> 0x0237 }
            boolean r1 = r1.h0(r12)     // Catch:{ all -> 0x0237 }
            if (r1 != 0) goto L_0x0375
            b3.Y r1 = r46.a()     // Catch:{ all -> 0x0237 }
            b3.W r1 = r1.q()     // Catch:{ all -> 0x0237 }
            java.lang.String r4 = "Too many unique user properties are set. Ignoring user property. appId"
            b3.X r5 = b3.Y.u(r13)     // Catch:{ all -> 0x0237 }
            b3.T r11 = r9.m()     // Catch:{ all -> 0x0237 }
            java.lang.String r14 = r12.f8292c     // Catch:{ all -> 0x0237 }
            java.lang.String r11 = r11.c(r14)     // Catch:{ all -> 0x0237 }
            java.lang.Object r12 = r12.f8294e     // Catch:{ all -> 0x0237 }
            r1.d(r4, r5, r11, r12)     // Catch:{ all -> 0x0237 }
            r46.j0()     // Catch:{ all -> 0x0237 }
            r18 = 0
            r19 = 0
            r16 = 9
            r17 = 0
            r14 = r10
            r15 = r13
            b3.P1.C(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0237 }
            goto L_0x0375
        L_0x036b:
            r0 = move-exception
            goto L_0x02c0
        L_0x036e:
            r0 = move-exception
            goto L_0x02c0
        L_0x0371:
            r28 = r11
            goto L_0x01ea
        L_0x0375:
            boolean r1 = b3.P1.l0(r7)     // Catch:{ all -> 0x0237 }
            boolean r4 = r8.equals(r7)     // Catch:{ all -> 0x0237 }
            r46.j0()     // Catch:{ all -> 0x0237 }
            if (r3 != 0) goto L_0x0385
            r14 = 0
            goto L_0x03ae
        L_0x0385:
            android.os.Bundle r5 = r3.f8782a     // Catch:{ all -> 0x0237 }
            java.util.Set r5 = r5.keySet()     // Catch:{ all -> 0x0237 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x0cf5 }
            r14 = 0
        L_0x0391:
            boolean r8 = r5.hasNext()     // Catch:{ all -> 0x0cf5 }
            if (r8 == 0) goto L_0x03ae
            java.lang.Object r8 = r5.next()     // Catch:{ all -> 0x03ab }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x03ab }
            java.lang.Object r8 = r3.a(r8)     // Catch:{ all -> 0x0237 }
            boolean r11 = r8 instanceof android.os.Parcelable[]     // Catch:{ all -> 0x0237 }
            if (r11 == 0) goto L_0x0391
            android.os.Parcelable[] r8 = (android.os.Parcelable[]) r8     // Catch:{ all -> 0x0237 }
            int r8 = r8.length     // Catch:{ all -> 0x0237 }
            long r11 = (long) r8     // Catch:{ all -> 0x0237 }
            long r14 = r14 + r11
            goto L_0x0391
        L_0x03ab:
            r0 = move-exception
            goto L_0x02c0
        L_0x03ae:
            r11 = 1
            long r18 = r14 + r11
            b3.o r14 = r46.f0()     // Catch:{ all -> 0x0237 }
            long r15 = r46.f()     // Catch:{ all -> 0x0237 }
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r20 = 1
            r17 = r13
            r21 = r1
            r23 = r4
            b3.k r5 = r14.t0(r15, r17, r18, r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0237 }
            long r14 = r5.f8619b     // Catch:{ all -> 0x0237 }
            r46.d0()     // Catch:{ all -> 0x0237 }
            b3.G r8 = b3.H.f8178l     // Catch:{ all -> 0x0237 }
            r11 = 0
            java.lang.Object r8 = r8.a(r11)     // Catch:{ all -> 0x0237 }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x0237 }
            int r8 = r8.intValue()     // Catch:{ all -> 0x0cf5 }
            long r11 = (long) r8
            long r14 = r14 - r11
            r11 = 1000(0x3e8, double:4.94E-321)
            r16 = 0
            int r8 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r8 <= 0) goto L_0x0411
            long r14 = r14 % r11
            r1 = 1
            int r3 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x0408
            b3.Y r1 = r46.a()     // Catch:{ all -> 0x0237 }
            b3.W r1 = r1.q()     // Catch:{ all -> 0x0237 }
            java.lang.String r2 = "Data loss. Too many events logged. appId, count"
            b3.X r3 = b3.Y.u(r13)     // Catch:{ all -> 0x0237 }
            long r4 = r5.f8619b     // Catch:{ all -> 0x0237 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0237 }
            r1.c(r3, r4, r2)     // Catch:{ all -> 0x0237 }
        L_0x0408:
            b3.o r1 = r46.f0()     // Catch:{ all -> 0x0237 }
            r1.b0()     // Catch:{ all -> 0x0237 }
            goto L_0x0255
        L_0x0411:
            if (r1 == 0) goto L_0x0468
            long r14 = r5.f8618a     // Catch:{ all -> 0x0237 }
            r46.d0()     // Catch:{ all -> 0x0237 }
            b3.G r8 = b3.H.f8182n     // Catch:{ all -> 0x0237 }
            r11 = 0
            java.lang.Object r8 = r8.a(r11)     // Catch:{ all -> 0x0237 }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x0237 }
            int r8 = r8.intValue()     // Catch:{ all -> 0x0237 }
            long r11 = (long) r8     // Catch:{ all -> 0x0237 }
            long r14 = r14 - r11
            r11 = 0
            int r8 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r8 <= 0) goto L_0x0468
            r11 = 1000(0x3e8, double:4.94E-321)
            long r14 = r14 % r11
            r1 = 1
            int r3 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x044d
            b3.Y r1 = r46.a()     // Catch:{ all -> 0x0237 }
            b3.W r1 = r1.q()     // Catch:{ all -> 0x0237 }
            java.lang.String r2 = "Data loss. Too many public events logged. appId, count"
            b3.X r3 = b3.Y.u(r13)     // Catch:{ all -> 0x0237 }
            long r4 = r5.f8618a     // Catch:{ all -> 0x0237 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0237 }
            r1.c(r3, r4, r2)     // Catch:{ all -> 0x0237 }
        L_0x044d:
            r46.j0()     // Catch:{ all -> 0x0237 }
            java.lang.String r17 = "_ev"
            java.lang.String r1 = r6.f8794a     // Catch:{ all -> 0x0237 }
            r19 = 0
            r16 = 16
            r14 = r10
            r15 = r13
            r18 = r1
            b3.P1.C(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0237 }
            b3.o r1 = r46.f0()     // Catch:{ all -> 0x0237 }
            r1.b0()     // Catch:{ all -> 0x0237 }
            goto L_0x0255
        L_0x0468:
            r8 = 1000000(0xf4240, float:1.401298E-39)
            java.lang.String r11 = r2.f8352a
            if (r4 == 0) goto L_0x04b3
            long r14 = r5.f8621d     // Catch:{ all -> 0x0237 }
            b3.g r4 = r46.d0()     // Catch:{ all -> 0x0237 }
            b3.G r12 = b3.H.f8180m     // Catch:{ all -> 0x0237 }
            int r4 = r4.u(r11, r12)     // Catch:{ all -> 0x0237 }
            int r4 = java.lang.Math.min(r8, r4)     // Catch:{ all -> 0x0237 }
            r12 = 0
            int r4 = java.lang.Math.max(r12, r4)     // Catch:{ all -> 0x0237 }
            r12 = r9
            long r8 = (long) r4     // Catch:{ all -> 0x0237 }
            long r14 = r14 - r8
            r8 = 0
            int r4 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r4 <= 0) goto L_0x04b4
            r8 = 1
            int r1 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r1 != 0) goto L_0x04aa
            b3.Y r1 = r46.a()     // Catch:{ all -> 0x0237 }
            b3.W r1 = r1.q()     // Catch:{ all -> 0x0237 }
            java.lang.String r2 = "Too many error events logged. appId, count"
            b3.X r3 = b3.Y.u(r13)     // Catch:{ all -> 0x0237 }
            long r4 = r5.f8621d     // Catch:{ all -> 0x0237 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0237 }
            r1.c(r3, r4, r2)     // Catch:{ all -> 0x0237 }
        L_0x04aa:
            b3.o r1 = r46.f0()     // Catch:{ all -> 0x0237 }
            r1.b0()     // Catch:{ all -> 0x0237 }
            goto L_0x0255
        L_0x04b3:
            r12 = r9
        L_0x04b4:
            android.os.Bundle r3 = r3.f()     // Catch:{ all -> 0x0237 }
            b3.P1 r4 = r46.j0()     // Catch:{ all -> 0x0237 }
            java.lang.String r5 = "_o"
            java.lang.String r8 = r6.f8796c     // Catch:{ all -> 0x0237 }
            r4.B(r3, r5, r8)     // Catch:{ all -> 0x0237 }
            b3.P1 r4 = r46.j0()     // Catch:{ all -> 0x0237 }
            java.lang.String r5 = r2.f8348B     // Catch:{ all -> 0x0237 }
            boolean r4 = r4.N(r13, r5)     // Catch:{ all -> 0x0237 }
            java.lang.String r5 = "_r"
            if (r4 == 0) goto L_0x04ea
            b3.P1 r4 = r46.j0()     // Catch:{ all -> 0x0237 }
            java.lang.String r9 = "_dbg"
            r45 = r12
            r14 = 1
            java.lang.Long r12 = java.lang.Long.valueOf(r14)     // Catch:{ all -> 0x0237 }
            r4.B(r3, r9, r12)     // Catch:{ all -> 0x0237 }
            b3.P1 r4 = r46.j0()     // Catch:{ all -> 0x0237 }
            r4.B(r3, r5, r12)     // Catch:{ all -> 0x0237 }
            goto L_0x04ec
        L_0x04ea:
            r45 = r12
        L_0x04ec:
            java.lang.String r4 = "_s"
            boolean r4 = r4.equals(r7)     // Catch:{ all -> 0x0237 }
            if (r4 == 0) goto L_0x050d
            b3.o r4 = r46.f0()     // Catch:{ all -> 0x0237 }
            r9 = r28
            b3.N1 r4 = r4.i0(r11, r9)     // Catch:{ all -> 0x0237 }
            if (r4 == 0) goto L_0x050d
            java.lang.Object r4 = r4.f8294e     // Catch:{ all -> 0x0237 }
            boolean r12 = r4 instanceof java.lang.Long     // Catch:{ all -> 0x0237 }
            if (r12 == 0) goto L_0x050d
            b3.P1 r12 = r46.j0()     // Catch:{ all -> 0x0237 }
            r12.B(r3, r9, r4)     // Catch:{ all -> 0x0237 }
        L_0x050d:
            b3.g r4 = r46.d0()     // Catch:{ all -> 0x0237 }
            b3.G r9 = b3.H.f8146Y0     // Catch:{ all -> 0x0237 }
            r12 = 0
            boolean r4 = r4.w(r12, r9)     // Catch:{ all -> 0x0237 }
            if (r4 == 0) goto L_0x0540
            java.lang.String r4 = "am"
            boolean r4 = java.util.Objects.equals(r8, r4)     // Catch:{ all -> 0x0237 }
            if (r4 == 0) goto L_0x0540
            java.lang.String r4 = "_ai"
            boolean r4 = r7.equals(r4)     // Catch:{ all -> 0x0237 }
            if (r4 == 0) goto L_0x0540
            r4 = r27
            java.lang.Object r7 = r3.get(r4)     // Catch:{ all -> 0x0237 }
            boolean r8 = r7 instanceof java.lang.String     // Catch:{ all -> 0x0237 }
            if (r8 == 0) goto L_0x0540
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ NumberFormatException -> 0x0540 }
            double r7 = java.lang.Double.parseDouble(r7)     // Catch:{ NumberFormatException -> 0x0540 }
            r3.remove(r4)     // Catch:{ NumberFormatException -> 0x0540 }
            r3.putDouble(r4, r7)     // Catch:{ NumberFormatException -> 0x0540 }
        L_0x0540:
            b3.o r4 = r46.f0()     // Catch:{ all -> 0x0237 }
            java.lang.Object r7 = r4.f2148b
            b3.s0 r7 = (b3.C0389s0) r7
            I2.D.d(r13)     // Catch:{ all -> 0x0237 }
            r4.m()     // Catch:{ all -> 0x0237 }
            r4.n()     // Catch:{ all -> 0x0237 }
            android.database.sqlite.SQLiteDatabase r4 = r4.d0()     // Catch:{ SQLiteException -> 0x0580 }
            b3.g r8 = r7.f8735d     // Catch:{ SQLiteException -> 0x0580 }
            b3.G r9 = b3.H.f8188q     // Catch:{ SQLiteException -> 0x0580 }
            int r8 = r8.u(r13, r9)     // Catch:{ SQLiteException -> 0x0580 }
            r9 = 1000000(0xf4240, float:1.401298E-39)
            int r8 = java.lang.Math.min(r9, r8)     // Catch:{ SQLiteException -> 0x0580 }
            r9 = 0
            int r8 = java.lang.Math.max(r9, r8)     // Catch:{ SQLiteException -> 0x0580 }
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ SQLiteException -> 0x0580 }
            java.lang.String r9 = "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)"
            java.lang.String[] r8 = new java.lang.String[]{r13, r8}     // Catch:{ SQLiteException -> 0x0580 }
            r12 = r43
            int r4 = r4.delete(r12, r9, r8)     // Catch:{ SQLiteException -> 0x057d }
            long r7 = (long) r4
        L_0x057a:
            r14 = 0
            goto L_0x0598
        L_0x057d:
            r0 = move-exception
        L_0x057e:
            r4 = r0
            goto L_0x0584
        L_0x0580:
            r0 = move-exception
            r12 = r43
            goto L_0x057e
        L_0x0584:
            b3.Y r7 = r7.a()     // Catch:{ all -> 0x0237 }
            b3.W r7 = r7.q()     // Catch:{ all -> 0x0237 }
            java.lang.String r8 = "Error deleting over the limit events. appId"
            b3.X r9 = b3.Y.u(r13)     // Catch:{ all -> 0x0237 }
            r7.c(r9, r4, r8)     // Catch:{ all -> 0x0237 }
            r7 = 0
            goto L_0x057a
        L_0x0598:
            int r4 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r4 <= 0) goto L_0x05b1
            b3.Y r4 = r46.a()     // Catch:{ all -> 0x0237 }
            b3.W r4 = r4.r()     // Catch:{ all -> 0x0237 }
            java.lang.String r9 = "Data lost. Too many events stored on disk, deleted. appId"
            b3.X r14 = b3.Y.u(r13)     // Catch:{ all -> 0x0237 }
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0237 }
            r4.c(r14, r7, r9)     // Catch:{ all -> 0x0237 }
        L_0x05b1:
            b3.s r4 = new b3.s     // Catch:{ all -> 0x0237 }
            r7 = r46
            b3.s0 r8 = r7.f8246l     // Catch:{ all -> 0x065a }
            java.lang.String r9 = r6.f8796c     // Catch:{ all -> 0x065a }
            java.lang.String r15 = r6.f8794a     // Catch:{ all -> 0x065a }
            r47 = r5
            long r5 = r6.f8797d     // Catch:{ all -> 0x065a }
            r21 = 0
            r14 = r4
            r18 = r15
            r15 = r8
            r16 = r9
            r17 = r13
            r19 = r5
            r23 = r3
            r14.<init>((b3.C0389s0) r15, (java.lang.String) r16, (java.lang.String) r17, (java.lang.String) r18, (long) r19, (long) r21, (android.os.Bundle) r23)     // Catch:{ all -> 0x065a }
            b3.o r3 = r46.f0()     // Catch:{ all -> 0x065a }
            java.lang.Object r5 = r4.f8724e     // Catch:{ all -> 0x065a }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x065a }
            r6 = r42
            b3.t r3 = r3.M(r6, r13, r5)     // Catch:{ all -> 0x065a }
            if (r3 != 0) goto L_0x067d
            b3.o r3 = r46.f0()     // Catch:{ all -> 0x065a }
            long r14 = r3.E(r13)     // Catch:{ all -> 0x065a }
            b3.g r3 = r46.d0()     // Catch:{ all -> 0x065a }
            r3.getClass()     // Catch:{ all -> 0x065a }
            b3.G r9 = b3.H.f8143X     // Catch:{ all -> 0x065a }
            int r3 = r3.u(r13, r9)     // Catch:{ all -> 0x065a }
            r43 = r12
            r12 = 2000(0x7d0, float:2.803E-42)
            int r3 = java.lang.Math.min(r3, r12)     // Catch:{ all -> 0x065a }
            r12 = 500(0x1f4, float:7.0E-43)
            int r3 = java.lang.Math.max(r3, r12)     // Catch:{ all -> 0x065a }
            r23 = r13
            long r12 = (long) r3     // Catch:{ all -> 0x065a }
            int r3 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r3 < 0) goto L_0x065d
            if (r1 == 0) goto L_0x065d
            b3.Y r1 = r46.a()     // Catch:{ all -> 0x065a }
            b3.W r1 = r1.q()     // Catch:{ all -> 0x065a }
            java.lang.String r2 = "Too many event names used, ignoring event. appId, name, supported count"
            b3.X r3 = b3.Y.u(r23)     // Catch:{ all -> 0x065a }
            b3.T r4 = r8.m()     // Catch:{ all -> 0x065a }
            java.lang.String r4 = r4.a(r5)     // Catch:{ all -> 0x065a }
            b3.g r5 = r46.d0()     // Catch:{ all -> 0x065a }
            r5.getClass()     // Catch:{ all -> 0x065a }
            r8 = r23
            int r5 = r5.u(r8, r9)     // Catch:{ all -> 0x065a }
            r6 = 2000(0x7d0, float:2.803E-42)
            int r5 = java.lang.Math.min(r5, r6)     // Catch:{ all -> 0x065a }
            r6 = 500(0x1f4, float:7.0E-43)
            int r5 = java.lang.Math.max(r5, r6)     // Catch:{ all -> 0x065a }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x065a }
            r1.d(r2, r3, r4, r5)     // Catch:{ all -> 0x065a }
            r46.j0()     // Catch:{ all -> 0x065a }
            r18 = 0
            r19 = 0
            r16 = 8
            r17 = 0
            r14 = r10
            r15 = r8
            b3.P1.C(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x065a }
        L_0x0652:
            b3.o r1 = r46.f0()
            r1.c0()
            return
        L_0x065a:
            r0 = move-exception
            goto L_0x01cf
        L_0x065d:
            r8 = r23
            b3.t r1 = new b3.t     // Catch:{ all -> 0x065a }
            long r12 = r4.f8721b     // Catch:{ all -> 0x065a }
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r17 = 0
            r19 = 0
            r21 = 0
            r25 = 0
            r14 = r1
            r15 = r8
            r16 = r5
            r23 = r12
            r14.<init>(r15, r16, r17, r19, r21, r23, r25, r27, r28, r29, r30)     // Catch:{ all -> 0x065a }
            goto L_0x068b
        L_0x067d:
            r43 = r12
            long r12 = r3.f8764f     // Catch:{ all -> 0x065a }
            b3.s r4 = r4.e(r8, r12)     // Catch:{ all -> 0x065a }
            long r8 = r4.f8721b     // Catch:{ all -> 0x065a }
            b3.t r1 = r3.a(r8)     // Catch:{ all -> 0x065a }
        L_0x068b:
            b3.o r3 = r46.f0()     // Catch:{ all -> 0x065a }
            r3.N(r6, r1)     // Catch:{ all -> 0x065a }
            b3.p0 r1 = r46.c()     // Catch:{ all -> 0x065a }
            r1.m()     // Catch:{ all -> 0x065a }
            r46.k0()     // Catch:{ all -> 0x065a }
            java.lang.Object r1 = r4.f8723d     // Catch:{ all -> 0x065a }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x065a }
            I2.D.d(r1)     // Catch:{ all -> 0x065a }
            boolean r1 = r1.equals(r11)     // Catch:{ all -> 0x065a }
            I2.D.b(r1)     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.j1 r1 = com.google.android.gms.internal.measurement.C0569k1.U()     // Catch:{ all -> 0x065a }
            r1.B()     // Catch:{ all -> 0x065a }
            r1.j()     // Catch:{ all -> 0x065a }
            boolean r3 = android.text.TextUtils.isEmpty(r11)     // Catch:{ all -> 0x065a }
            if (r3 != 0) goto L_0x06bd
            r1.p(r11)     // Catch:{ all -> 0x065a }
        L_0x06bd:
            boolean r3 = android.text.TextUtils.isEmpty(r41)     // Catch:{ all -> 0x065a }
            if (r3 != 0) goto L_0x06c9
            r3 = r41
            r1.n(r3)     // Catch:{ all -> 0x065a }
            goto L_0x06cb
        L_0x06c9:
            r3 = r41
        L_0x06cb:
            boolean r5 = android.text.TextUtils.isEmpty(r40)     // Catch:{ all -> 0x065a }
            if (r5 != 0) goto L_0x06d7
            r5 = r40
            r1.q(r5)     // Catch:{ all -> 0x065a }
            goto L_0x06d9
        L_0x06d7:
            r5 = r40
        L_0x06d9:
            boolean r6 = android.text.TextUtils.isEmpty(r39)     // Catch:{ all -> 0x065a }
            if (r6 != 0) goto L_0x06e5
            r6 = r39
            r1.U(r6)     // Catch:{ all -> 0x065a }
            goto L_0x06e7
        L_0x06e5:
            r6 = r39
        L_0x06e7:
            r8 = -2147483648(0xffffffff80000000, double:NaN)
            long r12 = r2.j
            int r14 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r14 == 0) goto L_0x06f4
            int r8 = (int) r12
            r1.O(r8)     // Catch:{ all -> 0x065a }
        L_0x06f4:
            r8 = r37
            r1.s(r8)     // Catch:{ all -> 0x065a }
            boolean r14 = android.text.TextUtils.isEmpty(r44)     // Catch:{ all -> 0x065a }
            if (r14 != 0) goto L_0x0705
            r14 = r44
            r1.K(r14)     // Catch:{ all -> 0x065a }
            goto L_0x0707
        L_0x0705:
            r14 = r44
        L_0x0707:
            I2.D.g(r11)     // Catch:{ all -> 0x065a }
            b3.E0 r15 = r7.b(r11)     // Catch:{ all -> 0x065a }
            r39 = r6
            r37 = r8
            r6 = r36
            r8 = 100
            b3.E0 r9 = b3.E0.c(r8, r6)     // Catch:{ all -> 0x065a }
            b3.E0 r9 = r15.j(r9)     // Catch:{ all -> 0x065a }
            java.lang.String r15 = r9.f()     // Catch:{ all -> 0x065a }
            r1.T(r15)     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.M3.a()     // Catch:{ all -> 0x065a }
            b3.g r15 = r46.d0()     // Catch:{ all -> 0x065a }
            b3.G r8 = b3.H.f8130Q0     // Catch:{ all -> 0x065a }
            boolean r8 = r15.w(r11, r8)     // Catch:{ all -> 0x065a }
            b3.D0 r15 = b3.D0.AD_STORAGE
            if (r8 == 0) goto L_0x07df
            r46.j0()     // Catch:{ all -> 0x065a }
            boolean r8 = b3.P1.J(r11)     // Catch:{ all -> 0x065a }
            if (r8 == 0) goto L_0x07df
            int r8 = r2.f8375z     // Catch:{ all -> 0x065a }
            r1.C(r8)     // Catch:{ all -> 0x065a }
            r16 = r12
            long r12 = r2.f8347A     // Catch:{ all -> 0x065a }
            boolean r8 = r9.i(r15)     // Catch:{ all -> 0x065a }
            r18 = 32
            if (r8 != 0) goto L_0x075b
            r8 = 0
            int r20 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r20 == 0) goto L_0x075b
            r8 = -2
            long r8 = r8 & r12
            long r12 = r8 | r18
        L_0x075b:
            r8 = 1
            int r20 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r20 != 0) goto L_0x0763
            r8 = 1
            goto L_0x0764
        L_0x0763:
            r8 = 0
        L_0x0764:
            r1.W(r8)     // Catch:{ all -> 0x065a }
            r8 = 0
            int r20 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r20 != 0) goto L_0x076f
            goto L_0x07e1
        L_0x076f:
            com.google.android.gms.internal.measurement.R0 r8 = com.google.android.gms.internal.measurement.S0.w()     // Catch:{ all -> 0x065a }
            r20 = 1
            long r22 = r12 & r20
            r20 = 0
            int r9 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            if (r9 == 0) goto L_0x077f
            r9 = 1
            goto L_0x0780
        L_0x077f:
            r9 = 0
        L_0x0780:
            r8.h(r9)     // Catch:{ all -> 0x065a }
            r22 = 2
            long r22 = r12 & r22
            int r9 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            if (r9 == 0) goto L_0x078d
            r9 = 1
            goto L_0x078e
        L_0x078d:
            r9 = 0
        L_0x078e:
            r8.i(r9)     // Catch:{ all -> 0x065a }
            r22 = 4
            long r22 = r12 & r22
            int r9 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            if (r9 == 0) goto L_0x079b
            r9 = 1
            goto L_0x079c
        L_0x079b:
            r9 = 0
        L_0x079c:
            r8.j(r9)     // Catch:{ all -> 0x065a }
            r22 = 8
            long r22 = r12 & r22
            int r9 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            if (r9 == 0) goto L_0x07a9
            r9 = 1
            goto L_0x07aa
        L_0x07a9:
            r9 = 0
        L_0x07aa:
            r8.k(r9)     // Catch:{ all -> 0x065a }
            r22 = 16
            long r22 = r12 & r22
            int r9 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            if (r9 == 0) goto L_0x07b7
            r9 = 1
            goto L_0x07b8
        L_0x07b7:
            r9 = 0
        L_0x07b8:
            r8.l(r9)     // Catch:{ all -> 0x065a }
            long r18 = r12 & r18
            int r9 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r9 == 0) goto L_0x07c3
            r9 = 1
            goto L_0x07c4
        L_0x07c3:
            r9 = 0
        L_0x07c4:
            r8.m(r9)     // Catch:{ all -> 0x065a }
            r18 = 64
            long r12 = r12 & r18
            int r9 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r9 == 0) goto L_0x07d1
            r9 = 1
            goto L_0x07d2
        L_0x07d1:
            r9 = 0
        L_0x07d2:
            r8.n(r9)     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.h2 r8 = r8.e()     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.S0 r8 = (com.google.android.gms.internal.measurement.S0) r8     // Catch:{ all -> 0x065a }
            r1.D(r8)     // Catch:{ all -> 0x065a }
            goto L_0x07e1
        L_0x07df:
            r16 = r12
        L_0x07e1:
            long r8 = r2.f8357f
            r12 = 0
            int r18 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r18 == 0) goto L_0x07ec
            r1.z(r8)     // Catch:{ all -> 0x065a }
        L_0x07ec:
            r12 = r33
            r1.R(r12)     // Catch:{ all -> 0x065a }
            r33 = r12
            b3.c0 r12 = r46.i0()     // Catch:{ all -> 0x065a }
            java.lang.Object r13 = r12.f2148b
            b3.s0 r13 = (b3.C0389s0) r13
            b3.K1 r12 = r12.f8030c     // Catch:{ all -> 0x065a }
            b3.s0 r12 = r12.f8246l     // Catch:{ all -> 0x065a }
            android.content.Context r12 = r12.d()     // Catch:{ all -> 0x065a }
            android.content.ContentResolver r12 = r12.getContentResolver()     // Catch:{ all -> 0x065a }
            r18 = r8
            android.net.Uri r8 = com.google.android.gms.internal.measurement.M1.a()     // Catch:{ all -> 0x065a }
            b3.F r9 = b3.F.f8075b     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.F1 r8 = com.google.android.gms.internal.measurement.F1.a(r12, r8, r9)     // Catch:{ all -> 0x065a }
            if (r8 != 0) goto L_0x081a
            java.util.Map r8 = java.util.Collections.emptyMap()     // Catch:{ all -> 0x065a }
            goto L_0x081e
        L_0x081a:
            java.util.Map r8 = r8.b()     // Catch:{ all -> 0x065a }
        L_0x081e:
            if (r8 == 0) goto L_0x0826
            boolean r9 = r8.isEmpty()     // Catch:{ all -> 0x065a }
            if (r9 == 0) goto L_0x082d
        L_0x0826:
            r41 = r3
            r40 = r5
        L_0x082a:
            r9 = 0
            goto L_0x08b8
        L_0x082d:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ all -> 0x065a }
            r9.<init>()     // Catch:{ all -> 0x065a }
            b3.G r12 = b3.H.g0     // Catch:{ all -> 0x065a }
            r41 = r3
            r3 = 0
            java.lang.Object r12 = r12.a(r3)     // Catch:{ all -> 0x065a }
            java.lang.Integer r12 = (java.lang.Integer) r12     // Catch:{ all -> 0x065a }
            int r3 = r12.intValue()     // Catch:{ all -> 0x065a }
            java.util.Set r8 = r8.entrySet()     // Catch:{ all -> 0x065a }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x065a }
        L_0x0849:
            boolean r12 = r8.hasNext()     // Catch:{ all -> 0x065a }
            if (r12 == 0) goto L_0x08ae
            java.lang.Object r12 = r8.next()     // Catch:{ all -> 0x065a }
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12     // Catch:{ all -> 0x065a }
            java.lang.Object r20 = r12.getKey()     // Catch:{ all -> 0x065a }
            r21 = r8
            r8 = r20
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x065a }
            r40 = r5
            java.lang.String r5 = "measurement.id."
            boolean r5 = r8.startsWith(r5)     // Catch:{ all -> 0x065a }
            if (r5 == 0) goto L_0x089b
            java.lang.Object r5 = r12.getValue()     // Catch:{ NumberFormatException -> 0x0898 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ NumberFormatException -> 0x0898 }
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ NumberFormatException -> 0x0898 }
            if (r5 == 0) goto L_0x089b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ NumberFormatException -> 0x0898 }
            r9.add(r5)     // Catch:{ NumberFormatException -> 0x0898 }
            int r5 = r9.size()     // Catch:{ NumberFormatException -> 0x0898 }
            if (r5 < r3) goto L_0x089b
            b3.Y r5 = r13.a()     // Catch:{ NumberFormatException -> 0x0898 }
            b3.W r5 = r5.r()     // Catch:{ NumberFormatException -> 0x0898 }
            java.lang.String r8 = "Too many experiment IDs. Number of IDs"
            int r12 = r9.size()     // Catch:{ NumberFormatException -> 0x0898 }
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ NumberFormatException -> 0x0898 }
            r5.b(r12, r8)     // Catch:{ NumberFormatException -> 0x0898 }
            goto L_0x08b0
        L_0x0898:
            r0 = move-exception
            r5 = r0
            goto L_0x08a0
        L_0x089b:
            r8 = r21
            r5 = r40
            goto L_0x0849
        L_0x08a0:
            b3.Y r8 = r13.a()     // Catch:{ all -> 0x065a }
            b3.W r8 = r8.r()     // Catch:{ all -> 0x065a }
            java.lang.String r12 = "Experiment ID NumberFormatException"
            r8.b(r5, r12)     // Catch:{ all -> 0x065a }
            goto L_0x089b
        L_0x08ae:
            r40 = r5
        L_0x08b0:
            boolean r3 = r9.isEmpty()     // Catch:{ all -> 0x065a }
            if (r3 == 0) goto L_0x08b8
            goto L_0x082a
        L_0x08b8:
            if (r9 == 0) goto L_0x08bd
            r1.Q(r9)     // Catch:{ all -> 0x065a }
        L_0x08bd:
            b3.g r3 = r46.d0()     // Catch:{ all -> 0x065a }
            b3.G r5 = b3.H.f8156c1     // Catch:{ all -> 0x065a }
            r8 = 0
            boolean r3 = r3.w(r8, r5)     // Catch:{ all -> 0x065a }
            if (r3 == 0) goto L_0x08cd
            r1.G()     // Catch:{ all -> 0x065a }
        L_0x08cd:
            b3.E0 r3 = r7.b(r11)     // Catch:{ all -> 0x065a }
            r5 = 100
            b3.E0 r5 = b3.E0.c(r5, r6)     // Catch:{ all -> 0x065a }
            b3.E0 r3 = r3.j(r5)     // Catch:{ all -> 0x065a }
            boolean r5 = r3.i(r15)     // Catch:{ all -> 0x065a }
            if (r5 == 0) goto L_0x099e
            boolean r5 = r2.f8364n     // Catch:{ all -> 0x065a }
            if (r5 == 0) goto L_0x099e
            b3.p1 r5 = r7.f8244i     // Catch:{ all -> 0x065a }
            r5.getClass()     // Catch:{ all -> 0x065a }
            boolean r6 = r3.i(r15)     // Catch:{ all -> 0x065a }
            if (r6 == 0) goto L_0x08f5
            android.util.Pair r5 = r5.q(r11)     // Catch:{ all -> 0x065a }
            goto L_0x08fe
        L_0x08f5:
            android.util.Pair r5 = new android.util.Pair     // Catch:{ all -> 0x065a }
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x065a }
            java.lang.String r8 = ""
            r5.<init>(r8, r6)     // Catch:{ all -> 0x065a }
        L_0x08fe:
            java.lang.Object r6 = r5.first     // Catch:{ all -> 0x065a }
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch:{ all -> 0x065a }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x065a }
            if (r6 != 0) goto L_0x099e
            java.lang.Object r6 = r5.first     // Catch:{ all -> 0x065a }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x065a }
            r1.v(r6)     // Catch:{ all -> 0x065a }
            java.lang.Object r6 = r5.second     // Catch:{ all -> 0x065a }
            if (r6 == 0) goto L_0x091c
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x065a }
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x065a }
            r1.w(r6)     // Catch:{ all -> 0x065a }
        L_0x091c:
            java.lang.Object r6 = r4.f8724e     // Catch:{ all -> 0x065a }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x065a }
            java.lang.String r8 = "_fx"
            boolean r6 = r6.equals(r8)     // Catch:{ all -> 0x065a }
            if (r6 != 0) goto L_0x099e
            java.lang.Object r5 = r5.first     // Catch:{ all -> 0x065a }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x065a }
            java.lang.String r6 = "00000000-0000-0000-0000-000000000000"
            boolean r5 = r5.equals(r6)     // Catch:{ all -> 0x065a }
            if (r5 != 0) goto L_0x099e
            b3.o r5 = r46.f0()     // Catch:{ all -> 0x065a }
            b3.d0 r5 = r5.q0(r11)     // Catch:{ all -> 0x065a }
            if (r5 == 0) goto L_0x099e
            b3.s0 r6 = r5.f8507a
            b3.p0 r8 = r6.f8738g     // Catch:{ all -> 0x065a }
            b3.C0389s0.l(r8)     // Catch:{ all -> 0x065a }
            r8.m()     // Catch:{ all -> 0x065a }
            boolean r8 = r5.f8529y     // Catch:{ all -> 0x065a }
            if (r8 == 0) goto L_0x099e
            r8 = 0
            r9 = 0
            r7.u(r11, r9, r8, r8)     // Catch:{ all -> 0x065a }
            android.os.Bundle r8 = new android.os.Bundle     // Catch:{ all -> 0x065a }
            r8.<init>()     // Catch:{ all -> 0x065a }
            b3.p0 r9 = r6.f8738g     // Catch:{ all -> 0x065a }
            b3.C0389s0.l(r9)     // Catch:{ all -> 0x065a }
            r9.m()     // Catch:{ all -> 0x065a }
            java.lang.Long r9 = r5.f8530z     // Catch:{ all -> 0x065a }
            if (r9 == 0) goto L_0x0977
            java.lang.String r12 = "_pfo"
            r44 = r14
            long r13 = r9.longValue()     // Catch:{ all -> 0x065a }
            r20 = r3
            r9 = r4
            r3 = 0
            long r13 = java.lang.Math.max(r3, r13)     // Catch:{ all -> 0x065a }
            r8.putLong(r12, r13)     // Catch:{ all -> 0x065a }
            goto L_0x097c
        L_0x0977:
            r20 = r3
            r9 = r4
            r44 = r14
        L_0x097c:
            b3.p0 r3 = r6.f8738g     // Catch:{ all -> 0x065a }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x065a }
            r3.m()     // Catch:{ all -> 0x065a }
            java.lang.Long r3 = r5.f8489A     // Catch:{ all -> 0x065a }
            if (r3 == 0) goto L_0x0991
            java.lang.String r4 = "_uwa"
            long r5 = r3.longValue()     // Catch:{ all -> 0x065a }
            r8.putLong(r4, r5)     // Catch:{ all -> 0x065a }
        L_0x0991:
            r5 = r47
            r3 = 1
            r8.putLong(r5, r3)     // Catch:{ all -> 0x065a }
            java.lang.String r3 = "_fx"
            r10.b(r11, r3, r8)     // Catch:{ all -> 0x065a }
            goto L_0x09a5
        L_0x099e:
            r5 = r47
            r20 = r3
            r9 = r4
            r44 = r14
        L_0x09a5:
            b3.r r3 = r45.p()     // Catch:{ all -> 0x065a }
            r3.o()     // Catch:{ all -> 0x065a }
            java.lang.String r3 = android.os.Build.MODEL     // Catch:{ all -> 0x065a }
            r1.k(r3)     // Catch:{ all -> 0x065a }
            b3.r r3 = r45.p()     // Catch:{ all -> 0x065a }
            r3.o()     // Catch:{ all -> 0x065a }
            java.lang.String r3 = android.os.Build.VERSION.RELEASE     // Catch:{ all -> 0x065a }
            r1.b()     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.h2 r4 = r1.f13543b     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.k1 r4 = (com.google.android.gms.internal.measurement.C0569k1) r4     // Catch:{ all -> 0x065a }
            r4.o0(r3)     // Catch:{ all -> 0x065a }
            b3.r r3 = r45.p()     // Catch:{ all -> 0x065a }
            long r3 = r3.q()     // Catch:{ all -> 0x065a }
            int r4 = (int) r3     // Catch:{ all -> 0x065a }
            r1.m(r4)     // Catch:{ all -> 0x065a }
            b3.r r3 = r45.p()     // Catch:{ all -> 0x065a }
            java.lang.String r3 = r3.r()     // Catch:{ all -> 0x065a }
            r1.l(r3)     // Catch:{ all -> 0x065a }
            long r3 = r2.f8373w     // Catch:{ all -> 0x065a }
            r1.V(r3)     // Catch:{ all -> 0x065a }
            boolean r3 = r45.b()     // Catch:{ all -> 0x065a }
            if (r3 == 0) goto L_0x09fc
            r1.o()     // Catch:{ all -> 0x065a }
            r3 = 0
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x065a }
            if (r4 == 0) goto L_0x09f1
            goto L_0x09fc
        L_0x09f1:
            r1.b()     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.h2 r1 = r1.f13543b     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1     // Catch:{ all -> 0x065a }
            r1.R0(r3)     // Catch:{ all -> 0x065a }
            throw r3     // Catch:{ all -> 0x065a }
        L_0x09fc:
            b3.o r3 = r46.f0()     // Catch:{ all -> 0x065a }
            b3.d0 r3 = r3.q0(r11)     // Catch:{ all -> 0x065a }
            if (r3 != 0) goto L_0x0a68
            b3.d0 r3 = new b3.d0     // Catch:{ all -> 0x065a }
            r4 = r45
            r3.<init>(r4, r11)     // Catch:{ all -> 0x065a }
            r4 = r20
            java.lang.String r6 = r7.o(r4)     // Catch:{ all -> 0x065a }
            r3.F(r6)     // Catch:{ all -> 0x065a }
            java.lang.String r6 = r2.f8361k     // Catch:{ all -> 0x065a }
            r3.K(r6)     // Catch:{ all -> 0x065a }
            r6 = r44
            r3.H(r6)     // Catch:{ all -> 0x065a }
            boolean r6 = r4.i(r15)     // Catch:{ all -> 0x065a }
            if (r6 == 0) goto L_0x0a31
            b3.p1 r6 = r7.f8244i     // Catch:{ all -> 0x065a }
            boolean r2 = r2.f8364n     // Catch:{ all -> 0x065a }
            java.lang.String r2 = r6.r(r11, r2)     // Catch:{ all -> 0x065a }
            r3.I(r2)     // Catch:{ all -> 0x065a }
        L_0x0a31:
            r12 = 0
            r3.e(r12)     // Catch:{ all -> 0x065a }
            r3.L(r12)     // Catch:{ all -> 0x065a }
            r3.M(r12)     // Catch:{ all -> 0x065a }
            r2 = r40
            r3.O(r2)     // Catch:{ all -> 0x065a }
            r12 = r16
            r3.Q(r12)     // Catch:{ all -> 0x065a }
            r2 = r41
            r3.R(r2)     // Catch:{ all -> 0x065a }
            r12 = r37
            r3.S(r12)     // Catch:{ all -> 0x065a }
            r12 = r18
            r3.a(r12)     // Catch:{ all -> 0x065a }
            r2 = r35
            r3.d(r2)     // Catch:{ all -> 0x065a }
            r12 = r33
            r3.c(r12)     // Catch:{ all -> 0x065a }
            b3.o r2 = r46.f0()     // Catch:{ all -> 0x065a }
            r12 = 0
            r2.r0(r3, r12)     // Catch:{ all -> 0x065a }
            goto L_0x0a6b
        L_0x0a68:
            r4 = r20
            r12 = 0
        L_0x0a6b:
            b3.D0 r2 = b3.D0.ANALYTICS_STORAGE     // Catch:{ all -> 0x065a }
            boolean r2 = r4.i(r2)     // Catch:{ all -> 0x065a }
            if (r2 == 0) goto L_0x0a87
            java.lang.String r2 = r3.E()     // Catch:{ all -> 0x065a }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x065a }
            if (r2 != 0) goto L_0x0a87
            java.lang.String r2 = r3.E()     // Catch:{ all -> 0x065a }
            I2.D.g(r2)     // Catch:{ all -> 0x065a }
            r1.y(r2)     // Catch:{ all -> 0x065a }
        L_0x0a87:
            java.lang.String r2 = r3.J()     // Catch:{ all -> 0x065a }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x065a }
            if (r2 != 0) goto L_0x0a9b
            java.lang.String r2 = r3.J()     // Catch:{ all -> 0x065a }
            I2.D.g(r2)     // Catch:{ all -> 0x065a }
            r1.N(r2)     // Catch:{ all -> 0x065a }
        L_0x0a9b:
            b3.o r2 = r46.f0()     // Catch:{ all -> 0x065a }
            java.util.List r2 = r2.j0(r11)     // Catch:{ all -> 0x065a }
            r4 = 0
        L_0x0aa4:
            int r6 = r2.size()     // Catch:{ all -> 0x065a }
            if (r4 >= r6) goto L_0x0b48
            com.google.android.gms.internal.measurement.s1 r6 = com.google.android.gms.internal.measurement.C0613t1.A()     // Catch:{ all -> 0x065a }
            java.lang.Object r8 = r2.get(r4)     // Catch:{ all -> 0x065a }
            b3.N1 r8 = (b3.N1) r8     // Catch:{ all -> 0x065a }
            java.lang.String r8 = r8.f8292c     // Catch:{ all -> 0x065a }
            r6.b()     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.h2 r10 = r6.f13543b     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.t1 r10 = (com.google.android.gms.internal.measurement.C0613t1) r10     // Catch:{ all -> 0x065a }
            r10.C(r8)     // Catch:{ all -> 0x065a }
            java.lang.Object r8 = r2.get(r4)     // Catch:{ all -> 0x065a }
            b3.N1 r8 = (b3.N1) r8     // Catch:{ all -> 0x065a }
            long r10 = r8.f8293d     // Catch:{ all -> 0x065a }
            r6.b()     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.h2 r8 = r6.f13543b     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.t1 r8 = (com.google.android.gms.internal.measurement.C0613t1) r8     // Catch:{ all -> 0x065a }
            r8.B(r10)     // Catch:{ all -> 0x065a }
            b3.c0 r8 = r46.i0()     // Catch:{ all -> 0x065a }
            java.lang.Object r10 = r2.get(r4)     // Catch:{ all -> 0x065a }
            b3.N1 r10 = (b3.N1) r10     // Catch:{ all -> 0x065a }
            java.lang.Object r10 = r10.f8294e     // Catch:{ all -> 0x065a }
            r8.K(r6, r10)     // Catch:{ all -> 0x065a }
            r1.d0(r6)     // Catch:{ all -> 0x065a }
            java.lang.String r6 = "_sid"
            java.lang.Object r8 = r2.get(r4)     // Catch:{ all -> 0x065a }
            b3.N1 r8 = (b3.N1) r8     // Catch:{ all -> 0x065a }
            java.lang.String r8 = r8.f8292c     // Catch:{ all -> 0x065a }
            boolean r6 = r6.equals(r8)     // Catch:{ all -> 0x065a }
            if (r6 == 0) goto L_0x0b40
            b3.s0 r6 = r3.f8507a     // Catch:{ all -> 0x065a }
            b3.p0 r6 = r6.f8738g     // Catch:{ all -> 0x065a }
            b3.C0389s0.l(r6)     // Catch:{ all -> 0x065a }
            r6.m()     // Catch:{ all -> 0x065a }
            long r10 = r3.f8528w     // Catch:{ all -> 0x065a }
            r13 = 0
            int r6 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r6 == 0) goto L_0x0b40
            b3.c0 r6 = r46.i0()     // Catch:{ all -> 0x065a }
            boolean r8 = android.text.TextUtils.isEmpty(r39)     // Catch:{ all -> 0x065a }
            if (r8 == 0) goto L_0x0b15
            r10 = r39
            r16 = 0
            goto L_0x0b25
        L_0x0b15:
            java.lang.String r8 = "UTF-8"
            java.nio.charset.Charset r8 = java.nio.charset.Charset.forName(r8)     // Catch:{ all -> 0x065a }
            r10 = r39
            byte[] r8 = r10.getBytes(r8)     // Catch:{ all -> 0x065a }
            long r16 = r6.X(r8)     // Catch:{ all -> 0x065a }
        L_0x0b25:
            b3.s0 r6 = r3.f8507a     // Catch:{ all -> 0x065a }
            b3.p0 r6 = r6.f8738g     // Catch:{ all -> 0x065a }
            b3.C0389s0.l(r6)     // Catch:{ all -> 0x065a }
            r6.m()     // Catch:{ all -> 0x065a }
            long r13 = r3.f8528w     // Catch:{ all -> 0x065a }
            int r6 = (r16 > r13 ? 1 : (r16 == r13 ? 0 : -1))
            if (r6 == 0) goto L_0x0b42
            r1.b()     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.h2 r6 = r1.f13543b     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ all -> 0x065a }
            r6.Z0()     // Catch:{ all -> 0x065a }
            goto L_0x0b42
        L_0x0b40:
            r10 = r39
        L_0x0b42:
            int r4 = r4 + 1
            r39 = r10
            goto L_0x0aa4
        L_0x0b48:
            b3.o r2 = r46.f0()     // Catch:{ IOException -> 0x0c90 }
            com.google.android.gms.internal.measurement.h2 r3 = r1.e()     // Catch:{ IOException -> 0x0c90 }
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3     // Catch:{ IOException -> 0x0c90 }
            r2.m()     // Catch:{ IOException -> 0x0c90 }
            r2.n()     // Catch:{ IOException -> 0x0c90 }
            java.lang.String r4 = r3.p()     // Catch:{ IOException -> 0x0c90 }
            I2.D.d(r4)     // Catch:{ IOException -> 0x0c90 }
            byte[] r4 = r3.a()     // Catch:{ IOException -> 0x0c90 }
            b3.K1 r6 = r2.f8030c     // Catch:{ IOException -> 0x0c90 }
            b3.c0 r6 = r6.i0()     // Catch:{ IOException -> 0x0c90 }
            long r10 = r6.X(r4)     // Catch:{ IOException -> 0x0c90 }
            android.content.ContentValues r6 = new android.content.ContentValues     // Catch:{ IOException -> 0x0c90 }
            r6.<init>()     // Catch:{ IOException -> 0x0c90 }
            java.lang.String r8 = "app_id"
            java.lang.String r13 = r3.p()     // Catch:{ IOException -> 0x0c90 }
            r6.put(r8, r13)     // Catch:{ IOException -> 0x0c90 }
            java.lang.String r8 = "metadata_fingerprint"
            java.lang.Long r13 = java.lang.Long.valueOf(r10)     // Catch:{ IOException -> 0x0c90 }
            r6.put(r8, r13)     // Catch:{ IOException -> 0x0c90 }
            java.lang.String r8 = "metadata"
            r6.put(r8, r4)     // Catch:{ IOException -> 0x0c90 }
            android.database.sqlite.SQLiteDatabase r4 = r2.d0()     // Catch:{ SQLiteException -> 0x0c93 }
            java.lang.String r8 = "raw_events_metadata"
            r13 = 4
            r14 = 0
            r4.insertWithOnConflict(r8, r14, r6, r13)     // Catch:{ SQLiteException -> 0x0c93 }
            b3.o r1 = r46.f0()     // Catch:{ all -> 0x065a }
            java.lang.Iterable r2 = r9.f8726g     // Catch:{ all -> 0x065a }
            b3.v r2 = (b3.C0395v) r2     // Catch:{ all -> 0x065a }
            java.util.Objects.requireNonNull(r2)     // Catch:{ all -> 0x065a }
            android.os.Bundle r2 = r2.f8782a     // Catch:{ all -> 0x065a }
            java.util.Set r2 = r2.keySet()     // Catch:{ all -> 0x065a }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x065a }
        L_0x0ba9:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x065a }
            if (r3 == 0) goto L_0x0bbd
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x065a }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x065a }
            boolean r3 = r5.equals(r3)     // Catch:{ all -> 0x065a }
            if (r3 == 0) goto L_0x0ba9
        L_0x0bbb:
            r12 = 1
            goto L_0x0bf7
        L_0x0bbd:
            b3.l0 r2 = r46.e0()     // Catch:{ all -> 0x065a }
            java.lang.Object r3 = r9.f8723d     // Catch:{ all -> 0x065a }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x065a }
            java.lang.Object r4 = r9.f8724e     // Catch:{ all -> 0x065a }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x065a }
            boolean r2 = r2.C(r3, r4)     // Catch:{ all -> 0x065a }
            b3.o r13 = r46.f0()     // Catch:{ all -> 0x065a }
            long r14 = r46.f()     // Catch:{ all -> 0x065a }
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r16 = r3
            b3.k r4 = r13.s0(r14, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x065a }
            if (r2 == 0) goto L_0x0bf7
            long r4 = r4.f8622e     // Catch:{ all -> 0x065a }
            b3.g r2 = r46.d0()     // Catch:{ all -> 0x065a }
            b3.G r6 = b3.H.f8186p     // Catch:{ all -> 0x065a }
            int r2 = r2.u(r3, r6)     // Catch:{ all -> 0x065a }
            long r2 = (long) r2     // Catch:{ all -> 0x065a }
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 >= 0) goto L_0x0bf7
            goto L_0x0bbb
        L_0x0bf7:
            r1.m()     // Catch:{ all -> 0x065a }
            r1.n()     // Catch:{ all -> 0x065a }
            java.lang.Object r2 = r9.f8723d     // Catch:{ all -> 0x065a }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x065a }
            I2.D.d(r2)     // Catch:{ all -> 0x065a }
            b3.K1 r3 = r1.f8030c     // Catch:{ all -> 0x065a }
            b3.c0 r3 = r3.i0()     // Catch:{ all -> 0x065a }
            com.google.android.gms.internal.measurement.c1 r3 = r3.O(r9)     // Catch:{ all -> 0x065a }
            byte[] r3 = r3.a()     // Catch:{ all -> 0x065a }
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch:{ all -> 0x065a }
            r4.<init>()     // Catch:{ all -> 0x065a }
            java.lang.String r5 = "app_id"
            r4.put(r5, r2)     // Catch:{ all -> 0x065a }
            java.lang.String r5 = "name"
            java.lang.Object r6 = r9.f8724e     // Catch:{ all -> 0x065a }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x065a }
            r4.put(r5, r6)     // Catch:{ all -> 0x065a }
            java.lang.String r5 = "timestamp"
            long r13 = r9.f8721b     // Catch:{ all -> 0x065a }
            java.lang.Long r6 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x065a }
            r4.put(r5, r6)     // Catch:{ all -> 0x065a }
            java.lang.String r5 = "metadata_fingerprint"
            java.lang.Long r6 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x065a }
            r4.put(r5, r6)     // Catch:{ all -> 0x065a }
            java.lang.String r5 = "data"
            r4.put(r5, r3)     // Catch:{ all -> 0x065a }
            java.lang.String r3 = "realtime"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x065a }
            r4.put(r3, r5)     // Catch:{ all -> 0x065a }
            android.database.sqlite.SQLiteDatabase r3 = r1.d0()     // Catch:{ SQLiteException -> 0x0c6e }
            r5 = r43
            r6 = 0
            long r3 = r3.insert(r5, r6, r4)     // Catch:{ SQLiteException -> 0x0c6e }
            r5 = -1
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 != 0) goto L_0x0c71
            java.lang.Object r3 = r1.f2148b     // Catch:{ SQLiteException -> 0x0c6e }
            b3.s0 r3 = (b3.C0389s0) r3     // Catch:{ SQLiteException -> 0x0c6e }
            b3.Y r3 = r3.a()     // Catch:{ SQLiteException -> 0x0c6e }
            b3.W r3 = r3.q()     // Catch:{ SQLiteException -> 0x0c6e }
            java.lang.String r4 = "Failed to insert raw event (got -1). appId"
            b3.X r2 = b3.Y.u(r2)     // Catch:{ SQLiteException -> 0x0c6e }
            r3.b(r2, r4)     // Catch:{ SQLiteException -> 0x0c6e }
            goto L_0x0cc4
        L_0x0c6e:
            r0 = move-exception
            r2 = r0
            goto L_0x0c76
        L_0x0c71:
            r2 = 0
            r7.f8249o = r2     // Catch:{ all -> 0x065a }
            goto L_0x0cc4
        L_0x0c76:
            java.lang.Object r1 = r1.f2148b     // Catch:{ all -> 0x065a }
            b3.s0 r1 = (b3.C0389s0) r1     // Catch:{ all -> 0x065a }
            b3.Y r1 = r1.a()     // Catch:{ all -> 0x065a }
            b3.W r1 = r1.q()     // Catch:{ all -> 0x065a }
            java.lang.String r3 = "Error storing raw event. appId"
            java.lang.Object r4 = r9.f8723d     // Catch:{ all -> 0x065a }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x065a }
            b3.X r4 = b3.Y.u(r4)     // Catch:{ all -> 0x065a }
            r1.c(r4, r2, r3)     // Catch:{ all -> 0x065a }
            goto L_0x0cc4
        L_0x0c90:
            r0 = move-exception
            r2 = r0
            goto L_0x0caf
        L_0x0c93:
            r0 = move-exception
            r4 = r0
            java.lang.Object r2 = r2.f2148b     // Catch:{ IOException -> 0x0c90 }
            b3.s0 r2 = (b3.C0389s0) r2     // Catch:{ IOException -> 0x0c90 }
            b3.Y r2 = r2.a()     // Catch:{ IOException -> 0x0c90 }
            b3.W r2 = r2.q()     // Catch:{ IOException -> 0x0c90 }
            java.lang.String r5 = "Error storing raw event metadata. appId"
            java.lang.String r3 = r3.p()     // Catch:{ IOException -> 0x0c90 }
            b3.X r3 = b3.Y.u(r3)     // Catch:{ IOException -> 0x0c90 }
            r2.c(r3, r4, r5)     // Catch:{ IOException -> 0x0c90 }
            throw r4     // Catch:{ IOException -> 0x0c90 }
        L_0x0caf:
            b3.Y r3 = r46.a()     // Catch:{ all -> 0x065a }
            b3.W r3 = r3.q()     // Catch:{ all -> 0x065a }
            java.lang.String r4 = "Data loss. Failed to insert raw event metadata. appId"
            java.lang.String r1 = r1.o()     // Catch:{ all -> 0x065a }
            b3.X r1 = b3.Y.u(r1)     // Catch:{ all -> 0x065a }
            r3.c(r1, r2, r4)     // Catch:{ all -> 0x065a }
        L_0x0cc4:
            b3.o r1 = r46.f0()     // Catch:{ all -> 0x065a }
            r1.b0()     // Catch:{ all -> 0x065a }
            b3.o r1 = r46.f0()
            r1.c0()
            r46.L()
            b3.Y r1 = r46.a()
            b3.W r1 = r1.t()
            long r2 = java.lang.System.nanoTime()
            long r2 = r2 - r31
            r4 = 500000(0x7a120, double:2.47033E-318)
            long r2 = r2 + r4
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 / r4
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "Background event processing time, ms"
            r1.b(r2, r3)
            return
        L_0x0cf5:
            r0 = move-exception
            goto L_0x021b
        L_0x0cf8:
            b3.o r2 = r46.f0()
            r2.c0()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.l(b3.w, b3.R1):void");
    }

    public final void l0(R1 r12) {
        c().m();
        k0();
        String str = r12.f8352a;
        D.d(str);
        E0 c9 = E0.c(r12.x, r12.f8369s);
        b(str);
        a().f8428o.c(str, c9, "Setting storage consent for package");
        c().m();
        k0();
        this.f8227B.put(str, c9);
        C0377o oVar = this.f8238c;
        S(oVar);
        oVar.T(str, c9);
    }

    public final void m(C0345d0 d0Var, C0564j1 j1Var) {
        h hVar;
        C0613t1 t1Var;
        boolean z9;
        int i6;
        C0356h hVar2;
        C0564j1 j1Var2 = j1Var;
        c().m();
        k0();
        String B02 = ((C0569k1) j1Var2.f13543b).B0();
        EnumMap enumMap = new EnumMap(D0.class);
        int length = B02.length();
        int length2 = D0.values().length;
        C0356h hVar3 = C0356h.UNSET;
        if (length < length2 || B02.charAt(0) != '1') {
            hVar = new h((byte) 0, 22);
        } else {
            D0[] values = D0.values();
            int length3 = values.length;
            int i9 = 0;
            int i10 = 1;
            while (i9 < length3) {
                D0 d02 = values[i9];
                int i11 = i10 + 1;
                char charAt = B02.charAt(i10);
                C0356h[] values2 = C0356h.values();
                int length4 = values2.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length4) {
                        hVar2 = hVar3;
                        break;
                    }
                    hVar2 = values2[i12];
                    if (hVar2.f8582a == charAt) {
                        break;
                    }
                    i12++;
                }
                enumMap.put(d02, hVar2);
                i9++;
                i10 = i11;
            }
            hVar = new h(enumMap);
        }
        String D9 = d0Var.D();
        c().m();
        k0();
        E0 b9 = b(D9);
        D0 d03 = D0.AD_STORAGE;
        EnumMap enumMap2 = b9.f8072a;
        B0 b02 = (B0) enumMap2.get(d03);
        B0 b03 = B0.UNINITIALIZED;
        if (b02 == null) {
            b02 = b03;
        }
        int ordinal = b02.ordinal();
        C0356h hVar4 = C0356h.REMOTE_ENFORCED_DEFAULT;
        C0356h hVar5 = C0356h.FAILSAFE;
        int i13 = b9.f8073b;
        if (ordinal == 1) {
            hVar.I(d03, hVar4);
        } else if (ordinal == 2 || ordinal == 3) {
            hVar.H(d03, i13);
        } else {
            hVar.I(d03, hVar5);
        }
        D0 d04 = D0.ANALYTICS_STORAGE;
        B0 b04 = (B0) enumMap2.get(d04);
        if (b04 != null) {
            b03 = b04;
        }
        int ordinal2 = b03.ordinal();
        if (ordinal2 == 1) {
            hVar.I(d04, hVar4);
        } else if (ordinal2 == 2 || ordinal2 == 3) {
            hVar.H(d04, i13);
        } else {
            hVar.I(d04, hVar5);
        }
        String D10 = d0Var.D();
        c().m();
        k0();
        C0383q p02 = p0(D10, n0(D10), b(D10), hVar);
        Boolean bool = p02.f8708c;
        D.g(bool);
        boolean booleanValue = bool.booleanValue();
        j1Var.b();
        ((C0569k1) j1Var2.f13543b).f1(booleanValue);
        String str = p02.f8709d;
        if (!TextUtils.isEmpty(str)) {
            j1Var.b();
            ((C0569k1) j1Var2.f13543b).g1(str);
        }
        c().m();
        k0();
        Iterator it = Collections.unmodifiableList(((C0569k1) j1Var2.f13543b).U1()).iterator();
        while (true) {
            if (!it.hasNext()) {
                t1Var = null;
                break;
            }
            t1Var = (C0613t1) it.next();
            if ("_npa".equals(t1Var.r())) {
                break;
            }
        }
        if (t1Var != null) {
            D0 d05 = D0.AD_PERSONALIZATION;
            C0356h hVar6 = (C0356h) ((EnumMap) hVar.f3856b).get(d05);
            if (hVar6 == null) {
                hVar6 = hVar3;
            }
            if (hVar6 == hVar3) {
                C0377o oVar = this.f8238c;
                S(oVar);
                N1 i02 = oVar.i0(d0Var.D(), "_npa");
                C0356h hVar7 = C0356h.MANIFEST;
                C0356h hVar8 = C0356h.API;
                if (i02 != null) {
                    String str2 = i02.f8291b;
                    if ("tcf".equals(str2)) {
                        hVar.I(d05, C0356h.TCF);
                    } else if ("app".equals(str2)) {
                        hVar.I(d05, hVar8);
                    } else {
                        hVar.I(d05, hVar7);
                    }
                } else {
                    Boolean w7 = d0Var.w();
                    if (w7 == null || ((w7.booleanValue() && t1Var.v() != 1) || (!w7.booleanValue() && t1Var.v() != 0))) {
                        hVar.I(d05, hVar8);
                    } else {
                        hVar.I(d05, hVar7);
                    }
                }
            }
        } else {
            int D11 = D(d0Var.D(), hVar);
            C0608s1 A9 = C0613t1.A();
            A9.b();
            ((C0613t1) A9.f13543b).C("_npa");
            e().getClass();
            long currentTimeMillis = System.currentTimeMillis();
            A9.b();
            ((C0613t1) A9.f13543b).B(currentTimeMillis);
            A9.b();
            ((C0613t1) A9.f13543b).F((long) D11);
            j1Var.b();
            ((C0569k1) j1Var2.f13543b).d0((C0613t1) A9.e());
            Y a3 = a();
            a3.f8428o.c("non_personalized_ads(_npa)", Integer.valueOf(D11), "Setting user property");
        }
        String hVar9 = hVar.toString();
        j1Var.b();
        ((C0569k1) j1Var2.f13543b).e1(hVar9);
        String D12 = d0Var.D();
        C0369l0 l0Var = this.f8236a;
        l0Var.m();
        l0Var.s(D12);
        B0 H8 = l0Var.H(D12);
        if (H8 != null && H8.s() && !H8.t()) {
            z9 = false;
        } else {
            z9 = true;
        }
        List X2 = j1Var.X();
        for (int i14 = 0; i14 < X2.size(); i14++) {
            if ("_tcf".equals(((C0529c1) X2.get(i14)).s())) {
                C0524b1 b1Var = (C0524b1) ((C0529c1) X2.get(i14)).i();
                List h5 = b1Var.h();
                int i15 = 0;
                while (true) {
                    if (i15 >= h5.size()) {
                        break;
                    } else if ("_tcfd".equals(((C0544f1) h5.get(i15)).q())) {
                        String s3 = ((C0544f1) h5.get(i15)).s();
                        if (z9 && s3.length() > 4) {
                            char[] charArray = s3.toCharArray();
                            int i16 = 1;
                            while (true) {
                                if (i16 >= 64) {
                                    i6 = 1;
                                    i16 = 0;
                                    break;
                                } else if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i16)) {
                                    i6 = 1;
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i6 | i16);
                            s3 = String.valueOf(charArray);
                        }
                        C0539e1 B9 = C0544f1.B();
                        B9.h("_tcfd");
                        B9.i(s3);
                        b1Var.b();
                        ((C0529c1) b1Var.f13543b).A(i15, (C0544f1) B9.e());
                    } else {
                        i15++;
                    }
                }
                j1Var2.a0(i14, b1Var);
                return;
            }
        }
    }

    public final void m0(R1 r12) {
        boolean z9;
        c().m();
        k0();
        String str = r12.f8352a;
        D.d(str);
        C0383q b9 = C0383q.b(r12.f8374y);
        a().f8428o.c(str, b9, "Setting DMA consent for package");
        c().m();
        k0();
        B0 a3 = C0383q.c(100, o0(str)).a();
        this.f8228C.put(str, b9);
        C0377o oVar = this.f8238c;
        S(oVar);
        D.g(str);
        D.g(b9);
        oVar.m();
        oVar.n();
        E0 H8 = oVar.H(str);
        E0 e0 = E0.f8071c;
        if (H8 == e0) {
            oVar.T(str, e0);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", b9.f8707b);
        oVar.L(contentValues);
        B0 a7 = C0383q.c(100, o0(str)).a();
        c().m();
        k0();
        B0 b02 = B0.DENIED;
        B0 b03 = B0.GRANTED;
        boolean z10 = true;
        if (a3 == b02 && a7 == b03) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!(a3 == b03 && a7 == b02)) {
            z10 = false;
        }
        if (z9 || z10) {
            a().f8428o.b(str, "Generated _dcu event for");
            Bundle bundle = new Bundle();
            C0377o oVar2 = this.f8238c;
            S(oVar2);
            if (oVar2.s0(f(), str, false, false, false, false).f8623f < ((long) d0().u(str, H.f8183n0))) {
                bundle.putLong("_r", 1);
                C0377o oVar3 = this.f8238c;
                S(oVar3);
                C0365k s02 = oVar3.s0(f(), str, false, false, true, false);
                Y a9 = a();
                a9.f8428o.c(str, Long.valueOf(s02.f8623f), "_dcu realtime event count");
            }
            this.f8235J.b(str, "_dcu", bundle);
        }
    }

    public final void n(C0345d0 d0Var, C0564j1 j1Var) {
        boolean z9;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Serializable B9;
        C0345d0 d0Var2 = d0Var;
        c().m();
        k0();
        M0 O9 = P0.O();
        C0389s0 s0Var = d0Var2.f8507a;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.m();
        byte[] bArr = d0Var2.f8496H;
        if (bArr != null) {
            try {
                O9 = (M0) C0342c0.Z(O9, bArr);
            } catch (C0600q2 unused) {
                a().j.b(Y.u(d0Var.D()), "Failed to parse locally stored ad campaign info. appId");
            }
        }
        Iterator it = j1Var.X().iterator();
        while (true) {
            Serializable serializable = null;
            if (!it.hasNext()) {
                break;
            }
            C0529c1 c1Var = (C0529c1) it.next();
            if (c1Var.s().equals("_cmp")) {
                C0544f1 u9 = C0342c0.u(c1Var, "gclid");
                if (u9 == null) {
                    obj = null;
                } else {
                    obj = C0342c0.B(u9);
                }
                Object obj5 = "";
                if (obj == null) {
                    obj = obj5;
                }
                String str = (String) obj;
                C0544f1 u10 = C0342c0.u(c1Var, "gbraid");
                if (u10 == null) {
                    obj2 = null;
                } else {
                    obj2 = C0342c0.B(u10);
                }
                if (obj2 == null) {
                    obj2 = obj5;
                }
                String str2 = (String) obj2;
                C0544f1 u11 = C0342c0.u(c1Var, "gad_source");
                if (u11 == null) {
                    obj3 = null;
                } else {
                    obj3 = C0342c0.B(u11);
                }
                if (obj3 != null) {
                    obj5 = obj3;
                }
                String str3 = (String) obj5;
                String[] split = ((String) H.f8172i1.a((Object) null)).split(",");
                i0();
                HashMap hashMap = new HashMap();
                for (C0544f1 f1Var : c1Var.p()) {
                    if (Arrays.asList(split).contains(f1Var.q()) && (B9 = C0342c0.B(f1Var)) != null) {
                        hashMap.put(f1Var.q(), B9);
                    }
                }
                if (!hashMap.isEmpty()) {
                    long j5 = 0L;
                    C0544f1 u12 = C0342c0.u(c1Var, "click_timestamp");
                    if (u12 == null) {
                        obj4 = null;
                    } else {
                        obj4 = C0342c0.B(u12);
                    }
                    if (obj4 != null) {
                        j5 = obj4;
                    }
                    long longValue = ((Long) j5).longValue();
                    if (longValue <= 0) {
                        longValue = c1Var.u();
                    }
                    C0544f1 u13 = C0342c0.u(c1Var, "_cis");
                    if (u13 != null) {
                        serializable = C0342c0.B(u13);
                    }
                    if ("referrer API v2".equals(serializable)) {
                        if (longValue > ((P0) O9.f13543b).N()) {
                            if (str.isEmpty()) {
                                O9.b();
                                ((P0) O9.f13543b).q();
                            } else {
                                O9.b();
                                ((P0) O9.f13543b).p(str);
                            }
                            if (str2.isEmpty()) {
                                O9.b();
                                ((P0) O9.f13543b).s();
                            } else {
                                O9.b();
                                ((P0) O9.f13543b).r(str2);
                            }
                            if (str3.isEmpty()) {
                                O9.b();
                                ((P0) O9.f13543b).u();
                            } else {
                                O9.b();
                                ((P0) O9.f13543b).t(str3);
                            }
                            O9.b();
                            ((P0) O9.f13543b).v(longValue);
                            O9.b();
                            ((P0) O9.f13543b).x().clear();
                            HashMap E9 = E(c1Var);
                            O9.b();
                            ((P0) O9.f13543b).x().putAll(E9);
                        }
                    } else if (longValue > ((P0) O9.f13543b).F()) {
                        if (str.isEmpty()) {
                            O9.b();
                            ((P0) O9.f13543b).R();
                        } else {
                            O9.b();
                            ((P0) O9.f13543b).Q(str);
                        }
                        if (str2.isEmpty()) {
                            O9.b();
                            ((P0) O9.f13543b).T();
                        } else {
                            O9.b();
                            ((P0) O9.f13543b).S(str2);
                        }
                        if (str3.isEmpty()) {
                            O9.b();
                            ((P0) O9.f13543b).V();
                        } else {
                            O9.b();
                            ((P0) O9.f13543b).U(str3);
                        }
                        O9.b();
                        ((P0) O9.f13543b).W(longValue);
                        O9.b();
                        ((P0) O9.f13543b).w().clear();
                        HashMap E10 = E(c1Var);
                        O9.b();
                        ((P0) O9.f13543b).w().putAll(E10);
                    }
                }
            }
        }
        if (!((P0) O9.e()).equals(P0.P())) {
            j1Var.b();
            ((C0569k1) j1Var.f13543b).k1((P0) O9.e());
        }
        byte[] a3 = ((P0) O9.e()).a();
        C0381p0 p0Var2 = s0Var.f8738g;
        C0389s0.l(p0Var2);
        p0Var2.m();
        boolean z10 = d0Var2.Q;
        if (d0Var2.f8496H != a3) {
            z9 = true;
        } else {
            z9 = false;
        }
        d0Var2.Q = z10 | z9;
        d0Var2.f8496H = a3;
        if (d0Var.o()) {
            C0377o oVar = this.f8238c;
            S(oVar);
            oVar.r0(d0Var2, false);
        }
        if (d0().w((String) null, H.f8169h1)) {
            C0377o oVar2 = this.f8238c;
            S(oVar2);
            oVar2.g0(d0Var.D(), "_lgclid");
        }
    }

    public final C0383q n0(String str) {
        c().m();
        k0();
        HashMap hashMap = this.f8228C;
        C0383q qVar = (C0383q) hashMap.get(str);
        if (qVar != null) {
            return qVar;
        }
        C0377o oVar = this.f8238c;
        S(oVar);
        D.g(str);
        oVar.m();
        oVar.n();
        C0383q b9 = C0383q.b(oVar.K("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}));
        hashMap.put(str, b9);
        return b9;
    }

    public final String o(E0 e0) {
        if (!e0.i(D0.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        j0().k0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new Object[]{new BigInteger(1, bArr)});
    }

    public final Bundle o0(String str) {
        String str2;
        int i6;
        String str3;
        c().m();
        k0();
        C0369l0 l0Var = this.f8236a;
        S(l0Var);
        if (l0Var.H(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        E0 b9 = b(str);
        Bundle bundle2 = new Bundle();
        Iterator it = b9.f8072a.entrySet().iterator();
        while (true) {
            str2 = "denied";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int ordinal = ((B0) entry.getValue()).ordinal();
            if (ordinal != 2) {
                if (ordinal != 3) {
                    str2 = null;
                } else {
                    str2 = "granted";
                }
            }
            if (str2 != null) {
                bundle2.putString(((D0) entry.getKey()).f8069a, str2);
            }
        }
        bundle.putAll(bundle2);
        C0383q p02 = p0(str, n0(str), b9, new h((byte) 0, 22));
        Bundle bundle3 = new Bundle();
        for (Map.Entry entry2 : p02.f8710e.entrySet()) {
            int ordinal2 = ((B0) entry2.getValue()).ordinal();
            if (ordinal2 == 2) {
                str3 = str2;
            } else if (ordinal2 != 3) {
                str3 = null;
            } else {
                str3 = "granted";
            }
            if (str3 != null) {
                bundle3.putString(((D0) entry2.getKey()).f8069a, str3);
            }
        }
        Boolean bool = p02.f8708c;
        if (bool != null) {
            bundle3.putString("is_dma_region", bool.toString());
        }
        String str4 = p02.f8709d;
        if (str4 != null) {
            bundle3.putString("cps_display_str", str4);
        }
        bundle.putAll(bundle3);
        C0377o oVar = this.f8238c;
        S(oVar);
        N1 i02 = oVar.i0(str, "_npa");
        if (i02 != null) {
            i6 = i02.f8294e.equals(1L);
        } else {
            i6 = D(str, new h((byte) 0, 22));
        }
        if (1 != i6) {
            str2 = "granted";
        }
        bundle.putString("ad_personalization", str2);
        return bundle;
    }

    public final void p(ArrayList arrayList) {
        D.b(!arrayList.isEmpty());
        if (this.f8258y != null) {
            a().f8421g.a("Set uploading progress before finishing the previous upload");
        } else {
            this.f8258y = new ArrayList(arrayList);
        }
    }

    public final C0383q p0(String str, C0383q qVar, E0 e0, h hVar) {
        D0 d02;
        boolean z9;
        B0 q5;
        C0369l0 l0Var = this.f8236a;
        S(l0Var);
        B0 H8 = l0Var.H(str);
        B0 b02 = B0.DENIED;
        D0 d03 = D0.AD_USER_DATA;
        int i6 = 90;
        if (H8 == null) {
            if (qVar.a() == b02) {
                i6 = qVar.f8706a;
                hVar.H(d03, i6);
            } else {
                hVar.I(d03, C0356h.FAILSAFE);
            }
            return new C0383q(Boolean.FALSE, i6, Boolean.TRUE, "-");
        }
        B0 a3 = qVar.a();
        B0 b03 = B0.GRANTED;
        boolean z10 = false;
        if (a3 == b03 || a3 == b02) {
            i6 = qVar.f8706a;
            hVar.H(d03, i6);
        } else {
            B0 b04 = B0.POLICY;
            B0 b05 = B0.UNINITIALIZED;
            if (a3 != b04 || (q5 = l0Var.q(str, d03)) == b05) {
                l0Var.m();
                l0Var.s(str);
                B0 H9 = l0Var.H(str);
                if (H9 != null) {
                    Iterator it = H9.q().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C0642z0 z0Var = (C0642z0) it.next();
                        if (d03 == C0369l0.x(z0Var.p())) {
                            d02 = C0369l0.x(z0Var.q());
                            break;
                        }
                    }
                }
                d02 = null;
                D0 d04 = D0.AD_STORAGE;
                B0 b06 = (B0) e0.f8072a.get(d04);
                if (b06 != null) {
                    b05 = b06;
                }
                if (b05 == b03 || b05 == b02) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (d02 != d04 || !z9) {
                    hVar.I(d03, C0356h.REMOTE_DEFAULT);
                    if (true != l0Var.G(str, d03)) {
                        a3 = b02;
                    } else {
                        a3 = b03;
                    }
                } else {
                    hVar.I(d03, C0356h.REMOTE_DELEGATION);
                    a3 = b05;
                }
            } else {
                hVar.I(d03, C0356h.REMOTE_ENFORCED_DEFAULT);
                a3 = q5;
            }
        }
        l0Var.m();
        l0Var.s(str);
        B0 H10 = l0Var.H(str);
        if (H10 == null || !H10.s() || H10.t()) {
            z10 = true;
        }
        S(l0Var);
        l0Var.m();
        l0Var.s(str);
        TreeSet treeSet = new TreeSet();
        B0 H11 = l0Var.H(str);
        if (H11 != null) {
            for (A0 p5 : H11.r()) {
                treeSet.add(p5.p());
            }
        }
        if (a3 == b02 || treeSet.isEmpty()) {
            return new C0383q(Boolean.FALSE, i6, Boolean.valueOf(z10), "-");
        }
        Boolean bool = Boolean.TRUE;
        Boolean valueOf = Boolean.valueOf(z10);
        String str2 = "";
        if (z10) {
            str2 = TextUtils.join(str2, treeSet);
        }
        return new C0383q(bool, i6, valueOf, str2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r7v0 */
    /* JADX WARNING: type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r7v3 */
    /* JADX WARNING: type inference failed for: r7v4 */
    /* JADX WARNING: type inference failed for: r7v6, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r7v9 */
    /* JADX WARNING: type inference failed for: r7v10 */
    /* JADX WARNING: type inference failed for: r7v13 */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0127, code lost:
        if (r7 == 0) goto L_0x012a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x01a2, code lost:
        if (r1 != null) goto L_0x017d;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01c1 A[SYNTHETIC, Splitter:B:80:0x01c1] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:71:0x01a5=Splitter:B:71:0x01a5, B:44:0x012a=Splitter:B:44:0x012a, B:35:0x010b=Splitter:B:35:0x010b, B:57:0x017d=Splitter:B:57:0x017d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q() {
        /*
            r11 = this;
            b3.p0 r0 = r11.c()
            r0.m()
            r11.k0()
            r0 = 1
            r11.f8256v = r0
            r0 = 0
            b3.s0 r1 = r11.f8246l     // Catch:{ all -> 0x0028 }
            r1.getClass()     // Catch:{ all -> 0x0028 }
            b3.n1 r1 = r1.o()     // Catch:{ all -> 0x0028 }
            java.lang.Boolean r1 = r1.f8663f     // Catch:{ all -> 0x0028 }
            if (r1 != 0) goto L_0x002b
            b3.Y r1 = r11.a()     // Catch:{ all -> 0x0028 }
            b3.W r1 = r1.j     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "Upload data called on the client side before use of service was decided"
            r1.a(r2)     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x0028:
            r1 = move-exception
            goto L_0x01c5
        L_0x002b:
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x003e
            b3.Y r1 = r11.a()     // Catch:{ all -> 0x0028 }
            b3.W r1 = r1.f8421g     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "Upload called in the client side when service should be used"
            r1.a(r2)     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x003e:
            long r1 = r11.f8249o     // Catch:{ all -> 0x0028 }
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x004b
            r11.L()     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x004b:
            b3.p0 r1 = r11.c()     // Catch:{ all -> 0x0028 }
            r1.m()     // Catch:{ all -> 0x0028 }
            java.util.ArrayList r1 = r11.f8258y     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x0063
            b3.Y r1 = r11.a()     // Catch:{ all -> 0x0028 }
            b3.W r1 = r1.f8428o     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "Uploading requested multiple times"
            r1.a(r2)     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x0063:
            b3.c0 r1 = r11.f8237b     // Catch:{ all -> 0x0028 }
            S(r1)     // Catch:{ all -> 0x0028 }
            boolean r1 = r1.G()     // Catch:{ all -> 0x0028 }
            if (r1 != 0) goto L_0x007e
            b3.Y r1 = r11.a()     // Catch:{ all -> 0x0028 }
            b3.W r1 = r1.f8428o     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = "Network not connected, ignoring upload request"
            r1.a(r2)     // Catch:{ all -> 0x0028 }
            r11.L()     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x007e:
            M2.a r1 = r11.e()     // Catch:{ all -> 0x0028 }
            r1.getClass()     // Catch:{ all -> 0x0028 }
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0028 }
            b3.g r5 = r11.d0()     // Catch:{ all -> 0x0028 }
            b3.G r6 = b3.H.f8173j0     // Catch:{ all -> 0x0028 }
            r7 = 0
            int r5 = r5.u(r7, r6)     // Catch:{ all -> 0x0028 }
            r11.d0()     // Catch:{ all -> 0x0028 }
            b3.G r6 = b3.H.f8160e     // Catch:{ all -> 0x0028 }
            java.lang.Object r6 = r6.a(r7)     // Catch:{ all -> 0x0028 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0028 }
            long r8 = r6.longValue()     // Catch:{ all -> 0x0028 }
            long r8 = r1 - r8
            r6 = 0
        L_0x00a6:
            if (r6 >= r5) goto L_0x00b1
            boolean r10 = r11.G(r8, r7)     // Catch:{ all -> 0x0028 }
            if (r10 == 0) goto L_0x00b1
            int r6 = r6 + 1
            goto L_0x00a6
        L_0x00b1:
            com.google.android.gms.internal.measurement.M3.a()     // Catch:{ all -> 0x0028 }
            b3.p0 r5 = r11.c()     // Catch:{ all -> 0x0028 }
            r5.m()     // Catch:{ all -> 0x0028 }
            r11.F()     // Catch:{ all -> 0x0028 }
            b3.p1 r5 = r11.f8244i     // Catch:{ all -> 0x0028 }
            b3.g0 r5 = r5.f8703i     // Catch:{ all -> 0x0028 }
            long r5 = r5.a()     // Catch:{ all -> 0x0028 }
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 == 0) goto L_0x00df
            b3.Y r3 = r11.a()     // Catch:{ all -> 0x0028 }
            b3.W r3 = r3.f8427n     // Catch:{ all -> 0x0028 }
            java.lang.String r4 = "Uploading events. Elapsed time since last upload attempt (ms)"
            long r5 = r1 - r5
            long r5 = java.lang.Math.abs(r5)     // Catch:{ all -> 0x0028 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0028 }
            r3.b(r5, r4)     // Catch:{ all -> 0x0028 }
        L_0x00df:
            b3.o r3 = r11.f8238c     // Catch:{ all -> 0x0028 }
            S(r3)     // Catch:{ all -> 0x0028 }
            java.lang.String r3 = r3.u()     // Catch:{ all -> 0x0028 }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x0028 }
            r5 = -1
            if (r4 != 0) goto L_0x0138
            long r8 = r11.f8226A     // Catch:{ all -> 0x0028 }
            int r4 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x0133
            b3.o r4 = r11.f8238c     // Catch:{ all -> 0x0028 }
            S(r4)     // Catch:{ all -> 0x0028 }
            android.database.sqlite.SQLiteDatabase r8 = r4.d0()     // Catch:{ SQLiteException -> 0x0116 }
            java.lang.String r9 = "select rowid from raw_events order by rowid desc limit 1;"
            android.database.Cursor r7 = r8.rawQuery(r9, r7)     // Catch:{ SQLiteException -> 0x0116 }
            boolean r8 = r7.moveToFirst()     // Catch:{ SQLiteException -> 0x0116 }
            if (r8 != 0) goto L_0x010f
        L_0x010b:
            r7.close()     // Catch:{ all -> 0x0028 }
            goto L_0x012a
        L_0x010f:
            long r5 = r7.getLong(r0)     // Catch:{ SQLiteException -> 0x0116 }
            goto L_0x010b
        L_0x0114:
            r1 = move-exception
            goto L_0x012d
        L_0x0116:
            r8 = move-exception
            java.lang.Object r4 = r4.f2148b     // Catch:{ all -> 0x0114 }
            b3.s0 r4 = (b3.C0389s0) r4     // Catch:{ all -> 0x0114 }
            b3.Y r4 = r4.f8737f     // Catch:{ all -> 0x0114 }
            b3.C0389s0.l(r4)     // Catch:{ all -> 0x0114 }
            b3.W r4 = r4.f8421g     // Catch:{ all -> 0x0114 }
            java.lang.String r9 = "Error querying raw events"
            r4.b(r8, r9)     // Catch:{ all -> 0x0114 }
            if (r7 == 0) goto L_0x012a
            goto L_0x010b
        L_0x012a:
            r11.f8226A = r5     // Catch:{ all -> 0x0028 }
            goto L_0x0133
        L_0x012d:
            if (r7 == 0) goto L_0x0132
            r7.close()     // Catch:{ all -> 0x0028 }
        L_0x0132:
            throw r1     // Catch:{ all -> 0x0028 }
        L_0x0133:
            r11.r(r1, r3)     // Catch:{ all -> 0x0028 }
            goto L_0x01b9
        L_0x0138:
            r11.f8226A = r5     // Catch:{ all -> 0x0028 }
            b3.o r3 = r11.f8238c     // Catch:{ all -> 0x0028 }
            S(r3)     // Catch:{ all -> 0x0028 }
            r11.d0()     // Catch:{ all -> 0x0028 }
            b3.G r4 = b3.H.f8160e     // Catch:{ all -> 0x0028 }
            java.lang.Object r4 = r4.a(r7)     // Catch:{ all -> 0x0028 }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0028 }
            long r4 = r4.longValue()     // Catch:{ all -> 0x0028 }
            long r1 = r1 - r4
            r3.m()     // Catch:{ all -> 0x0028 }
            r3.n()     // Catch:{ all -> 0x0028 }
            android.database.sqlite.SQLiteDatabase r4 = r3.d0()     // Catch:{ SQLiteException -> 0x018f, all -> 0x018c }
            java.lang.String r5 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ SQLiteException -> 0x018f, all -> 0x018c }
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch:{ SQLiteException -> 0x018f, all -> 0x018c }
            android.database.Cursor r1 = r4.rawQuery(r5, r1)     // Catch:{ SQLiteException -> 0x018f, all -> 0x018c }
            boolean r2 = r1.moveToFirst()     // Catch:{ SQLiteException -> 0x0183 }
            if (r2 != 0) goto L_0x0185
            java.lang.Object r2 = r3.f2148b     // Catch:{ SQLiteException -> 0x0183 }
            b3.s0 r2 = (b3.C0389s0) r2     // Catch:{ SQLiteException -> 0x0183 }
            b3.Y r2 = r2.f8737f     // Catch:{ SQLiteException -> 0x0183 }
            b3.C0389s0.l(r2)     // Catch:{ SQLiteException -> 0x0183 }
            b3.W r2 = r2.f8428o     // Catch:{ SQLiteException -> 0x0183 }
            java.lang.String r4 = "No expired configs for apps with pending events"
            r2.a(r4)     // Catch:{ SQLiteException -> 0x0183 }
        L_0x017d:
            r1.close()     // Catch:{ all -> 0x0028 }
            goto L_0x01a5
        L_0x0181:
            r2 = move-exception
            goto L_0x018a
        L_0x0183:
            r2 = move-exception
            goto L_0x0192
        L_0x0185:
            java.lang.String r7 = r1.getString(r0)     // Catch:{ SQLiteException -> 0x0183 }
            goto L_0x017d
        L_0x018a:
            r7 = r1
            goto L_0x01bf
        L_0x018c:
            r1 = move-exception
            r2 = r1
            goto L_0x01bf
        L_0x018f:
            r1 = move-exception
            r2 = r1
            r1 = r7
        L_0x0192:
            java.lang.Object r3 = r3.f2148b     // Catch:{ all -> 0x0181 }
            b3.s0 r3 = (b3.C0389s0) r3     // Catch:{ all -> 0x0181 }
            b3.Y r3 = r3.f8737f     // Catch:{ all -> 0x0181 }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x0181 }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x0181 }
            java.lang.String r4 = "Error selecting expired configs"
            r3.b(r2, r4)     // Catch:{ all -> 0x0181 }
            if (r1 == 0) goto L_0x01a5
            goto L_0x017d
        L_0x01a5:
            boolean r1 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x0028 }
            if (r1 != 0) goto L_0x01b9
            b3.o r1 = r11.f8238c     // Catch:{ all -> 0x0028 }
            S(r1)     // Catch:{ all -> 0x0028 }
            b3.d0 r1 = r1.q0(r7)     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x01b9
            r11.y(r1)     // Catch:{ all -> 0x0028 }
        L_0x01b9:
            r11.f8256v = r0
            r11.M()
            return
        L_0x01bf:
            if (r7 == 0) goto L_0x01c4
            r7.close()     // Catch:{ all -> 0x0028 }
        L_0x01c4:
            throw r2     // Catch:{ all -> 0x0028 }
        L_0x01c5:
            r11.f8256v = r0
            r11.M()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.q():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v47, resolved type: java.util.ArrayList} */
    /* JADX WARNING: type inference failed for: r12v44, types: [java.util.ArrayList] */
    /* JADX WARNING: type inference failed for: r12v46 */
    /* JADX WARNING: type inference failed for: r12v49 */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x021f, code lost:
        if (r11 != null) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x045f, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x0461, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x047f, code lost:
        r14 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x0586, code lost:
        r14.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0199, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x019a, code lost:
        r7.a().q().c(b3.Y.u(r38), r0, "Failed to merge queued bundle. appId");
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x034a A[SYNTHETIC, Splitter:B:149:0x034a] */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x045f A[ExcHandler: all (th java.lang.Throwable), Splitter:B:164:0x03b8] */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x049a  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x04a8  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x0586  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x05a2  */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x061e  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x0620  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x064e  */
    /* JADX WARNING: Removed duplicated region for block: B:326:0x0806  */
    /* JADX WARNING: Removed duplicated region for block: B:328:0x081a  */
    /* JADX WARNING: Removed duplicated region for block: B:390:0x0aac  */
    /* JADX WARNING: Removed duplicated region for block: B:395:0x0af8  */
    /* JADX WARNING: Removed duplicated region for block: B:428:0x07fc A[EDGE_INSN: B:428:0x07fc->B:324:0x07fc ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:443:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:445:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:446:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(long r36, java.lang.String r38) {
        /*
            r35 = this;
            r8 = r35
            r1 = r36
            r9 = r38
            java.lang.String r3 = "data"
            b3.g r0 = r35.d0()
            b3.G r4 = b3.H.f8167h
            int r0 = r0.u(r9, r4)
            b3.g r4 = r35.d0()
            b3.G r5 = b3.H.f8170i
            int r4 = r4.u(r9, r5)
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
            b3.o r6 = r35.f0()
            java.lang.Object r7 = r6.f2148b
            b3.s0 r7 = (b3.C0389s0) r7
            r6.m()
            r6.n()
            r10 = 1
            if (r0 <= 0) goto L_0x0034
            r11 = 1
            goto L_0x0035
        L_0x0034:
            r11 = 0
        L_0x0035:
            I2.D.b(r11)
            if (r4 <= 0) goto L_0x003c
            r11 = 1
            goto L_0x003d
        L_0x003c:
            r11 = 0
        L_0x003d:
            I2.D.b(r11)
            I2.D.d(r38)
            android.database.sqlite.SQLiteDatabase r15 = r6.d0()     // Catch:{ SQLiteException -> 0x0204, all -> 0x0202 }
            java.lang.String r16 = "queue"
            java.lang.String r11 = "rowid"
            java.lang.String r12 = "retry_count"
            java.lang.String[] r17 = new java.lang.String[]{r11, r3, r12}     // Catch:{ SQLiteException -> 0x0204, all -> 0x0202 }
            java.lang.String r18 = "app_id=?"
            java.lang.String[] r19 = new java.lang.String[]{r38}     // Catch:{ SQLiteException -> 0x0204, all -> 0x0202 }
            java.lang.String r22 = "rowid"
            java.lang.String r23 = java.lang.String.valueOf(r0)     // Catch:{ SQLiteException -> 0x0204, all -> 0x0202 }
            r20 = 0
            r21 = 0
            android.database.Cursor r11 = r15.query(r16, r17, r18, r19, r20, r21, r22, r23)     // Catch:{ SQLiteException -> 0x0204, all -> 0x0202 }
            boolean r0 = r11.moveToFirst()     // Catch:{ SQLiteException -> 0x0180 }
            if (r0 != 0) goto L_0x0079
            java.util.List r0 = java.util.Collections.emptyList()     // Catch:{ SQLiteException -> 0x0180 }
        L_0x006f:
            r11.close()
        L_0x0072:
            r23 = r0
            goto L_0x0223
        L_0x0076:
            r0 = move-exception
            goto L_0x01ff
        L_0x0079:
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ SQLiteException -> 0x0180 }
            r12.<init>()     // Catch:{ SQLiteException -> 0x0180 }
            r15 = 0
        L_0x007f:
            long r16 = r11.getLong(r5)     // Catch:{ SQLiteException -> 0x0180 }
            byte[] r0 = r11.getBlob(r10)     // Catch:{ IOException -> 0x01d4 }
            b3.K1 r10 = r6.f8030c     // Catch:{ IOException -> 0x01d4 }
            b3.c0 r10 = r10.i0()     // Catch:{ IOException -> 0x01d4 }
            java.io.ByteArrayInputStream r14 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x01bc }
            r14.<init>(r0)     // Catch:{ IOException -> 0x01bc }
            java.util.zip.GZIPInputStream r0 = new java.util.zip.GZIPInputStream     // Catch:{ IOException -> 0x01bc }
            r0.<init>(r14)     // Catch:{ IOException -> 0x01bc }
            java.io.ByteArrayOutputStream r13 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x01bc }
            r13.<init>()     // Catch:{ IOException -> 0x01bc }
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch:{ IOException -> 0x01bc }
            r22 = r6
        L_0x00a2:
            int r6 = r0.read(r5)     // Catch:{ IOException -> 0x01ac }
            if (r6 > 0) goto L_0x01b0
            r0.close()     // Catch:{ IOException -> 0x01ac }
            r14.close()     // Catch:{ IOException -> 0x01ac }
            byte[] r0 = r13.toByteArray()     // Catch:{ IOException -> 0x01ac }
            boolean r5 = r12.isEmpty()     // Catch:{ SQLiteException -> 0x0180 }
            if (r5 != 0) goto L_0x00c0
            int r5 = r0.length     // Catch:{ SQLiteException -> 0x0180 }
            int r5 = r5 + r15
            if (r5 <= r4) goto L_0x00c0
        L_0x00bc:
            r23 = r12
            goto L_0x01fb
        L_0x00c0:
            com.google.android.gms.internal.measurement.j1 r5 = com.google.android.gms.internal.measurement.C0569k1.U()     // Catch:{ IOException -> 0x0199 }
            com.google.android.gms.internal.measurement.g2 r5 = b3.C0342c0.Z(r5, r0)     // Catch:{ IOException -> 0x0199 }
            com.google.android.gms.internal.measurement.j1 r5 = (com.google.android.gms.internal.measurement.C0564j1) r5     // Catch:{ IOException -> 0x0199 }
            boolean r6 = r12.isEmpty()     // Catch:{ SQLiteException -> 0x0180 }
            if (r6 != 0) goto L_0x016a
            r6 = 0
            java.lang.Object r10 = r12.get(r6)     // Catch:{ SQLiteException -> 0x0180 }
            android.util.Pair r10 = (android.util.Pair) r10     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.Object r6 = r10.first     // Catch:{ SQLiteException -> 0x0180 }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ SQLiteException -> 0x0180 }
            com.google.android.gms.internal.measurement.h2 r10 = r5.e()     // Catch:{ SQLiteException -> 0x0180 }
            com.google.android.gms.internal.measurement.k1 r10 = (com.google.android.gms.internal.measurement.C0569k1) r10     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.String r13 = r6.u0()     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.String r14 = r10.u0()     // Catch:{ SQLiteException -> 0x0180 }
            boolean r13 = r13.equals(r14)     // Catch:{ SQLiteException -> 0x0180 }
            if (r13 == 0) goto L_0x00bc
            java.lang.String r13 = r6.B0()     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.String r14 = r10.B0()     // Catch:{ SQLiteException -> 0x0180 }
            boolean r13 = r13.equals(r14)     // Catch:{ SQLiteException -> 0x0180 }
            if (r13 == 0) goto L_0x00bc
            boolean r13 = r6.D0()     // Catch:{ SQLiteException -> 0x0180 }
            boolean r14 = r10.D0()     // Catch:{ SQLiteException -> 0x0180 }
            if (r13 != r14) goto L_0x00bc
            java.lang.String r13 = r6.F0()     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.String r14 = r10.F0()     // Catch:{ SQLiteException -> 0x0180 }
            boolean r13 = r13.equals(r14)     // Catch:{ SQLiteException -> 0x0180 }
            if (r13 == 0) goto L_0x00bc
            com.google.android.gms.internal.measurement.n2 r6 = r6.U1()     // Catch:{ SQLiteException -> 0x0180 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ SQLiteException -> 0x0180 }
        L_0x011d:
            boolean r13 = r6.hasNext()     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.String r14 = "_npa"
            if (r13 == 0) goto L_0x013f
            java.lang.Object r13 = r6.next()     // Catch:{ SQLiteException -> 0x0180 }
            com.google.android.gms.internal.measurement.t1 r13 = (com.google.android.gms.internal.measurement.C0613t1) r13     // Catch:{ SQLiteException -> 0x0180 }
            r23 = r6
            java.lang.String r6 = r13.r()     // Catch:{ SQLiteException -> 0x0180 }
            boolean r6 = r14.equals(r6)     // Catch:{ SQLiteException -> 0x0180 }
            if (r6 == 0) goto L_0x013c
            long r26 = r13.v()     // Catch:{ SQLiteException -> 0x0180 }
            goto L_0x0141
        L_0x013c:
            r6 = r23
            goto L_0x011d
        L_0x013f:
            r26 = -1
        L_0x0141:
            com.google.android.gms.internal.measurement.n2 r6 = r10.U1()     // Catch:{ SQLiteException -> 0x0180 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ SQLiteException -> 0x0180 }
        L_0x0149:
            boolean r10 = r6.hasNext()     // Catch:{ SQLiteException -> 0x0180 }
            if (r10 == 0) goto L_0x0164
            java.lang.Object r10 = r6.next()     // Catch:{ SQLiteException -> 0x0180 }
            com.google.android.gms.internal.measurement.t1 r10 = (com.google.android.gms.internal.measurement.C0613t1) r10     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.String r13 = r10.r()     // Catch:{ SQLiteException -> 0x0180 }
            boolean r13 = r14.equals(r13)     // Catch:{ SQLiteException -> 0x0180 }
            if (r13 == 0) goto L_0x0149
            long r13 = r10.v()     // Catch:{ SQLiteException -> 0x0180 }
            goto L_0x0166
        L_0x0164:
            r13 = -1
        L_0x0166:
            int r6 = (r26 > r13 ? 1 : (r26 == r13 ? 0 : -1))
            if (r6 != 0) goto L_0x00bc
        L_0x016a:
            r6 = 2
            boolean r10 = r11.isNull(r6)     // Catch:{ SQLiteException -> 0x0180 }
            if (r10 != 0) goto L_0x0183
            int r10 = r11.getInt(r6)     // Catch:{ SQLiteException -> 0x0180 }
            r5.b()     // Catch:{ SQLiteException -> 0x0180 }
            com.google.android.gms.internal.measurement.h2 r6 = r5.f13543b     // Catch:{ SQLiteException -> 0x0180 }
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6     // Catch:{ SQLiteException -> 0x0180 }
            r6.T0(r10)     // Catch:{ SQLiteException -> 0x0180 }
            goto L_0x0183
        L_0x0180:
            r0 = move-exception
            goto L_0x020a
        L_0x0183:
            int r0 = r0.length     // Catch:{ SQLiteException -> 0x0180 }
            int r15 = r15 + r0
            com.google.android.gms.internal.measurement.h2 r0 = r5.e()     // Catch:{ SQLiteException -> 0x0180 }
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.Long r5 = java.lang.Long.valueOf(r16)     // Catch:{ SQLiteException -> 0x0180 }
            android.util.Pair r0 = android.util.Pair.create(r0, r5)     // Catch:{ SQLiteException -> 0x0180 }
            r12.add(r0)     // Catch:{ SQLiteException -> 0x0180 }
        L_0x0196:
            r23 = r12
            goto L_0x01ea
        L_0x0199:
            r0 = move-exception
            b3.Y r5 = r7.a()     // Catch:{ SQLiteException -> 0x0180 }
            b3.W r5 = r5.q()     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.String r6 = "Failed to merge queued bundle. appId"
            b3.X r10 = b3.Y.u(r38)     // Catch:{ SQLiteException -> 0x0180 }
            r5.c(r10, r0, r6)     // Catch:{ SQLiteException -> 0x0180 }
            goto L_0x0196
        L_0x01ac:
            r0 = move-exception
        L_0x01ad:
            r23 = r12
            goto L_0x01c0
        L_0x01b0:
            r23 = r12
            r12 = 0
            r13.write(r5, r12, r6)     // Catch:{ IOException -> 0x01ba }
            r12 = r23
            goto L_0x00a2
        L_0x01ba:
            r0 = move-exception
            goto L_0x01c0
        L_0x01bc:
            r0 = move-exception
            r22 = r6
            goto L_0x01ad
        L_0x01c0:
            java.lang.Object r5 = r10.f2148b     // Catch:{ IOException -> 0x01d2 }
            b3.s0 r5 = (b3.C0389s0) r5     // Catch:{ IOException -> 0x01d2 }
            b3.Y r5 = r5.a()     // Catch:{ IOException -> 0x01d2 }
            b3.W r5 = r5.q()     // Catch:{ IOException -> 0x01d2 }
            java.lang.String r6 = "Failed to ungzip content"
            r5.b(r0, r6)     // Catch:{ IOException -> 0x01d2 }
            throw r0     // Catch:{ IOException -> 0x01d2 }
        L_0x01d2:
            r0 = move-exception
            goto L_0x01d9
        L_0x01d4:
            r0 = move-exception
            r22 = r6
            r23 = r12
        L_0x01d9:
            b3.Y r5 = r7.a()     // Catch:{ SQLiteException -> 0x0180 }
            b3.W r5 = r5.q()     // Catch:{ SQLiteException -> 0x0180 }
            java.lang.String r6 = "Failed to unzip queued bundle. appId"
            b3.X r10 = b3.Y.u(r38)     // Catch:{ SQLiteException -> 0x0180 }
            r5.c(r10, r0, r6)     // Catch:{ SQLiteException -> 0x0180 }
        L_0x01ea:
            boolean r0 = r11.moveToNext()     // Catch:{ SQLiteException -> 0x0180 }
            if (r0 == 0) goto L_0x01fb
            if (r15 <= r4) goto L_0x01f3
            goto L_0x01fb
        L_0x01f3:
            r6 = r22
            r12 = r23
            r5 = 0
            r10 = 1
            goto L_0x007f
        L_0x01fb:
            r11.close()
            goto L_0x0223
        L_0x01ff:
            r14 = r11
            goto L_0x0af6
        L_0x0202:
            r0 = move-exception
            goto L_0x0206
        L_0x0204:
            r0 = move-exception
            goto L_0x0209
        L_0x0206:
            r14 = 0
            goto L_0x0af6
        L_0x0209:
            r11 = 0
        L_0x020a:
            b3.Y r4 = r7.a()     // Catch:{ all -> 0x0076 }
            b3.W r4 = r4.q()     // Catch:{ all -> 0x0076 }
            java.lang.String r5 = "Error querying bundles. appId"
            b3.X r6 = b3.Y.u(r38)     // Catch:{ all -> 0x0076 }
            r4.c(r6, r0, r5)     // Catch:{ all -> 0x0076 }
            java.util.List r0 = java.util.Collections.emptyList()     // Catch:{ all -> 0x0076 }
            if (r11 == 0) goto L_0x0072
            goto L_0x006f
        L_0x0223:
            boolean r0 = r23.isEmpty()
            if (r0 == 0) goto L_0x022b
            goto L_0x0af5
        L_0x022b:
            com.google.android.gms.internal.measurement.l3 r0 = com.google.android.gms.internal.measurement.C0576l3.f13581b
            S3.g r4 = r0.f13582a
            java.lang.Object r4 = r4.f5284a
            com.google.android.gms.internal.measurement.m3 r4 = (com.google.android.gms.internal.measurement.C0581m3) r4
            b3.g r4 = r35.d0()
            b3.G r5 = b3.H.f8174j1
            r6 = 0
            boolean r4 = r4.w(r6, r5)
            b3.D0 r7 = b3.D0.ANALYTICS_STORAGE
            java.lang.String r11 = "_f"
            if (r4 == 0) goto L_0x0593
            S3.g r0 = r0.f13582a
            java.lang.Object r0 = r0.f5284a
            com.google.android.gms.internal.measurement.m3 r0 = (com.google.android.gms.internal.measurement.C0581m3) r0
            b3.g r0 = r35.d0()
            boolean r0 = r0.w(r6, r5)
            if (r0 == 0) goto L_0x0391
            b3.E0 r0 = r8.b(r9)
            boolean r0 = r0.i(r7)
            java.lang.String r4 = "no_data_mode_events"
            if (r0 != 0) goto L_0x0395
            b3.l0 r0 = r35.e0()
            boolean r0 = r0.r(r9)
            if (r0 == 0) goto L_0x0395
            b3.G r0 = b3.H.f8177k1
            java.lang.Object r0 = r0.a(r6)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r5 = ","
            java.lang.String[] r0 = r0.split(r5)
            java.util.List r5 = java.util.Arrays.asList(r0)
            java.util.Iterator r6 = r23.iterator()
        L_0x0280:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x038d
            java.lang.Object r0 = r6.next()
            android.util.Pair r0 = (android.util.Pair) r0
            b3.o r12 = r35.f0()     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.Object r13 = r0.second     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.Long r13 = (java.lang.Long) r13     // Catch:{ SQLiteException -> 0x02d4 }
            long r13 = r13.longValue()     // Catch:{ SQLiteException -> 0x02d4 }
            r12.v(r13)     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.Object r0 = r0.first     // Catch:{ SQLiteException -> 0x02d4 }
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0     // Catch:{ SQLiteException -> 0x02d4 }
            java.util.List r0 = r0.P1()     // Catch:{ SQLiteException -> 0x02d4 }
            java.util.Iterator r12 = r0.iterator()     // Catch:{ SQLiteException -> 0x02d4 }
        L_0x02a7:
            boolean r0 = r12.hasNext()     // Catch:{ SQLiteException -> 0x02d4 }
            if (r0 == 0) goto L_0x037a
            java.lang.Object r0 = r12.next()     // Catch:{ SQLiteException -> 0x02d4 }
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.String r13 = r0.s()     // Catch:{ SQLiteException -> 0x02d4 }
            boolean r13 = r5.contains(r13)     // Catch:{ SQLiteException -> 0x02d4 }
            if (r13 == 0) goto L_0x0376
            java.lang.String r13 = r0.s()     // Catch:{ SQLiteException -> 0x02d4 }
            boolean r13 = r13.equals(r11)     // Catch:{ SQLiteException -> 0x02d4 }
            if (r13 != 0) goto L_0x02da
            java.lang.String r13 = r0.s()     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.String r14 = "_v"
            boolean r13 = r13.equals(r14)     // Catch:{ SQLiteException -> 0x02d4 }
            if (r13 == 0) goto L_0x02f4
            goto L_0x02da
        L_0x02d4:
            r17 = r5
        L_0x02d6:
            r24 = -1
            goto L_0x037e
        L_0x02da:
            com.google.android.gms.internal.measurement.g2 r0 = r0.i()     // Catch:{ SQLiteException -> 0x02d4 }
            com.google.android.gms.internal.measurement.b1 r0 = (com.google.android.gms.internal.measurement.C0524b1) r0     // Catch:{ SQLiteException -> 0x02d4 }
            r35.i0()     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.String r13 = "_dac"
            r14 = 1
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch:{ SQLiteException -> 0x02d4 }
            b3.C0342c0.s(r0, r13, r14)     // Catch:{ SQLiteException -> 0x02d4 }
            com.google.android.gms.internal.measurement.h2 r0 = r0.e()     // Catch:{ SQLiteException -> 0x02d4 }
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0     // Catch:{ SQLiteException -> 0x02d4 }
        L_0x02f4:
            b3.o r13 = r35.f0()     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.Object r14 = r13.f2148b
            b3.s0 r14 = (b3.C0389s0) r14
            r13.m()     // Catch:{ SQLiteException -> 0x02d4 }
            r13.n()     // Catch:{ SQLiteException -> 0x02d4 }
            I2.D.d(r38)     // Catch:{ SQLiteException -> 0x02d4 }
            b3.Y r15 = r14.a()     // Catch:{ SQLiteException -> 0x02d4 }
            b3.W r15 = r15.t()     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.String r10 = "Caching events in NO_DATA mode"
            r15.b(r0, r10)     // Catch:{ SQLiteException -> 0x02d4 }
            android.content.ContentValues r10 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x02d4 }
            r10.<init>()     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.String r15 = "app_id"
            r10.put(r15, r9)     // Catch:{ SQLiteException -> 0x02d4 }
            java.lang.String r15 = "name"
            r17 = r5
            java.lang.String r5 = r0.s()     // Catch:{ SQLiteException -> 0x02d6 }
            r10.put(r15, r5)     // Catch:{ SQLiteException -> 0x02d6 }
            byte[] r5 = r0.a()     // Catch:{ SQLiteException -> 0x02d6 }
            r10.put(r3, r5)     // Catch:{ SQLiteException -> 0x02d6 }
            java.lang.String r5 = "timestamp_millis"
            long r22 = r0.u()     // Catch:{ SQLiteException -> 0x02d6 }
            java.lang.Long r0 = java.lang.Long.valueOf(r22)     // Catch:{ SQLiteException -> 0x02d6 }
            r10.put(r5, r0)     // Catch:{ SQLiteException -> 0x02d6 }
            android.database.sqlite.SQLiteDatabase r0 = r13.d0()     // Catch:{ SQLiteException -> 0x0361 }
            r5 = 0
            long r22 = r0.insert(r4, r5, r10)     // Catch:{ SQLiteException -> 0x0361 }
            r24 = -1
            int r0 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r0 != 0) goto L_0x035b
            b3.Y r0 = r14.a()     // Catch:{ SQLiteException -> 0x035f }
            b3.W r0 = r0.q()     // Catch:{ SQLiteException -> 0x035f }
            java.lang.String r5 = "Failed to insert NO_DATA mode event (got -1). appId"
            b3.X r10 = b3.Y.u(r38)     // Catch:{ SQLiteException -> 0x035f }
            r0.b(r10, r5)     // Catch:{ SQLiteException -> 0x035f }
        L_0x035b:
            r5 = r17
            goto L_0x02a7
        L_0x035f:
            r0 = move-exception
            goto L_0x0364
        L_0x0361:
            r0 = move-exception
            r24 = -1
        L_0x0364:
            b3.Y r5 = r14.a()     // Catch:{ SQLiteException -> 0x037e }
            b3.W r5 = r5.q()     // Catch:{ SQLiteException -> 0x037e }
            java.lang.String r10 = "Error storing NO_DATA mode event. appId"
            b3.X r13 = b3.Y.u(r38)     // Catch:{ SQLiteException -> 0x037e }
            r5.c(r13, r0, r10)     // Catch:{ SQLiteException -> 0x037e }
            goto L_0x035b
        L_0x0376:
            r24 = -1
            goto L_0x02a7
        L_0x037a:
            r24 = -1
            goto L_0x0280
        L_0x037e:
            b3.Y r0 = r35.a()
            java.lang.String r5 = "Failed handling NO_DATA mode bundles. appId"
            b3.W r0 = r0.f8425l
            r0.b(r9, r5)
            r5 = r17
            goto L_0x0280
        L_0x038d:
            java.util.List r23 = java.util.Collections.emptyList()
        L_0x0391:
            r22 = r11
            goto L_0x058a
        L_0x0395:
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = r23.size()
            r5.<init>(r0)
            b3.o r0 = r35.f0()
            java.lang.Object r6 = r0.f2148b
            b3.s0 r6 = (b3.C0389s0) r6
            I2.D.d(r38)
            r0.m()
            r0.n()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.String r12 = " NO_DATA mode events. appId"
            java.lang.String r13 = "Pruned "
            android.database.sqlite.SQLiteDatabase r14 = r0.d0()     // Catch:{ SQLiteException -> 0x047b, all -> 0x045f }
            M2.a r0 = r6.e()     // Catch:{ SQLiteException -> 0x047b, all -> 0x045f }
            r0.getClass()     // Catch:{ SQLiteException -> 0x047b, all -> 0x045f }
            long r33 = java.lang.System.currentTimeMillis()     // Catch:{ SQLiteException -> 0x047b, all -> 0x045f }
            java.lang.String r25 = "no_data_mode_events"
            java.lang.String[] r26 = new java.lang.String[]{r3}     // Catch:{ SQLiteException -> 0x047b, all -> 0x045f }
            java.lang.String r27 = "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)"
            java.lang.String r0 = java.lang.String.valueOf(r33)     // Catch:{ SQLiteException -> 0x047b, all -> 0x045f }
            java.lang.String[] r28 = new java.lang.String[]{r9, r0}     // Catch:{ SQLiteException -> 0x047b, all -> 0x045f }
            java.lang.String r31 = "rowid"
            r29 = 0
            r30 = 0
            r32 = 0
            r24 = r14
            android.database.Cursor r3 = r24.query(r25, r26, r27, r28, r29, r30, r31, r32)     // Catch:{ SQLiteException -> 0x047b, all -> 0x045f }
            boolean r0 = r3.moveToFirst()     // Catch:{ SQLiteException -> 0x046a }
            if (r0 == 0) goto L_0x046e
        L_0x03eb:
            r15 = 0
            byte[] r0 = r3.getBlob(r15)     // Catch:{ q2 -> 0x040b }
            com.google.android.gms.internal.measurement.b1 r15 = com.google.android.gms.internal.measurement.C0529c1.z()     // Catch:{ q2 -> 0x040b }
            com.google.android.gms.internal.measurement.g2 r0 = b3.C0342c0.Z(r15, r0)     // Catch:{ q2 -> 0x040b }
            com.google.android.gms.internal.measurement.b1 r0 = (com.google.android.gms.internal.measurement.C0524b1) r0     // Catch:{ q2 -> 0x040b }
            com.google.android.gms.internal.measurement.h2 r0 = r0.e()     // Catch:{ q2 -> 0x040b }
            com.google.android.gms.internal.measurement.c1 r0 = (com.google.android.gms.internal.measurement.C0529c1) r0     // Catch:{ q2 -> 0x040b }
            r10.add(r0)     // Catch:{ q2 -> 0x040b }
            r17 = r10
            r22 = r11
            goto L_0x041f
        L_0x0408:
            r0 = move-exception
            goto L_0x0478
        L_0x040b:
            r0 = move-exception
            b3.Y r15 = r6.a()     // Catch:{ SQLiteException -> 0x046a }
            b3.W r15 = r15.f8425l     // Catch:{ SQLiteException -> 0x046a }
            r17 = r10
            java.lang.String r10 = "Failed to parse stored NO_DATA mode event, appId"
            r22 = r11
            b3.X r11 = b3.Y.u(r38)     // Catch:{ SQLiteException -> 0x0463 }
            r15.c(r11, r0, r10)     // Catch:{ SQLiteException -> 0x0463 }
        L_0x041f:
            boolean r0 = r3.moveToNext()     // Catch:{ SQLiteException -> 0x0463 }
            if (r0 != 0) goto L_0x0465
            r3.close()     // Catch:{ SQLiteException -> 0x0463 }
            java.lang.String r0 = "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)"
            java.lang.String r3 = java.lang.String.valueOf(r33)     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            java.lang.String[] r3 = new java.lang.String[]{r9, r3}     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            int r0 = r14.delete(r4, r0, r3)     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            b3.Y r3 = r6.a()     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            b3.W r3 = r3.t()     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            java.lang.String r4 = java.lang.String.valueOf(r0)     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            int r4 = r4.length()     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            r10 = 34
            int r4 = r4 + r10
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            r10.<init>(r4)     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            r10.append(r13)     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            r10.append(r12)     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            java.lang.String r0 = r10.toString()     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            r3.b(r9, r0)     // Catch:{ SQLiteException -> 0x0461, all -> 0x045f }
            goto L_0x0475
        L_0x045f:
            r0 = move-exception
            goto L_0x047f
        L_0x0461:
            r0 = move-exception
            goto L_0x0482
        L_0x0463:
            r0 = move-exception
            goto L_0x0483
        L_0x0465:
            r10 = r17
            r11 = r22
            goto L_0x03eb
        L_0x046a:
            r0 = move-exception
            r22 = r11
            goto L_0x0483
        L_0x046e:
            r17 = r10
            r22 = r11
            r3.close()
        L_0x0475:
            r10 = r17
            goto L_0x049d
        L_0x0478:
            r14 = r3
            goto L_0x0584
        L_0x047b:
            r0 = move-exception
            r22 = r11
            goto L_0x0482
        L_0x047f:
            r14 = 0
            goto L_0x0584
        L_0x0482:
            r3 = 0
        L_0x0483:
            b3.Y r4 = r6.a()     // Catch:{ all -> 0x0408 }
            b3.W r4 = r4.q()     // Catch:{ all -> 0x0408 }
            java.lang.String r6 = "Error flushing NO_DATA mode events. appId"
            b3.X r10 = b3.Y.u(r38)     // Catch:{ all -> 0x0408 }
            r4.c(r10, r0, r6)     // Catch:{ all -> 0x0408 }
            java.util.List r10 = java.util.Collections.emptyList()     // Catch:{ all -> 0x0408 }
            if (r3 == 0) goto L_0x049d
            r3.close()
        L_0x049d:
            java.util.Iterator r0 = r23.iterator()
            r3 = 1
        L_0x04a2:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0581
            java.lang.Object r4 = r0.next()
            android.util.Pair r4 = (android.util.Pair) r4
            java.lang.Object r6 = r4.first
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6
            com.google.android.gms.internal.measurement.g2 r6 = r6.i()
            com.google.android.gms.internal.measurement.j1 r6 = (com.google.android.gms.internal.measurement.C0564j1) r6
            if (r3 == 0) goto L_0x04e3
            boolean r11 = r10.isEmpty()
            if (r11 != 0) goto L_0x04e3
            java.util.List r3 = r6.X()
            r6.b()
            com.google.android.gms.internal.measurement.h2 r11 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r11 = (com.google.android.gms.internal.measurement.C0569k1) r11
            r11.a0()
            r6.b()
            com.google.android.gms.internal.measurement.h2 r11 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r11 = (com.google.android.gms.internal.measurement.C0569k1) r11
            r11.Z(r10)
            r6.b()
            com.google.android.gms.internal.measurement.h2 r11 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r11 = (com.google.android.gms.internal.measurement.C0569k1) r11
            r11.Z(r3)
            r3 = 0
        L_0x04e3:
            com.google.android.gms.internal.measurement.V0 r11 = com.google.android.gms.internal.measurement.Y0.q()
            b3.l0 r12 = r35.e0()
            com.google.android.gms.internal.measurement.B0 r12 = r12.H(r9)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            if (r12 != 0) goto L_0x04fe
        L_0x04f6:
            r23 = r0
            r17 = r3
            r25 = r10
            goto L_0x0562
        L_0x04fe:
            java.util.List r12 = r12.p()
            java.util.Iterator r12 = r12.iterator()
        L_0x0506:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L_0x04f6
            java.lang.Object r14 = r12.next()
            com.google.android.gms.internal.measurement.y0 r14 = (com.google.android.gms.internal.measurement.C0637y0) r14
            com.google.android.gms.internal.measurement.W0 r15 = com.google.android.gms.internal.measurement.X0.p()
            int r17 = r14.p()
            r23 = r0
            int r0 = r17 + -1
            r17 = r3
            r3 = 1
            if (r0 == r3) goto L_0x0539
            r3 = 2
            if (r0 == r3) goto L_0x0534
            r3 = 4
            r25 = r10
            r10 = 3
            if (r0 == r10) goto L_0x0532
            if (r0 == r3) goto L_0x0530
            r0 = 1
            goto L_0x053d
        L_0x0530:
            r0 = 5
            goto L_0x053d
        L_0x0532:
            r0 = 4
            goto L_0x053d
        L_0x0534:
            r25 = r10
            r10 = 3
            r0 = 3
            goto L_0x053d
        L_0x0539:
            r25 = r10
            r10 = 3
            r0 = 2
        L_0x053d:
            r15.h(r0)
            int r0 = r14.r()
            int r0 = r0 + -1
            r3 = 1
            if (r0 == r3) goto L_0x054e
            r3 = 2
            if (r0 == r3) goto L_0x054f
            r10 = 1
            goto L_0x054f
        L_0x054e:
            r10 = 2
        L_0x054f:
            r15.i(r10)
            com.google.android.gms.internal.measurement.h2 r0 = r15.e()
            com.google.android.gms.internal.measurement.X0 r0 = (com.google.android.gms.internal.measurement.X0) r0
            r13.add(r0)
            r3 = r17
            r0 = r23
            r10 = r25
            goto L_0x0506
        L_0x0562:
            r11.h(r13)
            r6.H(r11)
            com.google.android.gms.internal.measurement.h2 r0 = r6.e()
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            java.lang.Object r3 = r4.second
            java.lang.Long r3 = (java.lang.Long) r3
            android.util.Pair r0 = android.util.Pair.create(r0, r3)
            r5.add(r0)
            r3 = r17
            r0 = r23
            r10 = r25
            goto L_0x04a2
        L_0x0581:
            r23 = r5
            goto L_0x058a
        L_0x0584:
            if (r14 == 0) goto L_0x0589
            r14.close()
        L_0x0589:
            throw r0
        L_0x058a:
            boolean r0 = r23.isEmpty()
            if (r0 != 0) goto L_0x0af5
        L_0x0590:
            r0 = r23
            goto L_0x0596
        L_0x0593:
            r22 = r11
            goto L_0x0590
        L_0x0596:
            b3.E0 r3 = r8.b(r9)
            b3.D0 r4 = b3.D0.AD_STORAGE
            boolean r3 = r3.i(r4)
            if (r3 == 0) goto L_0x05f8
            java.util.Iterator r3 = r0.iterator()
        L_0x05a6:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x05c5
            java.lang.Object r5 = r3.next()
            android.util.Pair r5 = (android.util.Pair) r5
            java.lang.Object r5 = r5.first
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5
            java.lang.String r6 = r5.v()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x05a6
            java.lang.String r3 = r5.v()
            goto L_0x05c6
        L_0x05c5:
            r3 = 0
        L_0x05c6:
            if (r3 == 0) goto L_0x05f8
            r6 = 0
        L_0x05c9:
            int r5 = r0.size()
            if (r6 >= r5) goto L_0x05f8
            java.lang.Object r5 = r0.get(r6)
            android.util.Pair r5 = (android.util.Pair) r5
            java.lang.Object r5 = r5.first
            com.google.android.gms.internal.measurement.k1 r5 = (com.google.android.gms.internal.measurement.C0569k1) r5
            java.lang.String r10 = r5.v()
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L_0x05e5
        L_0x05e3:
            r5 = 0
            goto L_0x05f5
        L_0x05e5:
            java.lang.String r5 = r5.v()
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L_0x05e3
            r5 = 0
            java.util.List r0 = r0.subList(r5, r6)
            goto L_0x05f9
        L_0x05f5:
            int r6 = r6 + 1
            goto L_0x05c9
        L_0x05f8:
            r5 = 0
        L_0x05f9:
            com.google.android.gms.internal.measurement.h1 r3 = com.google.android.gms.internal.measurement.C0559i1.w()
            int r6 = r0.size()
            java.util.ArrayList r10 = new java.util.ArrayList
            int r11 = r0.size()
            r10.<init>(r11)
            b3.g r11 = r35.d0()
            boolean r11 = r11.n(r9)
            if (r11 == 0) goto L_0x0620
            b3.E0 r11 = r8.b(r9)
            boolean r11 = r11.i(r4)
            if (r11 == 0) goto L_0x0620
            r11 = 1
            goto L_0x0621
        L_0x0620:
            r11 = 0
        L_0x0621:
            b3.E0 r12 = r8.b(r9)
            boolean r4 = r12.i(r4)
            b3.E0 r12 = r8.b(r9)
            boolean r7 = r12.i(r7)
            com.google.android.gms.internal.measurement.V3 r12 = com.google.android.gms.internal.measurement.V3.f13372b
            S3.g r12 = r12.f13373a
            java.lang.Object r12 = r12.f5284a
            com.google.android.gms.internal.measurement.W3 r12 = (com.google.android.gms.internal.measurement.W3) r12
            b3.g r12 = r35.d0()
            b3.G r13 = b3.H.f8125N0
            boolean r12 = r12.w(r9, r13)
            b3.H1 r13 = r8.j
            b3.G1 r14 = r13.n(r9)
            r15 = 0
        L_0x064a:
            b3.s0 r5 = r8.f8246l
            if (r15 >= r6) goto L_0x07fc
            java.lang.Object r17 = r0.get(r15)
            r23 = r6
            r6 = r17
            android.util.Pair r6 = (android.util.Pair) r6
            java.lang.Object r6 = r6.first
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6
            com.google.android.gms.internal.measurement.g2 r6 = r6.i()
            com.google.android.gms.internal.measurement.j1 r6 = (com.google.android.gms.internal.measurement.C0564j1) r6
            java.lang.Object r17 = r0.get(r15)
            r24 = r0
            r0 = r17
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            r10.add(r0)
            b3.g r0 = r35.d0()
            r0.r()
            r6.t()
            r6.b()
            com.google.android.gms.internal.measurement.h2 r0 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            r0.f0(r1)
            r5.getClass()
            r6.L()
            if (r11 != 0) goto L_0x0699
            r6.b()
            com.google.android.gms.internal.measurement.h2 r0 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            r0.S0()
        L_0x0699:
            if (r4 != 0) goto L_0x06af
            r6.b()
            com.google.android.gms.internal.measurement.h2 r0 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            r0.z1()
            r6.b()
            com.google.android.gms.internal.measurement.h2 r0 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            r0.B1()
        L_0x06af:
            if (r7 != 0) goto L_0x06bb
            r6.b()
            com.google.android.gms.internal.measurement.h2 r0 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            r0.D1()
        L_0x06bb:
            r8.v(r6, r9)
            if (r12 != 0) goto L_0x06ca
            r6.b()
            com.google.android.gms.internal.measurement.h2 r0 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            r0.Z0()
        L_0x06ca:
            if (r7 != 0) goto L_0x06d6
            r6.b()
            com.google.android.gms.internal.measurement.h2 r0 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            r0.L1()
        L_0x06d6:
            com.google.android.gms.internal.measurement.h2 r0 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            java.lang.String r0 = r0.v()
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 != 0) goto L_0x06f9
            java.lang.String r5 = "00000000-0000-0000-0000-000000000000"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L_0x06ed
            goto L_0x06f9
        L_0x06ed:
            r26 = r4
            r27 = r7
            r29 = r11
            r28 = r12
            r2 = r22
            goto L_0x07a7
        L_0x06f9:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r5 = r6.X()
            r0.<init>(r5)
            java.util.Iterator r5 = r0.iterator()
            r26 = r4
            r27 = r7
            r4 = 0
            r7 = 0
            r17 = 0
            r25 = 0
        L_0x0710:
            boolean r28 = r5.hasNext()
            if (r28 == 0) goto L_0x0781
            java.lang.Object r28 = r5.next()
            r29 = r11
            r11 = r28
            com.google.android.gms.internal.measurement.c1 r11 = (com.google.android.gms.internal.measurement.C0529c1) r11
            r28 = r12
            java.lang.String r12 = r11.s()
            java.lang.String r1 = "_fx"
            boolean r1 = r1.equals(r12)
            if (r1 == 0) goto L_0x073c
            r5.remove()
            r1 = r36
            r12 = r28
            r11 = r29
            r17 = 1
            r25 = 1
            goto L_0x0710
        L_0x073c:
            java.lang.String r1 = r11.s()
            r2 = r22
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x077a
            r35.i0()
            java.lang.String r1 = "_pfo"
            com.google.android.gms.internal.measurement.f1 r1 = b3.C0342c0.u(r11, r1)
            if (r1 == 0) goto L_0x075c
            long r30 = r1.u()
            java.lang.Long r1 = java.lang.Long.valueOf(r30)
            r4 = r1
        L_0x075c:
            r35.i0()
            java.lang.String r1 = "_uwa"
            com.google.android.gms.internal.measurement.f1 r1 = b3.C0342c0.u(r11, r1)
            if (r1 == 0) goto L_0x076f
            long r11 = r1.u()
            java.lang.Long r7 = java.lang.Long.valueOf(r11)
        L_0x076f:
            r22 = r2
            r12 = r28
            r11 = r29
            r25 = 1
        L_0x0777:
            r1 = r36
            goto L_0x0710
        L_0x077a:
            r22 = r2
            r12 = r28
            r11 = r29
            goto L_0x0777
        L_0x0781:
            r29 = r11
            r28 = r12
            r2 = r22
            if (r17 == 0) goto L_0x079d
            r6.b()
            com.google.android.gms.internal.measurement.h2 r1 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1
            r1.a0()
            r6.b()
            com.google.android.gms.internal.measurement.h2 r1 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1
            r1.Z(r0)
        L_0x079d:
            if (r25 == 0) goto L_0x07a7
            java.lang.String r0 = r6.o()
            r1 = 1
            r8.u(r0, r1, r4, r7)
        L_0x07a7:
            int r0 = r6.Y()
            if (r0 != 0) goto L_0x07ae
            goto L_0x07e8
        L_0x07ae:
            b3.g r0 = r35.d0()
            b3.G r1 = b3.H.f8105D0
            boolean r0 = r0.w(r9, r1)
            if (r0 == 0) goto L_0x07cf
            com.google.android.gms.internal.measurement.h2 r0 = r6.e()
            com.google.android.gms.internal.measurement.k1 r0 = (com.google.android.gms.internal.measurement.C0569k1) r0
            byte[] r0 = r0.a()
            b3.c0 r1 = r35.i0()
            long r0 = r1.X(r0)
            r6.S(r0)
        L_0x07cf:
            com.google.android.gms.internal.measurement.r1 r0 = r14.b()
            if (r0 == 0) goto L_0x07d8
            r6.E(r0)
        L_0x07d8:
            r3.b()
            com.google.android.gms.internal.measurement.h2 r0 = r3.f13543b
            com.google.android.gms.internal.measurement.i1 r0 = (com.google.android.gms.internal.measurement.C0559i1) r0
            com.google.android.gms.internal.measurement.h2 r1 = r6.e()
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1
            r0.z(r1)
        L_0x07e8:
            int r15 = r15 + 1
            r22 = r2
            r6 = r23
            r0 = r24
            r4 = r26
            r7 = r27
            r12 = r28
            r11 = r29
            r1 = r36
            goto L_0x064a
        L_0x07fc:
            com.google.android.gms.internal.measurement.h2 r0 = r3.f13543b
            com.google.android.gms.internal.measurement.i1 r0 = (com.google.android.gms.internal.measurement.C0559i1) r0
            int r0 = r0.q()
            if (r0 != 0) goto L_0x081a
            r8.p(r10)
            java.util.List r7 = java.util.Collections.emptyList()
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 0
            r2 = 0
            r5 = 0
            r1 = r35
            r6 = r38
            r1.x(r2, r3, r4, r5, r6, r7)
            return
        L_0x081a:
            com.google.android.gms.internal.measurement.h2 r0 = r3.e()
            com.google.android.gms.internal.measurement.i1 r0 = (com.google.android.gms.internal.measurement.C0559i1) r0
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            b3.X0 r1 = r14.f8096c
            b3.X0 r2 = b3.X0.SGTM_CLIENT
            if (r1 != r2) goto L_0x082d
            r2 = 1
            goto L_0x082e
        L_0x082d:
            r2 = 0
        L_0x082e:
            b3.X0 r4 = b3.X0.SGTM
            if (r1 == r4) goto L_0x083b
            if (r2 == 0) goto L_0x0836
            r2 = 1
            goto L_0x083b
        L_0x0836:
            r3 = r36
            r12 = 0
            goto L_0x0aa1
        L_0x083b:
            com.google.android.gms.internal.measurement.h2 r0 = r3.e()
            com.google.android.gms.internal.measurement.i1 r0 = (com.google.android.gms.internal.measurement.C0559i1) r0
            java.util.List r0 = r0.p()
            java.util.Iterator r0 = r0.iterator()
        L_0x0849:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0864
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.k1 r1 = (com.google.android.gms.internal.measurement.C0569k1) r1
            boolean r1 = r1.N()
            if (r1 == 0) goto L_0x0849
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            goto L_0x0865
        L_0x0864:
            r0 = 0
        L_0x0865:
            com.google.android.gms.internal.measurement.h2 r1 = r3.e()
            com.google.android.gms.internal.measurement.i1 r1 = (com.google.android.gms.internal.measurement.C0559i1) r1
            b3.p0 r4 = r35.c()
            r4.m()
            r35.k0()
            com.google.android.gms.internal.measurement.h1 r4 = com.google.android.gms.internal.measurement.C0559i1.x(r1)
            boolean r6 = android.text.TextUtils.isEmpty(r0)
            if (r6 != 0) goto L_0x0889
            r4.b()
            com.google.android.gms.internal.measurement.h2 r6 = r4.f13543b
            com.google.android.gms.internal.measurement.i1 r6 = (com.google.android.gms.internal.measurement.C0559i1) r6
            r6.C(r0)
        L_0x0889:
            b3.l0 r6 = r35.e0()
            java.lang.String r6 = r6.z(r9)
            boolean r11 = android.text.TextUtils.isEmpty(r6)
            if (r11 != 0) goto L_0x089a
            r4.i(r6)
        L_0x089a:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r1 = r1.p()
            java.util.Iterator r1 = r1.iterator()
        L_0x08a7:
            boolean r11 = r1.hasNext()
            if (r11 == 0) goto L_0x08cb
            java.lang.Object r11 = r1.next()
            com.google.android.gms.internal.measurement.k1 r11 = (com.google.android.gms.internal.measurement.C0569k1) r11
            com.google.android.gms.internal.measurement.j1 r11 = com.google.android.gms.internal.measurement.C0569k1.V(r11)
            r11.b()
            com.google.android.gms.internal.measurement.h2 r12 = r11.f13543b
            com.google.android.gms.internal.measurement.k1 r12 = (com.google.android.gms.internal.measurement.C0569k1) r12
            r12.S0()
            com.google.android.gms.internal.measurement.h2 r11 = r11.e()
            com.google.android.gms.internal.measurement.k1 r11 = (com.google.android.gms.internal.measurement.C0569k1) r11
            r6.add(r11)
            goto L_0x08a7
        L_0x08cb:
            r4.b()
            com.google.android.gms.internal.measurement.h2 r1 = r4.f13543b
            com.google.android.gms.internal.measurement.i1 r1 = (com.google.android.gms.internal.measurement.C0559i1) r1
            r1.B()
            r4.b()
            com.google.android.gms.internal.measurement.h2 r1 = r4.f13543b
            com.google.android.gms.internal.measurement.i1 r1 = (com.google.android.gms.internal.measurement.C0559i1) r1
            r1.A(r6)
            b3.Y r1 = r35.a()
            b3.W r1 = r1.t()
            boolean r6 = android.text.TextUtils.isEmpty(r0)
            if (r6 == 0) goto L_0x08f0
            java.lang.String r6 = "null"
            goto L_0x08f4
        L_0x08f0:
            java.lang.String r6 = r4.h()
        L_0x08f4:
            java.lang.String r11 = "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: "
            r1.b(r6, r11)
            com.google.android.gms.internal.measurement.h2 r1 = r4.e()
            com.google.android.gms.internal.measurement.i1 r1 = (com.google.android.gms.internal.measurement.C0559i1) r1
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 != 0) goto L_0x0a07
            com.google.android.gms.internal.measurement.h2 r3 = r3.e()
            com.google.android.gms.internal.measurement.i1 r3 = (com.google.android.gms.internal.measurement.C0559i1) r3
            b3.p0 r4 = r35.c()
            r4.m()
            r35.k0()
            com.google.android.gms.internal.measurement.h1 r4 = com.google.android.gms.internal.measurement.C0559i1.w()
            b3.Y r6 = r35.a()
            b3.W r6 = r6.t()
            java.lang.String r11 = "[sgtm] Processing Google Signal, sgtmJoinId:"
            r6.b(r0, r11)
            r4.b()
            com.google.android.gms.internal.measurement.h2 r6 = r4.f13543b
            com.google.android.gms.internal.measurement.i1 r6 = (com.google.android.gms.internal.measurement.C0559i1) r6
            r6.C(r0)
            java.util.List r0 = r3.p()
            java.util.Iterator r0 = r0.iterator()
        L_0x0938:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0975
            java.lang.Object r3 = r0.next()
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3
            com.google.android.gms.internal.measurement.j1 r6 = com.google.android.gms.internal.measurement.C0569k1.U()
            java.lang.String r11 = r3.O()
            r6.b()
            com.google.android.gms.internal.measurement.h2 r12 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r12 = (com.google.android.gms.internal.measurement.C0569k1) r12
            r12.R0(r11)
            int r3 = r3.K0()
            r6.b()
            com.google.android.gms.internal.measurement.h2 r11 = r6.f13543b
            com.google.android.gms.internal.measurement.k1 r11 = (com.google.android.gms.internal.measurement.C0569k1) r11
            r11.j1(r3)
            r4.b()
            com.google.android.gms.internal.measurement.h2 r3 = r4.f13543b
            com.google.android.gms.internal.measurement.i1 r3 = (com.google.android.gms.internal.measurement.C0559i1) r3
            com.google.android.gms.internal.measurement.h2 r6 = r6.e()
            com.google.android.gms.internal.measurement.k1 r6 = (com.google.android.gms.internal.measurement.C0569k1) r6
            r3.z(r6)
            goto L_0x0938
        L_0x0975:
            com.google.android.gms.internal.measurement.h2 r0 = r4.e()
            com.google.android.gms.internal.measurement.i1 r0 = (com.google.android.gms.internal.measurement.C0559i1) r0
            b3.K1 r3 = r13.f8030c
            b3.l0 r3 = r3.e0()
            java.lang.String r3 = r3.z(r9)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            b3.X0 r6 = b3.X0.GOOGLE_SIGNAL
            b3.X0 r11 = b3.X0.GOOGLE_SIGNAL_PENDING
            if (r4 != 0) goto L_0x09e8
            b3.G r4 = b3.H.f8192s
            r12 = 0
            java.lang.Object r4 = r4.a(r12)
            java.lang.String r4 = (java.lang.String) r4
            android.net.Uri r4 = android.net.Uri.parse(r4)
            android.net.Uri$Builder r12 = r4.buildUpon()
            java.lang.String r4 = r4.getAuthority()
            java.lang.String r13 = java.lang.String.valueOf(r3)
            int r13 = r13.length()
            java.lang.String r15 = java.lang.String.valueOf(r4)
            r17 = 1
            int r13 = r13 + 1
            int r15 = r15.length()
            r17 = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r13 = r13 + r15
            r5.<init>(r13)
            r5.append(r3)
            java.lang.String r3 = "."
            r5.append(r3)
            r5.append(r4)
            java.lang.String r3 = r5.toString()
            r12.authority(r3)
            b3.G1 r3 = new b3.G1
            android.net.Uri r4 = r12.build()
            java.lang.String r4 = r4.toString()
            if (r2 == 0) goto L_0x09df
            r6 = r11
        L_0x09df:
            java.util.Map r5 = java.util.Collections.emptyMap()
            r12 = 0
            r3.<init>(r4, r5, r6, r12)
            goto L_0x09ff
        L_0x09e8:
            r17 = r5
            r12 = 0
            b3.G1 r3 = new b3.G1
            b3.G r4 = b3.H.f8192s
            java.lang.Object r4 = r4.a(r12)
            java.lang.String r4 = (java.lang.String) r4
            if (r2 == 0) goto L_0x09f8
            r6 = r11
        L_0x09f8:
            java.util.Map r5 = java.util.Collections.emptyMap()
            r3.<init>(r4, r5, r6, r12)
        L_0x09ff:
            android.util.Pair r0 = android.util.Pair.create(r0, r3)
            r7.add(r0)
            goto L_0x0a0a
        L_0x0a07:
            r17 = r5
            r12 = 0
        L_0x0a0a:
            if (r2 == 0) goto L_0x0a9e
            com.google.android.gms.internal.measurement.g2 r0 = r1.i()
            com.google.android.gms.internal.measurement.h1 r0 = (com.google.android.gms.internal.measurement.C0554h1) r0
            r5 = 0
        L_0x0a13:
            int r2 = r1.q()
            if (r5 >= r2) goto L_0x0a3e
            com.google.android.gms.internal.measurement.k1 r2 = r1.r(r5)
            com.google.android.gms.internal.measurement.g2 r2 = r2.i()
            com.google.android.gms.internal.measurement.j1 r2 = (com.google.android.gms.internal.measurement.C0564j1) r2
            r2.e0()
            r3 = r36
            r2.F(r3)
            r0.b()
            com.google.android.gms.internal.measurement.h2 r6 = r0.f13543b
            com.google.android.gms.internal.measurement.i1 r6 = (com.google.android.gms.internal.measurement.C0559i1) r6
            com.google.android.gms.internal.measurement.h2 r2 = r2.e()
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2
            r6.y(r5, r2)
            int r5 = r5 + 1
            goto L_0x0a13
        L_0x0a3e:
            com.google.android.gms.internal.measurement.h2 r0 = r0.e()
            com.google.android.gms.internal.measurement.i1 r0 = (com.google.android.gms.internal.measurement.C0559i1) r0
            android.util.Pair r0 = android.util.Pair.create(r0, r14)
            r7.add(r0)
            r8.p(r10)
            r2 = 0
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 0
            r5 = 0
            r1 = r35
            r0 = r17
            r6 = r38
            r1.x(r2, r3, r4, r5, r6, r7)
            java.lang.String r1 = r14.a()
            boolean r1 = r8.s(r9, r1)
            if (r1 == 0) goto L_0x0af5
            b3.Y r1 = r35.a()
            b3.W r1 = r1.t()
            java.lang.String r2 = "[sgtm] Sending sgtm batches available notification to app"
            r1.b(r9, r2)
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.String r2 = "com.google.android.gms.measurement.BATCHES_AVAILABLE"
            r1.setAction(r2)
            r1.setPackage(r9)
            android.content.Context r0 = r0.d()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 >= r3) goto L_0x0a8e
            r0.sendBroadcast(r1)
            goto L_0x0a9d
        L_0x0a8e:
            android.app.BroadcastOptions r2 = android.app.BroadcastOptions.makeBasic()
            android.app.BroadcastOptions r2 = r2.setShareIdentityEnabled(true)
            android.os.Bundle r2 = r2.toBundle()
            r0.sendBroadcast(r1, (java.lang.String) null, r2)
        L_0x0a9d:
            return
        L_0x0a9e:
            r3 = r36
            r0 = r1
        L_0x0aa1:
            b3.c0 r1 = r8.f8237b
            S(r1)
            boolean r2 = r1.G()
            if (r2 == 0) goto L_0x0af5
            b3.Y r2 = r35.a()
            java.lang.String r2 = r2.w()
            r5 = 2
            boolean r2 = android.util.Log.isLoggable(r2, r5)
            if (r2 == 0) goto L_0x0ac4
            b3.c0 r2 = r35.i0()
            java.lang.String r2 = r2.P(r0)
            r12 = r2
        L_0x0ac4:
            r35.i0()
            byte[] r2 = r0.a()
            r8.p(r10)
            b3.p1 r5 = r8.f8244i
            b3.g0 r5 = r5.j
            r5.b(r3)
            b3.Y r3 = r35.a()
            b3.W r3 = r3.t()
            int r2 = r2.length
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r4 = "Uploading data. app, uncompressed size, data"
            r3.d(r4, r9, r2, r12)
            r2 = 1
            r8.f8255u = r2
            S(r1)
            C.c r2 = new C.c
            r2.<init>((b3.K1) r8, (java.lang.String) r9, (java.util.ArrayList) r7)
            r1.L(r9, r14, r0, r2)
        L_0x0af5:
            return
        L_0x0af6:
            if (r14 == 0) goto L_0x0afb
            r14.close()
        L_0x0afb:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.r(long, java.lang.String):void");
    }

    public final boolean s(String str, String str2) {
        C0377o oVar = this.f8238c;
        S(oVar);
        C0345d0 q02 = oVar.q0(str);
        HashMap hashMap = this.f8230E;
        if (q02 == null || !j0().N(str, q02.C())) {
            J1 j12 = (J1) hashMap.get(str2);
            if (j12 == null) {
                return true;
            }
            j12.f8219a.e().getClass();
            if (System.currentTimeMillis() >= j12.f8221c) {
                return true;
            }
            return false;
        }
        hashMap.remove(str2);
        return true;
    }

    public final void t(String str) {
        L1 l12;
        c().m();
        k0();
        this.f8256v = true;
        try {
            C0389s0 s0Var = this.f8246l;
            s0Var.getClass();
            Boolean bool = s0Var.o().f8663f;
            if (bool == null) {
                a().j.a("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                a().f8421g.a("Upload called in the client side when service should be used");
            } else if (this.f8249o > 0) {
                L();
            } else {
                C0342c0 c0Var = this.f8237b;
                S(c0Var);
                if (!c0Var.G()) {
                    a().f8428o.a("Network not connected, ignoring upload request");
                    L();
                } else {
                    C0377o oVar = this.f8238c;
                    S(oVar);
                    if (!oVar.s(str)) {
                        a().f8428o.b(str, "[sgtm] Upload queue has no batches for appId");
                    } else {
                        C0377o oVar2 = this.f8238c;
                        S(oVar2);
                        D.d(str);
                        oVar2.m();
                        oVar2.n();
                        List r7 = oVar2.r(str, D1.a(X0.GOOGLE_SIGNAL), 1);
                        if (r7.isEmpty()) {
                            l12 = null;
                        } else {
                            l12 = (L1) r7.get(0);
                        }
                        if (l12 != null) {
                            C0559i1 i1Var = l12.f8269b;
                            a().f8428o.d("[sgtm] Uploading data from upload queue. appId, type, url", str, l12.f8272e, l12.f8270c);
                            byte[] a3 = i1Var.a();
                            if (Log.isLoggable(a().w(), 2)) {
                                C0342c0 c0Var2 = this.f8242g;
                                S(c0Var2);
                                a().f8428o.d("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(a3.length), c0Var2.P(i1Var));
                            }
                            G1 g12 = new G1(l12.f8270c, l12.f8271d, l12.f8272e, (C0603r1) null);
                            this.f8255u = true;
                            C0342c0 c0Var3 = this.f8237b;
                            S(c0Var3);
                            c0Var3.L(str, g12, i1Var, new c(this, str, l12));
                        }
                    }
                }
            }
        } finally {
            this.f8256v = false;
            M();
        }
    }

    public final void u(String str, boolean z9, Long l5, Long l7) {
        boolean z10;
        C0377o oVar = this.f8238c;
        S(oVar);
        C0345d0 q02 = oVar.q0(str);
        if (q02 != null) {
            C0389s0 s0Var = q02.f8507a;
            C0381p0 p0Var = s0Var.f8738g;
            C0389s0.l(p0Var);
            p0Var.m();
            boolean z11 = q02.Q;
            if (q02.f8529y != z9) {
                z10 = true;
            } else {
                z10 = false;
            }
            q02.Q = z11 | z10;
            q02.f8529y = z9;
            C0381p0 p0Var2 = s0Var.f8738g;
            C0389s0.l(p0Var2);
            p0Var2.m();
            q02.Q |= !Objects.equals(q02.f8530z, l5);
            q02.f8530z = l5;
            C0381p0 p0Var3 = s0Var.f8738g;
            C0389s0.l(p0Var3);
            p0Var3.m();
            q02.Q |= !Objects.equals(q02.f8489A, l7);
            q02.f8489A = l7;
            if (q02.o()) {
                C0377o oVar2 = this.f8238c;
                S(oVar2);
                oVar2.r0(q02, false);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x011d, code lost:
        if (r4 < android.os.SystemClock.elapsedRealtime()) goto L_0x011f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(com.google.android.gms.internal.measurement.C0564j1 r10, java.lang.String r11) {
        /*
            r9 = this;
            b3.l0 r0 = r9.f8236a
            S(r0)
            r0.m()
            r0.s(r11)
            u.e r1 = r0.f8636f
            java.lang.Object r2 = r1.get(r11)
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto L_0x001f
            r10.b()
            com.google.android.gms.internal.measurement.h2 r3 = r10.f13543b
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3
            r3.a1(r2)
        L_0x001f:
            S(r0)
            r0.m()
            r0.s(r11)
            java.lang.Object r2 = r1.get(r11)
            if (r2 == 0) goto L_0x0055
            java.lang.Object r2 = r1.get(r11)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r3 = "device_model"
            boolean r2 = r2.contains(r3)
            if (r2 != 0) goto L_0x004b
            java.lang.Object r2 = r1.get(r11)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r3 = "device_info"
            boolean r2 = r2.contains(r3)
            if (r2 != 0) goto L_0x004b
            goto L_0x0055
        L_0x004b:
            r10.b()
            com.google.android.gms.internal.measurement.h2 r2 = r10.f13543b
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2
            r2.q1()
        L_0x0055:
            S(r0)
            boolean r2 = r0.E(r11)
            r3 = -1
            if (r2 == 0) goto L_0x0084
            com.google.android.gms.internal.measurement.h2 r2 = r10.f13543b
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2
            java.lang.String r2 = r2.i2()
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto L_0x0084
            java.lang.String r4 = "."
            int r4 = r2.indexOf(r4)
            if (r4 == r3) goto L_0x0084
            r5 = 0
            java.lang.String r2 = r2.substring(r5, r4)
            r10.b()
            com.google.android.gms.internal.measurement.h2 r4 = r10.f13543b
            com.google.android.gms.internal.measurement.k1 r4 = (com.google.android.gms.internal.measurement.C0569k1) r4
            r4.o0(r2)
        L_0x0084:
            S(r0)
            r0.m()
            r0.s(r11)
            java.lang.Object r2 = r1.get(r11)
            if (r2 == 0) goto L_0x00b3
            java.lang.Object r2 = r1.get(r11)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r4 = "user_id"
            boolean r2 = r2.contains(r4)
            if (r2 == 0) goto L_0x00b3
            java.lang.String r2 = "_id"
            int r2 = b3.C0342c0.a0(r10, r2)
            if (r2 == r3) goto L_0x00b3
            r10.b()
            com.google.android.gms.internal.measurement.h2 r3 = r10.f13543b
            com.google.android.gms.internal.measurement.k1 r3 = (com.google.android.gms.internal.measurement.C0569k1) r3
            r3.e0(r2)
        L_0x00b3:
            S(r0)
            r0.m()
            r0.s(r11)
            java.lang.Object r2 = r1.get(r11)
            if (r2 == 0) goto L_0x00da
            java.lang.Object r2 = r1.get(r11)
            java.util.Set r2 = (java.util.Set) r2
            java.lang.String r3 = "google_signals"
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L_0x00da
            r10.b()
            com.google.android.gms.internal.measurement.h2 r2 = r10.f13543b
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2
            r2.S0()
        L_0x00da:
            S(r0)
            boolean r2 = r0.F(r11)
            if (r2 == 0) goto L_0x013b
            r10.b()
            com.google.android.gms.internal.measurement.h2 r2 = r10.f13543b
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2
            r2.D1()
            b3.E0 r2 = r9.b(r11)
            b3.D0 r3 = b3.D0.ANALYTICS_STORAGE
            boolean r2 = r2.i(r3)
            if (r2 == 0) goto L_0x013b
            java.util.HashMap r2 = r9.f8229D
            java.lang.Object r3 = r2.get(r11)
            b3.I1 r3 = (b3.I1) r3
            if (r3 == 0) goto L_0x011f
            b3.g r4 = r9.d0()
            b3.G r5 = b3.H.f8179l0
            long r4 = r4.t(r11, r5)
            long r6 = r3.f8215b
            long r4 = r4 + r6
            M2.a r6 = r9.e()
            r6.getClass()
            long r6 = android.os.SystemClock.elapsedRealtime()
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L_0x012f
        L_0x011f:
            b3.I1 r3 = new b3.I1
            b3.P1 r4 = r9.j0()
            java.lang.String r4 = r4.f0()
            r3.<init>(r9, r4)
            r2.put(r11, r3)
        L_0x012f:
            r10.b()
            com.google.android.gms.internal.measurement.h2 r2 = r10.f13543b
            com.google.android.gms.internal.measurement.k1 r2 = (com.google.android.gms.internal.measurement.C0569k1) r2
            java.lang.String r3 = r3.f8214a
            r2.b1(r3)
        L_0x013b:
            S(r0)
            r0.m()
            r0.s(r11)
            java.lang.Object r0 = r1.get(r11)
            if (r0 == 0) goto L_0x0162
            java.lang.Object r11 = r1.get(r11)
            java.util.Set r11 = (java.util.Set) r11
            java.lang.String r0 = "enhanced_user_id"
            boolean r11 = r11.contains(r0)
            if (r11 == 0) goto L_0x0162
            r10.b()
            com.google.android.gms.internal.measurement.h2 r10 = r10.f13543b
            com.google.android.gms.internal.measurement.k1 r10 = (com.google.android.gms.internal.measurement.C0569k1) r10
            r10.Z0()
        L_0x0162:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.v(com.google.android.gms.internal.measurement.j1, java.lang.String):void");
    }

    public final void w(String str, C0539e1 e1Var, Bundle bundle, String str2) {
        int max;
        List unmodifiableList = Collections.unmodifiableList(Arrays.asList(new String[]{"_o", "_sn", "_sc", "_si"}));
        if (P1.L(((C0544f1) e1Var.f13543b).q()) || P1.L(str)) {
            C0353g d02 = d0();
            d02.getClass();
            max = Math.max(Math.max(Math.min(d02.u(str2, H.f8171i0), HttpStatus.HTTP_INTERNAL_SERVER_ERROR), 100), 256);
        } else {
            C0353g d03 = d0();
            d03.getClass();
            max = Math.max(Math.min(d03.u(str2, H.f8171i0), HttpStatus.HTTP_INTERNAL_SERVER_ERROR), 100);
        }
        long j5 = (long) max;
        long codePointCount = (long) ((C0544f1) e1Var.f13543b).s().codePointCount(0, ((C0544f1) e1Var.f13543b).s().length());
        j0();
        String q5 = ((C0544f1) e1Var.f13543b).q();
        d0();
        String r7 = P1.r(q5, true, 40);
        if (codePointCount > j5 && !unmodifiableList.contains(((C0544f1) e1Var.f13543b).q())) {
            if ("_ev".equals(((C0544f1) e1Var.f13543b).q())) {
                j0();
                String s3 = ((C0544f1) e1Var.f13543b).s();
                C0353g d04 = d0();
                d04.getClass();
                bundle.putString("_ev", P1.r(s3, true, Math.max(Math.max(Math.min(d04.u(str2, H.f8171i0), HttpStatus.HTTP_INTERNAL_SERVER_ERROR), 100), 256)));
                return;
            }
            Y a3 = a();
            a3.f8425l.c(r7, Long.valueOf(codePointCount), "Param value is too long; discarded. Name, value length");
            if (bundle.getLong("_err") == 0) {
                bundle.putLong("_err", 4);
                if (bundle.getString("_ev") == null) {
                    bundle.putString("_ev", r7);
                    bundle.putLong("_el", codePointCount);
                }
            }
            bundle.remove(((C0544f1) e1Var.f13543b).q());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0034, code lost:
        if (r2 != null) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(boolean r20, int r21, java.io.IOException r22, byte[] r23, java.lang.String r24, java.util.List r25) {
        /*
            r19 = this;
            r1 = r19
            r0 = r21
            r2 = r22
            r9 = r24
            r10 = 1
            b3.c0 r11 = r1.f8237b
            b3.p0 r3 = r19.c()
            r3.m()
            r19.k0()
            r12 = 0
            if (r23 != 0) goto L_0x001e
            byte[] r3 = new byte[r12]     // Catch:{ all -> 0x001b }
            goto L_0x0020
        L_0x001b:
            r0 = move-exception
            goto L_0x02ac
        L_0x001e:
            r3 = r23
        L_0x0020:
            java.util.ArrayList r13 = r1.f8258y     // Catch:{ all -> 0x001b }
            I2.D.g(r13)     // Catch:{ all -> 0x001b }
            r14 = 0
            r1.f8258y = r14     // Catch:{ all -> 0x001b }
            if (r20 == 0) goto L_0x0093
            r4 = 200(0xc8, float:2.8E-43)
            if (r0 == r4) goto L_0x0034
            r4 = 204(0xcc, float:2.86E-43)
            if (r0 != r4) goto L_0x0036
            r0 = 204(0xcc, float:2.86E-43)
        L_0x0034:
            if (r2 == 0) goto L_0x0093
        L_0x0036:
            java.lang.String r4 = new java.lang.String     // Catch:{ all -> 0x001b }
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ all -> 0x001b }
            r4.<init>(r3, r5)     // Catch:{ all -> 0x001b }
            int r3 = r4.length()     // Catch:{ all -> 0x001b }
            r5 = 32
            int r3 = java.lang.Math.min(r5, r3)     // Catch:{ all -> 0x001b }
            java.lang.String r3 = r4.substring(r12, r3)     // Catch:{ all -> 0x001b }
            b3.Y r4 = r19.a()     // Catch:{ all -> 0x001b }
            b3.W r4 = r4.f8425l     // Catch:{ all -> 0x001b }
            java.lang.String r5 = "Network upload failed. Will retry later. code, error"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x001b }
            r4.d(r5, r6, r2, r3)     // Catch:{ all -> 0x001b }
            b3.p1 r2 = r1.f8244i     // Catch:{ all -> 0x001b }
            b3.g0 r2 = r2.j     // Catch:{ all -> 0x001b }
            M2.a r3 = r19.e()     // Catch:{ all -> 0x001b }
            r3.getClass()     // Catch:{ all -> 0x001b }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x001b }
            r2.b(r3)     // Catch:{ all -> 0x001b }
            r2 = 503(0x1f7, float:7.05E-43)
            if (r0 == r2) goto L_0x0074
            r2 = 429(0x1ad, float:6.01E-43)
            if (r0 != r2) goto L_0x0086
        L_0x0074:
            b3.p1 r0 = r1.f8244i     // Catch:{ all -> 0x001b }
            b3.g0 r0 = r0.f8702h     // Catch:{ all -> 0x001b }
            M2.a r2 = r19.e()     // Catch:{ all -> 0x001b }
            r2.getClass()     // Catch:{ all -> 0x001b }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x001b }
            r0.b(r2)     // Catch:{ all -> 0x001b }
        L_0x0086:
            b3.o r0 = r1.f8238c     // Catch:{ all -> 0x001b }
            S(r0)     // Catch:{ all -> 0x001b }
            r0.x(r13)     // Catch:{ all -> 0x001b }
            r19.L()     // Catch:{ all -> 0x001b }
            goto L_0x02a6
        L_0x0093:
            b3.Y r2 = r19.a()     // Catch:{ all -> 0x001b }
            b3.W r2 = r2.f8428o     // Catch:{ all -> 0x001b }
            java.lang.String r4 = "Network upload successful with code, uploadAttempted"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x001b }
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r20)     // Catch:{ all -> 0x001b }
            r2.c(r0, r5, r4)     // Catch:{ all -> 0x001b }
            if (r20 == 0) goto L_0x00be
            b3.p1 r2 = r1.f8244i     // Catch:{ SQLiteException -> 0x00bb }
            b3.g0 r2 = r2.f8703i     // Catch:{ SQLiteException -> 0x00bb }
            M2.a r4 = r19.e()     // Catch:{ SQLiteException -> 0x00bb }
            r4.getClass()     // Catch:{ SQLiteException -> 0x00bb }
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ SQLiteException -> 0x00bb }
            r2.b(r4)     // Catch:{ SQLiteException -> 0x00bb }
            goto L_0x00be
        L_0x00bb:
            r0 = move-exception
            goto L_0x027d
        L_0x00be:
            b3.p1 r2 = r1.f8244i     // Catch:{ SQLiteException -> 0x00bb }
            b3.g0 r2 = r2.j     // Catch:{ SQLiteException -> 0x00bb }
            r7 = 0
            r2.b(r7)     // Catch:{ SQLiteException -> 0x00bb }
            r19.L()     // Catch:{ SQLiteException -> 0x00bb }
            if (r20 == 0) goto L_0x00dd
            b3.Y r2 = r19.a()     // Catch:{ SQLiteException -> 0x00bb }
            b3.W r2 = r2.f8428o     // Catch:{ SQLiteException -> 0x00bb }
            java.lang.String r4 = "Successful upload. Got network response. code, size"
            int r3 = r3.length     // Catch:{ SQLiteException -> 0x00bb }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ SQLiteException -> 0x00bb }
            r2.c(r0, r3, r4)     // Catch:{ SQLiteException -> 0x00bb }
            goto L_0x00e8
        L_0x00dd:
            b3.Y r0 = r19.a()     // Catch:{ SQLiteException -> 0x00bb }
            b3.W r0 = r0.f8428o     // Catch:{ SQLiteException -> 0x00bb }
            java.lang.String r2 = "Purged empty bundles"
            r0.a(r2)     // Catch:{ SQLiteException -> 0x00bb }
        L_0x00e8:
            b3.o r0 = r1.f8238c     // Catch:{ SQLiteException -> 0x00bb }
            S(r0)     // Catch:{ SQLiteException -> 0x00bb }
            r0.a0()     // Catch:{ SQLiteException -> 0x00bb }
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x0165 }
            r0.<init>()     // Catch:{ all -> 0x0165 }
            java.util.Iterator r15 = r25.iterator()     // Catch:{ all -> 0x0165 }
        L_0x00f9:
            boolean r2 = r15.hasNext()     // Catch:{ all -> 0x0165 }
            b3.X0 r6 = b3.X0.SGTM_CLIENT
            if (r2 == 0) goto L_0x0168
            java.lang.Object r2 = r15.next()     // Catch:{ all -> 0x0165 }
            android.util.Pair r2 = (android.util.Pair) r2     // Catch:{ all -> 0x0165 }
            java.lang.Object r3 = r2.first     // Catch:{ all -> 0x0165 }
            r16 = r3
            com.google.android.gms.internal.measurement.i1 r16 = (com.google.android.gms.internal.measurement.C0559i1) r16     // Catch:{ all -> 0x0165 }
            java.lang.Object r2 = r2.second     // Catch:{ all -> 0x0165 }
            b3.G1 r2 = (b3.G1) r2     // Catch:{ all -> 0x0165 }
            b3.X0 r3 = r2.f8096c     // Catch:{ all -> 0x0165 }
            if (r3 == r6) goto L_0x00f9
            b3.o r3 = r1.f8238c     // Catch:{ all -> 0x0165 }
            S(r3)     // Catch:{ all -> 0x0165 }
            java.lang.String r6 = r2.f8094a     // Catch:{ all -> 0x0165 }
            java.util.Map r4 = r2.f8095b     // Catch:{ all -> 0x0165 }
            if (r4 != 0) goto L_0x0124
            java.util.Map r4 = java.util.Collections.emptyMap()     // Catch:{ all -> 0x0165 }
        L_0x0124:
            r17 = r4
            b3.X0 r5 = r2.f8096c
            r18 = 0
            r2 = r3
            r3 = r24
            r22 = r15
            r14 = -1
            r4 = r16
            r20 = r5
            r5 = r6
            r6 = r17
            r7 = r20
            r8 = r18
            long r2 = r2.q(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0165 }
            b3.X0 r4 = b3.X0.GOOGLE_SIGNAL_PENDING     // Catch:{ all -> 0x0165 }
            r5 = r20
            if (r5 != r4) goto L_0x015f
            int r4 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r4 == 0) goto L_0x015f
            java.lang.String r4 = r16.t()     // Catch:{ all -> 0x0165 }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x0165 }
            if (r4 != 0) goto L_0x015f
            java.lang.String r4 = r16.t()     // Catch:{ all -> 0x0165 }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0165 }
            r0.put(r4, r2)     // Catch:{ all -> 0x0165 }
        L_0x015f:
            r15 = r22
            r7 = 0
            r14 = 0
            goto L_0x00f9
        L_0x0165:
            r0 = move-exception
            goto L_0x0274
        L_0x0168:
            r14 = -1
            java.util.Iterator r16 = r25.iterator()     // Catch:{ all -> 0x0165 }
        L_0x016e:
            boolean r2 = r16.hasNext()     // Catch:{ all -> 0x0165 }
            if (r2 == 0) goto L_0x01b3
            java.lang.Object r2 = r16.next()     // Catch:{ all -> 0x0165 }
            android.util.Pair r2 = (android.util.Pair) r2     // Catch:{ all -> 0x0165 }
            java.lang.Object r3 = r2.first     // Catch:{ all -> 0x0165 }
            r4 = r3
            com.google.android.gms.internal.measurement.i1 r4 = (com.google.android.gms.internal.measurement.C0559i1) r4     // Catch:{ all -> 0x0165 }
            java.lang.Object r2 = r2.second     // Catch:{ all -> 0x0165 }
            b3.G1 r2 = (b3.G1) r2     // Catch:{ all -> 0x0165 }
            b3.X0 r3 = r2.f8096c     // Catch:{ all -> 0x0165 }
            if (r3 != r6) goto L_0x016e
            java.lang.String r3 = r4.t()     // Catch:{ all -> 0x0165 }
            java.lang.Object r3 = r0.get(r3)     // Catch:{ all -> 0x0165 }
            r8 = r3
            java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0165 }
            b3.o r3 = r1.f8238c     // Catch:{ all -> 0x0165 }
            S(r3)     // Catch:{ all -> 0x0165 }
            java.lang.String r5 = r2.f8094a     // Catch:{ all -> 0x0165 }
            java.util.Map r7 = r2.f8095b     // Catch:{ all -> 0x0165 }
            if (r7 != 0) goto L_0x01a1
            java.util.Map r7 = java.util.Collections.emptyMap()     // Catch:{ all -> 0x0165 }
        L_0x01a1:
            b3.X0 r2 = r2.f8096c     // Catch:{ all -> 0x0165 }
            r17 = r2
            r2 = r3
            r3 = r24
            r18 = r6
            r6 = r7
            r7 = r17
            r2.q(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0165 }
            r6 = r18
            goto L_0x016e
        L_0x01b3:
            r18 = r6
            b3.o r0 = r1.f8238c     // Catch:{ all -> 0x0165 }
            S(r0)     // Catch:{ all -> 0x0165 }
            b3.X0[] r2 = new b3.X0[r10]     // Catch:{ all -> 0x0165 }
            r2[r12] = r18     // Catch:{ all -> 0x0165 }
            b3.D1 r2 = b3.D1.a(r2)     // Catch:{ all -> 0x0165 }
            java.util.List r0 = r0.r(r9, r2, r10)     // Catch:{ all -> 0x0165 }
            boolean r2 = r0.isEmpty()     // Catch:{ all -> 0x0165 }
            if (r2 != 0) goto L_0x0200
            java.lang.Object r0 = r0.get(r12)     // Catch:{ all -> 0x0165 }
            b3.L1 r0 = (b3.L1) r0     // Catch:{ all -> 0x0165 }
            long r2 = r0.f8273f     // Catch:{ all -> 0x0165 }
            M2.a r0 = r19.e()     // Catch:{ all -> 0x0165 }
            r0.getClass()     // Catch:{ all -> 0x0165 }
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0165 }
            b3.G r0 = b3.H.f8108F     // Catch:{ all -> 0x0165 }
            r6 = 0
            java.lang.Object r0 = r0.a(r6)     // Catch:{ all -> 0x0165 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0165 }
            long r6 = r0.longValue()     // Catch:{ all -> 0x0165 }
            long r6 = r6 + r2
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x0200
            b3.Y r0 = r19.a()     // Catch:{ all -> 0x0165 }
            b3.W r0 = r0.j     // Catch:{ all -> 0x0165 }
            java.lang.String r4 = "[sgtm] client batches are queued too long. appId, creationTime"
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0165 }
            r0.c(r9, r2, r4)     // Catch:{ all -> 0x0165 }
        L_0x0200:
            java.util.Iterator r2 = r13.iterator()     // Catch:{ all -> 0x0165 }
        L_0x0204:
            boolean r0 = r2.hasNext()     // Catch:{ all -> 0x0165 }
            if (r0 == 0) goto L_0x022b
            java.lang.Object r0 = r2.next()     // Catch:{ all -> 0x0165 }
            r3 = r0
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0165 }
            b3.o r0 = r1.f8238c     // Catch:{ SQLiteException -> 0x021e }
            S(r0)     // Catch:{ SQLiteException -> 0x021e }
            long r4 = r3.longValue()     // Catch:{ SQLiteException -> 0x021e }
            r0.v(r4)     // Catch:{ SQLiteException -> 0x021e }
            goto L_0x0204
        L_0x021e:
            r0 = move-exception
            java.util.ArrayList r4 = r1.f8259z     // Catch:{ all -> 0x0165 }
            if (r4 == 0) goto L_0x022a
            boolean r3 = r4.contains(r3)     // Catch:{ all -> 0x0165 }
            if (r3 == 0) goto L_0x022a
            goto L_0x0204
        L_0x022a:
            throw r0     // Catch:{ all -> 0x0165 }
        L_0x022b:
            b3.o r0 = r1.f8238c     // Catch:{ all -> 0x0165 }
            S(r0)     // Catch:{ all -> 0x0165 }
            r0.b0()     // Catch:{ all -> 0x0165 }
            b3.o r0 = r1.f8238c     // Catch:{ SQLiteException -> 0x00bb }
            S(r0)     // Catch:{ SQLiteException -> 0x00bb }
            r0.c0()     // Catch:{ SQLiteException -> 0x00bb }
            r2 = 0
            r1.f8259z = r2     // Catch:{ SQLiteException -> 0x00bb }
            S(r11)     // Catch:{ SQLiteException -> 0x00bb }
            boolean r0 = r11.G()     // Catch:{ SQLiteException -> 0x00bb }
            if (r0 == 0) goto L_0x0258
            b3.o r0 = r1.f8238c     // Catch:{ SQLiteException -> 0x00bb }
            S(r0)     // Catch:{ SQLiteException -> 0x00bb }
            boolean r0 = r0.s(r9)     // Catch:{ SQLiteException -> 0x00bb }
            if (r0 == 0) goto L_0x0258
            r1.t(r9)     // Catch:{ SQLiteException -> 0x00bb }
        L_0x0255:
            r2 = 0
            goto L_0x0271
        L_0x0258:
            S(r11)     // Catch:{ SQLiteException -> 0x00bb }
            boolean r0 = r11.G()     // Catch:{ SQLiteException -> 0x00bb }
            if (r0 == 0) goto L_0x026b
            boolean r0 = r19.J()     // Catch:{ SQLiteException -> 0x00bb }
            if (r0 == 0) goto L_0x026b
            r19.q()     // Catch:{ SQLiteException -> 0x00bb }
            goto L_0x0255
        L_0x026b:
            r1.f8226A = r14     // Catch:{ SQLiteException -> 0x00bb }
            r19.L()     // Catch:{ SQLiteException -> 0x00bb }
            goto L_0x0255
        L_0x0271:
            r1.f8249o = r2     // Catch:{ SQLiteException -> 0x00bb }
            goto L_0x02a6
        L_0x0274:
            b3.o r2 = r1.f8238c     // Catch:{ SQLiteException -> 0x00bb }
            S(r2)     // Catch:{ SQLiteException -> 0x00bb }
            r2.c0()     // Catch:{ SQLiteException -> 0x00bb }
            throw r0     // Catch:{ SQLiteException -> 0x00bb }
        L_0x027d:
            b3.Y r2 = r19.a()     // Catch:{ all -> 0x001b }
            b3.W r2 = r2.f8421g     // Catch:{ all -> 0x001b }
            java.lang.String r3 = "Database error while trying to delete uploaded bundles"
            r2.b(r0, r3)     // Catch:{ all -> 0x001b }
            M2.a r0 = r19.e()     // Catch:{ all -> 0x001b }
            r0.getClass()     // Catch:{ all -> 0x001b }
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x001b }
            r1.f8249o = r2     // Catch:{ all -> 0x001b }
            b3.Y r0 = r19.a()     // Catch:{ all -> 0x001b }
            b3.W r0 = r0.f8428o     // Catch:{ all -> 0x001b }
            java.lang.String r2 = "Disable upload, time"
            long r3 = r1.f8249o     // Catch:{ all -> 0x001b }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x001b }
            r0.b(r3, r2)     // Catch:{ all -> 0x001b }
        L_0x02a6:
            r1.f8255u = r12
            r19.M()
            return
        L_0x02ac:
            r1.f8255u = r12
            r19.M()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.x(boolean, int, java.io.IOException, byte[], java.lang.String, java.util.List):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.util.Map} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: java.util.Map} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: u.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v18, resolved type: java.util.Map} */
    /* JADX WARNING: type inference failed for: r2v10, types: [u.i] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(b3.C0345d0 r13) {
        /*
            r12 = this;
            b3.p0 r0 = r12.c()
            r0.m()
            java.lang.String r0 = r13.G()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0022
            java.lang.String r2 = r13.D()
            I2.D.g(r2)
            r3 = 204(0xcc, float:2.86E-43)
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r12
            r1.z(r2, r3, r4, r5, r6)
            return
        L_0x0022:
            java.lang.String r0 = r13.D()
            I2.D.g(r0)
            b3.Y r1 = r12.a()
            java.lang.String r2 = "Fetching remote configuration"
            b3.W r1 = r1.f8428o
            r1.b(r0, r2)
            b3.l0 r1 = r12.f8236a
            S(r1)
            com.google.android.gms.internal.measurement.G0 r2 = r1.y(r0)
            S(r1)
            r1.m()
            u.e r3 = r1.f8643n
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            r4 = 0
            if (r2 == 0) goto L_0x0083
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            r5 = 0
            if (r2 != 0) goto L_0x0060
            u.e r2 = new u.e
            r2.<init>(r5)
            java.lang.String r6 = "If-Modified-Since"
            r2.put(r6, r3)
            goto L_0x0061
        L_0x0060:
            r2 = r4
        L_0x0061:
            S(r1)
            r1.m()
            u.e r1 = r1.f8644o
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x0081
            if (r2 != 0) goto L_0x007c
            u.e r2 = new u.e
            r2.<init>(r5)
        L_0x007c:
            java.lang.String r1 = "If-None-Match"
            r2.put(r1, r0)
        L_0x0081:
            r10 = r2
            goto L_0x0084
        L_0x0083:
            r10 = r4
        L_0x0084:
            r0 = 1
            r12.f8254t = r0
            b3.c0 r6 = r12.f8237b
            S(r6)
            K4.c r11 = new K4.c
            r0 = 24
            r11.<init>((java.lang.Object) r12, (int) r0)
            java.lang.Object r0 = r6.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            r6.m()
            r6.n()
            b3.K1 r1 = r6.f8030c
            b3.H1 r1 = r1.j
            android.net.Uri$Builder r2 = new android.net.Uri$Builder
            r2.<init>()
            java.lang.String r3 = r13.G()
            b3.G r5 = b3.H.f8162f
            java.lang.Object r5 = r5.a(r4)
            java.lang.String r5 = (java.lang.String) r5
            android.net.Uri$Builder r5 = r2.scheme(r5)
            b3.G r7 = b3.H.f8165g
            java.lang.Object r4 = r7.a(r4)
            java.lang.String r4 = (java.lang.String) r4
            android.net.Uri$Builder r4 = r5.encodedAuthority(r4)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r5 = "config/app/"
            java.lang.String r3 = r5.concat(r3)
            android.net.Uri$Builder r3 = r4.path(r3)
            java.lang.String r4 = "platform"
            java.lang.String r5 = "android"
            android.net.Uri$Builder r3 = r3.appendQueryParameter(r4, r5)
            java.lang.Object r1 = r1.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.g r1 = r1.f8735d
            r1.r()
            r4 = 130000(0x1fbd0, double:6.42285E-319)
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r4 = "gmp_version"
            android.net.Uri$Builder r1 = r3.appendQueryParameter(r4, r1)
            java.lang.String r3 = "runtime_version"
            java.lang.String r4 = "0"
            r1.appendQueryParameter(r3, r4)
            android.net.Uri r1 = r2.build()
            java.lang.String r1 = r1.toString()
            java.net.URI r2 = new java.net.URI     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x011a }
            r2.<init>(r1)     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x011a }
            java.net.URL r8 = r2.toURL()     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x011a }
            b3.p0 r2 = r0.f8738g     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x011a }
            b3.C0389s0.l(r2)     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x011a }
            b3.b0 r3 = new b3.b0     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x011a }
            java.lang.String r7 = r13.D()     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x011a }
            r9 = 0
            r5 = r3
            r5.<init>((b3.C0342c0) r6, (java.lang.String) r7, (java.net.URL) r8, (byte[]) r9, (java.util.Map) r10, (b3.C0336a0) r11)     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x011a }
            r2.y(r3)     // Catch:{ IllegalArgumentException | MalformedURLException | URISyntaxException -> 0x011a }
            goto L_0x012e
        L_0x011a:
            b3.Y r0 = r0.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r13 = r13.D()
            b3.X r13 = b3.Y.u(r13)
            java.lang.String r2 = "Failed to parse config URL. Not fetching. appId"
            b3.W r0 = r0.f8421g
            r0.c(r13, r1, r2)
        L_0x012e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.y(b3.d0):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004f A[Catch:{ all -> 0x0060, all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x010d A[Catch:{ all -> 0x0060, all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0119 A[Catch:{ all -> 0x0060, all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0137 A[Catch:{ all -> 0x0060, all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x013b A[Catch:{ all -> 0x0060, all -> 0x0015 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(java.lang.String r10, int r11, java.io.IOException r12, byte[] r13, java.util.Map r14) {
        /*
            r9 = this;
            b3.c0 r0 = r9.f8237b
            b3.p0 r1 = r9.c()
            r1.m()
            r9.k0()
            I2.D.d(r10)
            r1 = 0
            if (r13 != 0) goto L_0x0018
            byte[] r13 = new byte[r1]     // Catch:{ all -> 0x0015 }
            goto L_0x0018
        L_0x0015:
            r10 = move-exception
            goto L_0x017d
        L_0x0018:
            b3.Y r2 = r9.a()     // Catch:{ all -> 0x0015 }
            b3.W r2 = r2.f8428o     // Catch:{ all -> 0x0015 }
            java.lang.String r3 = "onConfigFetched. Response size"
            int r4 = r13.length     // Catch:{ all -> 0x0015 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0015 }
            r2.b(r4, r3)     // Catch:{ all -> 0x0015 }
            b3.o r2 = r9.f8238c     // Catch:{ all -> 0x0015 }
            S(r2)     // Catch:{ all -> 0x0015 }
            r2.a0()     // Catch:{ all -> 0x0015 }
            b3.o r2 = r9.f8238c     // Catch:{ all -> 0x0060 }
            S(r2)     // Catch:{ all -> 0x0060 }
            b3.d0 r2 = r2.q0(r10)     // Catch:{ all -> 0x0060 }
            r3 = 200(0xc8, float:2.8E-43)
            r5 = 304(0x130, float:4.26E-43)
            if (r11 == r3) goto L_0x004a
            r3 = 204(0xcc, float:2.86E-43)
            if (r11 == r3) goto L_0x004a
            if (r11 != r5) goto L_0x0048
            r11 = 304(0x130, float:4.26E-43)
            goto L_0x004a
        L_0x0048:
            r3 = 0
            goto L_0x004d
        L_0x004a:
            if (r12 != 0) goto L_0x0048
            r3 = 1
        L_0x004d:
            if (r2 != 0) goto L_0x0063
            b3.Y r11 = r9.a()     // Catch:{ all -> 0x0060 }
            b3.W r11 = r11.j     // Catch:{ all -> 0x0060 }
            java.lang.String r12 = "App does not exist in onConfigFetched. appId"
            b3.X r10 = b3.Y.u(r10)     // Catch:{ all -> 0x0060 }
            r11.b(r10, r12)     // Catch:{ all -> 0x0060 }
            goto L_0x015e
        L_0x0060:
            r10 = move-exception
            goto L_0x0174
        L_0x0063:
            r6 = 404(0x194, float:5.66E-43)
            r7 = 0
            b3.l0 r8 = r9.f8236a
            if (r3 != 0) goto L_0x00ce
            if (r11 != r6) goto L_0x006d
            goto L_0x00ce
        L_0x006d:
            M2.a r13 = r9.e()     // Catch:{ all -> 0x0060 }
            r13.getClass()     // Catch:{ all -> 0x0060 }
            long r13 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0060 }
            r2.g(r13)     // Catch:{ all -> 0x0060 }
            b3.o r13 = r9.f8238c     // Catch:{ all -> 0x0060 }
            S(r13)     // Catch:{ all -> 0x0060 }
            r13.r0(r2, r1)     // Catch:{ all -> 0x0060 }
            b3.Y r13 = r9.a()     // Catch:{ all -> 0x0060 }
            b3.W r13 = r13.f8428o     // Catch:{ all -> 0x0060 }
            java.lang.String r14 = "Fetching config failed. code, error"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x0060 }
            r13.c(r0, r12, r14)     // Catch:{ all -> 0x0060 }
            S(r8)     // Catch:{ all -> 0x0060 }
            r8.m()     // Catch:{ all -> 0x0060 }
            u.e r12 = r8.f8643n     // Catch:{ all -> 0x0060 }
            r12.put(r10, r7)     // Catch:{ all -> 0x0060 }
            b3.p1 r10 = r9.f8244i     // Catch:{ all -> 0x0060 }
            b3.g0 r10 = r10.j     // Catch:{ all -> 0x0060 }
            M2.a r12 = r9.e()     // Catch:{ all -> 0x0060 }
            r12.getClass()     // Catch:{ all -> 0x0060 }
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0060 }
            r10.b(r12)     // Catch:{ all -> 0x0060 }
            r10 = 503(0x1f7, float:7.05E-43)
            if (r11 == r10) goto L_0x00b7
            r10 = 429(0x1ad, float:6.01E-43)
            if (r11 != r10) goto L_0x00c9
        L_0x00b7:
            b3.p1 r10 = r9.f8244i     // Catch:{ all -> 0x0060 }
            b3.g0 r10 = r10.f8702h     // Catch:{ all -> 0x0060 }
            M2.a r11 = r9.e()     // Catch:{ all -> 0x0060 }
            r11.getClass()     // Catch:{ all -> 0x0060 }
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0060 }
            r10.b(r11)     // Catch:{ all -> 0x0060 }
        L_0x00c9:
            r9.L()     // Catch:{ all -> 0x0060 }
            goto L_0x015e
        L_0x00ce:
            java.lang.String r12 = "Last-Modified"
            java.lang.String r12 = K(r12, r14)     // Catch:{ all -> 0x0060 }
            java.lang.String r3 = "ETag"
            java.lang.String r14 = K(r3, r14)     // Catch:{ all -> 0x0060 }
            if (r11 == r6) goto L_0x00e6
            if (r11 != r5) goto L_0x00df
            goto L_0x00e6
        L_0x00df:
            S(r8)     // Catch:{ all -> 0x0060 }
            r8.A(r10, r13, r12, r14)     // Catch:{ all -> 0x0060 }
            goto L_0x00f5
        L_0x00e6:
            S(r8)     // Catch:{ all -> 0x0060 }
            com.google.android.gms.internal.measurement.G0 r12 = r8.y(r10)     // Catch:{ all -> 0x0060 }
            if (r12 != 0) goto L_0x00f5
            S(r8)     // Catch:{ all -> 0x0060 }
            r8.A(r10, r7, r7, r7)     // Catch:{ all -> 0x0060 }
        L_0x00f5:
            M2.a r12 = r9.e()     // Catch:{ all -> 0x0060 }
            r12.getClass()     // Catch:{ all -> 0x0060 }
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0060 }
            r2.f(r12)     // Catch:{ all -> 0x0060 }
            b3.o r12 = r9.f8238c     // Catch:{ all -> 0x0060 }
            S(r12)     // Catch:{ all -> 0x0060 }
            r12.r0(r2, r1)     // Catch:{ all -> 0x0060 }
            if (r11 != r6) goto L_0x0119
            b3.Y r11 = r9.a()     // Catch:{ all -> 0x0060 }
            b3.W r11 = r11.f8425l     // Catch:{ all -> 0x0060 }
            java.lang.String r12 = "Config not found. Using empty config. appId"
            r11.b(r10, r12)     // Catch:{ all -> 0x0060 }
            goto L_0x0128
        L_0x0119:
            b3.Y r10 = r9.a()     // Catch:{ all -> 0x0060 }
            b3.W r10 = r10.f8428o     // Catch:{ all -> 0x0060 }
            java.lang.String r12 = "Successfully fetched config. Got network response. code, size"
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x0060 }
            r10.c(r11, r4, r12)     // Catch:{ all -> 0x0060 }
        L_0x0128:
            S(r0)     // Catch:{ all -> 0x0060 }
            boolean r10 = r0.G()     // Catch:{ all -> 0x0060 }
            if (r10 == 0) goto L_0x013b
            boolean r10 = r9.J()     // Catch:{ all -> 0x0060 }
            if (r10 == 0) goto L_0x013b
            r9.q()     // Catch:{ all -> 0x0060 }
            goto L_0x015e
        L_0x013b:
            S(r0)     // Catch:{ all -> 0x0060 }
            boolean r10 = r0.G()     // Catch:{ all -> 0x0060 }
            if (r10 == 0) goto L_0x015b
            b3.o r10 = r9.f8238c     // Catch:{ all -> 0x0060 }
            S(r10)     // Catch:{ all -> 0x0060 }
            java.lang.String r11 = r2.D()     // Catch:{ all -> 0x0060 }
            boolean r10 = r10.s(r11)     // Catch:{ all -> 0x0060 }
            if (r10 == 0) goto L_0x015b
            java.lang.String r10 = r2.D()     // Catch:{ all -> 0x0060 }
            r9.t(r10)     // Catch:{ all -> 0x0060 }
            goto L_0x015e
        L_0x015b:
            r9.L()     // Catch:{ all -> 0x0060 }
        L_0x015e:
            b3.o r10 = r9.f8238c     // Catch:{ all -> 0x0060 }
            S(r10)     // Catch:{ all -> 0x0060 }
            r10.b0()     // Catch:{ all -> 0x0060 }
            b3.o r10 = r9.f8238c     // Catch:{ all -> 0x0015 }
            S(r10)     // Catch:{ all -> 0x0015 }
            r10.c0()     // Catch:{ all -> 0x0015 }
            r9.f8254t = r1
            r9.M()
            return
        L_0x0174:
            b3.o r11 = r9.f8238c     // Catch:{ all -> 0x0015 }
            S(r11)     // Catch:{ all -> 0x0015 }
            r11.c0()     // Catch:{ all -> 0x0015 }
            throw r10     // Catch:{ all -> 0x0015 }
        L_0x017d:
            r9.f8254t = r1
            r9.M()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.K1.z(java.lang.String, int, java.io.IOException, byte[], java.util.Map):void");
    }
}
