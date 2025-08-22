package com.facetec.sdk;

import android.os.SystemClock;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

public final class rg implements rq {

    /* renamed from: d  reason: collision with root package name */
    public static int f12995d;

    /* renamed from: e  reason: collision with root package name */
    public static int f12996e;

    /* renamed from: a  reason: collision with root package name */
    private final qy f12997a;

    /* renamed from: b  reason: collision with root package name */
    private final Inflater f12998b;

    /* renamed from: c  reason: collision with root package name */
    private int f12999c = 0;

    /* renamed from: g  reason: collision with root package name */
    private final CRC32 f13000g = new CRC32();
    private final rc j;

    public rg(rq rqVar) {
        if (rqVar != null) {
            Inflater inflater = new Inflater(true);
            this.f12998b = inflater;
            qy c9 = rl.c(rqVar);
            this.f12997a = c9;
            this.j = new rc(c9, inflater);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    private static void b(String str, int i6, int i9) {
        if (i9 != i6) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", new Object[]{str, Integer.valueOf(i9), Integer.valueOf(i6)}));
        }
    }

    public final long a(qx qxVar, long j5) {
        long j9;
        qx qxVar2 = qxVar;
        long j10 = j5;
        int i6 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i6 < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j5)));
        } else if (i6 == 0) {
            return 0;
        } else {
            if (this.f12999c == 0) {
                this.f12997a.d(10);
                byte b9 = this.f12997a.c().b(3);
                boolean z9 = ((b9 >> 1) & 1) == 1;
                if (z9) {
                    d(this.f12997a.c(), 0, 10);
                }
                b("ID1ID2", 8075, this.f12997a.i());
                this.f12997a.g(8);
                if (((b9 >> 2) & 1) == 1) {
                    this.f12997a.d(2);
                    if (z9) {
                        d(this.f12997a.c(), 0, 2);
                    }
                    long h5 = (long) this.f12997a.c().h();
                    this.f12997a.d(h5);
                    if (z9) {
                        j9 = h5;
                        d(this.f12997a.c(), 0, h5);
                    } else {
                        j9 = h5;
                    }
                    this.f12997a.g(j9);
                }
                if (((b9 >> 3) & 1) == 1) {
                    long s3 = this.f12997a.s();
                    if (s3 != -1) {
                        if (z9) {
                            d(this.f12997a.c(), 0, s3 + 1);
                        }
                        this.f12997a.g(s3 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (((b9 >> 4) & 1) == 1) {
                    long s9 = this.f12997a.s();
                    if (s9 != -1) {
                        if (z9) {
                            d(this.f12997a.c(), 0, s9 + 1);
                        }
                        this.f12997a.g(s9 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (z9) {
                    b("FHCRC", this.f12997a.h(), (short) ((int) this.f13000g.getValue()));
                    this.f13000g.reset();
                }
                this.f12999c = 1;
            }
            if (this.f12999c == 1) {
                long j11 = qxVar2.f12938b;
                long a3 = this.j.a(qxVar2, j10);
                if (a3 != -1) {
                    d(qxVar, j11, a3);
                    return a3;
                }
                this.f12999c = 2;
            }
            if (this.f12999c == 2) {
                b("CRC", this.f12997a.j(), (int) this.f13000g.getValue());
                b("ISIZE", this.f12997a.j(), (int) this.f12998b.getBytesWritten());
                this.f12999c = 3;
                if (!this.f12997a.a()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1;
        }
    }

    public final void close() {
        this.j.close();
    }

    public final rn d() {
        return this.f12997a.d();
    }

    private void d(qx qxVar, long j5, long j9) {
        rj rjVar = qxVar.f12939d;
        while (true) {
            int i6 = rjVar.f13022d;
            int i9 = rjVar.f13021c;
            if (j5 < ((long) (i6 - i9))) {
                break;
            }
            j5 -= (long) (i6 - i9);
            rjVar = rjVar.j;
        }
        while (j9 > 0) {
            int i10 = (int) (((long) rjVar.f13021c) + j5);
            int min = (int) Math.min((long) (rjVar.f13022d - i10), j9);
            this.f13000g.update(rjVar.f13023e, i10, min);
            j9 -= (long) min;
            rjVar = rjVar.j;
            j5 = 0;
        }
    }

    public static int a() {
        int i6 = f12996e;
        int i9 = i6 % 9355190;
        f12996e = i6 + 1;
        if (i9 != 0) {
            return f12995d;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f12995d = elapsedRealtime;
        return elapsedRealtime;
    }
}
