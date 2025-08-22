package com.facetec.sdk;

import android.os.SystemClock;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public final class rc implements rq {

    /* renamed from: a  reason: collision with root package name */
    public static int f12982a;

    /* renamed from: b  reason: collision with root package name */
    public static int f12983b;

    /* renamed from: c  reason: collision with root package name */
    private final qy f12984c;

    /* renamed from: d  reason: collision with root package name */
    private final Inflater f12985d;

    /* renamed from: e  reason: collision with root package name */
    private int f12986e;

    /* renamed from: h  reason: collision with root package name */
    private boolean f12987h;

    public rc(qy qyVar, Inflater inflater) {
        if (qyVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.f12984c = qyVar;
            this.f12985d = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    private void e() {
        int i6 = this.f12986e;
        if (i6 != 0) {
            int remaining = i6 - this.f12985d.getRemaining();
            this.f12986e -= remaining;
            this.f12984c.g((long) remaining);
        }
    }

    public final long a(qx qxVar, long j) {
        rj e9;
        int i6 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i6 < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        } else if (this.f12987h) {
            throw new IllegalStateException("closed");
        } else if (i6 == 0) {
            return 0;
        } else {
            while (true) {
                boolean z9 = false;
                if (this.f12985d.needsInput()) {
                    e();
                    if (this.f12985d.getRemaining() != 0) {
                        throw new IllegalStateException("?");
                    } else if (this.f12984c.a()) {
                        z9 = true;
                    } else {
                        rj rjVar = this.f12984c.c().f12939d;
                        int i9 = rjVar.f13022d;
                        int i10 = rjVar.f13021c;
                        int i11 = i9 - i10;
                        this.f12986e = i11;
                        this.f12985d.setInput(rjVar.f13023e, i10, i11);
                    }
                }
                try {
                    e9 = qxVar.e(1);
                    int inflate = this.f12985d.inflate(e9.f13023e, e9.f13022d, (int) Math.min(j, (long) (8192 - e9.f13022d)));
                    if (inflate > 0) {
                        e9.f13022d += inflate;
                        long j5 = (long) inflate;
                        qxVar.f12938b += j5;
                        return j5;
                    } else if (this.f12985d.finished()) {
                        break;
                    } else if (this.f12985d.needsDictionary()) {
                        break;
                    } else if (z9) {
                        throw new EOFException("source exhausted prematurely");
                    }
                } catch (DataFormatException e10) {
                    throw new IOException(e10);
                }
            }
            e();
            if (e9.f13021c != e9.f13022d) {
                return -1;
            }
            qxVar.f12939d = e9.d();
            ri.c(e9);
            return -1;
        }
    }

    public final void close() {
        if (!this.f12987h) {
            this.f12985d.end();
            this.f12987h = true;
            this.f12984c.close();
        }
    }

    public final rn d() {
        return this.f12984c.d();
    }

    public static int a() {
        int i6 = f12983b;
        int i9 = i6 % 5128715;
        f12983b = i6 + 1;
        if (i9 != 0) {
            return f12982a;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f12982a = elapsedRealtime;
        return elapsedRealtime;
    }
}
