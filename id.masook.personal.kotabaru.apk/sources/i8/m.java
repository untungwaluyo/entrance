package I8;

import com.bumptech.glide.c;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;

public final class m implements F {

    /* renamed from: a  reason: collision with root package name */
    public final u f2898a;

    /* renamed from: b  reason: collision with root package name */
    public long f2899b = 0;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2900c;

    public m(u uVar) {
        k.f(uVar, "fileHandle");
        this.f2898a = uVar;
    }

    public final I G() {
        return I.f2865d;
    }

    public final void U(C0109i iVar, long j) {
        k.f(iVar, "source");
        if (!this.f2900c) {
            u uVar = this.f2898a;
            long j5 = this.f2899b;
            uVar.getClass();
            c.d(iVar.f2893b, 0, j);
            long j9 = j5 + j;
            while (j5 < j9) {
                C c9 = iVar.f2892a;
                k.c(c9);
                int min = (int) Math.min(j9 - j5, (long) (c9.f2855c - c9.f2854b));
                byte[] bArr = c9.f2853a;
                int i6 = c9.f2854b;
                synchronized (uVar) {
                    k.f(bArr, "array");
                    uVar.f2921e.seek(j5);
                    uVar.f2921e.write(bArr, i6, min);
                }
                int i9 = c9.f2854b + min;
                c9.f2854b = i9;
                long j10 = (long) min;
                j5 += j10;
                iVar.f2893b -= j10;
                if (i9 == c9.f2855c) {
                    iVar.f2892a = c9.a();
                    D.a(c9);
                }
            }
            this.f2899b += j;
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final void close() {
        if (!this.f2900c) {
            this.f2900c = true;
            u uVar = this.f2898a;
            ReentrantLock reentrantLock = uVar.f2920d;
            reentrantLock.lock();
            try {
                int i6 = uVar.f2919c - 1;
                uVar.f2919c = i6;
                if (i6 != 0 || !uVar.f2918b) {
                    reentrantLock.unlock();
                    return;
                }
                synchronized (uVar) {
                    uVar.f2921e.close();
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final void flush() {
        if (!this.f2900c) {
            u uVar = this.f2898a;
            synchronized (uVar) {
                uVar.f2921e.getFD().sync();
            }
            return;
        }
        throw new IllegalStateException("closed");
    }
}
