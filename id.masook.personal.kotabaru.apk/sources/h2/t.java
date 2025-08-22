package H2;

import F2.b;
import G2.c;
import G2.d;
import I2.C0073e;
import I2.C0076h;
import I2.C0082n;
import I2.C0084p;
import I2.C0085q;
import I2.K;
import S2.e;
import android.os.SystemClock;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.common.api.Status;
import f3.C0927d;
import f3.C0939p;

public final class t implements C0927d {

    /* renamed from: a  reason: collision with root package name */
    public final e f1955a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1956b;

    /* renamed from: c  reason: collision with root package name */
    public final C0029b f1957c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1958d;

    /* renamed from: e  reason: collision with root package name */
    public final long f1959e;

    public t(e eVar, int i6, C0029b bVar, long j, long j5) {
        this.f1955a = eVar;
        this.f1956b = i6;
        this.f1957c = bVar;
        this.f1958d = j;
        this.f1959e = j5;
    }

    public static C0076h a(o oVar, C0073e eVar, int i6) {
        C0076h hVar;
        K k2 = eVar.f2495v;
        if (k2 == null) {
            hVar = null;
        } else {
            hVar = k2.f2451d;
        }
        if (hVar != null && hVar.f2506b) {
            int[] iArr = hVar.f2508d;
            int i9 = 0;
            if (iArr == null) {
                int[] iArr2 = hVar.f2510f;
                if (iArr2 != null) {
                    while (i9 < iArr2.length) {
                        if (iArr2[i9] != i6) {
                            i9++;
                        }
                    }
                }
            } else {
                while (i9 < iArr.length) {
                    if (iArr[i9] != i6) {
                        i9++;
                    }
                }
            }
            if (oVar.f1944r < hVar.f2509e) {
                return hVar;
            }
            return null;
        }
        return null;
    }

    public final void u(C0939p pVar) {
        boolean z9;
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        long j;
        long j5;
        if (this.f1955a.b()) {
            C0085q qVar = (C0085q) C0084p.b().f2542a;
            if (qVar == null || qVar.f2544b) {
                o oVar = (o) this.f1955a.j.get(this.f1957c);
                if (oVar != null) {
                    c cVar = oVar.f1935h;
                    if (cVar instanceof C0073e) {
                        C0073e eVar = (C0073e) cVar;
                        boolean z10 = true;
                        int i13 = 0;
                        if (this.f1958d > 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        int i14 = eVar.f2490q;
                        if (qVar != null) {
                            boolean z11 = z9 & qVar.f2545c;
                            int i15 = qVar.f2546d;
                            int i16 = qVar.f2547e;
                            i10 = qVar.f2543a;
                            if (eVar.f2495v != null && !eVar.g()) {
                                C0076h a3 = a(oVar, eVar, this.f1956b);
                                if (a3 != null) {
                                    if (!a3.f2507c || this.f1958d <= 0) {
                                        z10 = false;
                                    }
                                    i16 = a3.f2509e;
                                    z11 = z10;
                                } else {
                                    return;
                                }
                            }
                            i9 = i15;
                            i6 = i16;
                        } else {
                            i10 = 0;
                            i9 = 5000;
                            i6 = 100;
                        }
                        e eVar2 = this.f1955a;
                        if (pVar.j()) {
                            i11 = 0;
                        } else {
                            if (pVar.f16173d) {
                                i13 = 100;
                            } else {
                                Exception g5 = pVar.g();
                                if (g5 instanceof d) {
                                    Status status = ((d) g5).f1395a;
                                    int i17 = status.f13187a;
                                    b bVar = status.f13190d;
                                    if (bVar == null) {
                                        i13 = i17;
                                    } else {
                                        i11 = bVar.f1132b;
                                        i13 = i17;
                                    }
                                } else {
                                    i13 = HttpStatus.HTTP_SWITCHING_PROTOCOLS;
                                }
                            }
                            i11 = -1;
                        }
                        if (z9) {
                            long j9 = this.f1958d;
                            long j10 = this.f1959e;
                            long currentTimeMillis = System.currentTimeMillis();
                            i12 = (int) (SystemClock.elapsedRealtime() - j10);
                            j = currentTimeMillis;
                            j5 = j9;
                        } else {
                            j5 = 0;
                            j = 0;
                            i12 = -1;
                        }
                        C0082n nVar = new C0082n(this.f1956b, i13, i11, j5, j, (String) null, (String) null, i14, i12);
                        eVar2.getClass();
                        u uVar = new u(nVar, i10, (long) i9, i6);
                        e eVar3 = eVar2.f1917n;
                        eVar3.sendMessage(eVar3.obtainMessage(18, uVar));
                    }
                }
            }
        }
    }
}
