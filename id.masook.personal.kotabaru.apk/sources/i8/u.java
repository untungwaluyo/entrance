package I8;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

public final class u implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2917a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2918b;

    /* renamed from: c  reason: collision with root package name */
    public int f2919c;

    /* renamed from: d  reason: collision with root package name */
    public final ReentrantLock f2920d = new ReentrantLock();

    /* renamed from: e  reason: collision with root package name */
    public final RandomAccessFile f2921e;

    public u(boolean z9, RandomAccessFile randomAccessFile) {
        this.f2917a = z9;
        this.f2921e = randomAccessFile;
    }

    /* JADX INFO: finally extract failed */
    public static m a(u uVar) {
        if (uVar.f2917a) {
            ReentrantLock reentrantLock = uVar.f2920d;
            reentrantLock.lock();
            try {
                if (!uVar.f2918b) {
                    uVar.f2919c++;
                    reentrantLock.unlock();
                    return new m(uVar);
                }
                throw new IllegalStateException("closed");
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } else {
            throw new IllegalStateException("file handle is read-only");
        }
    }

    public final long b() {
        long length;
        ReentrantLock reentrantLock = this.f2920d;
        reentrantLock.lock();
        try {
            if (!this.f2918b) {
                synchronized (this) {
                    length = this.f2921e.length();
                }
                return length;
            }
            throw new IllegalStateException("closed");
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void close() {
        ReentrantLock reentrantLock = this.f2920d;
        reentrantLock.lock();
        try {
            if (!this.f2918b) {
                this.f2918b = true;
                if (this.f2919c != 0) {
                    reentrantLock.unlock();
                    return;
                }
                reentrantLock.unlock();
                synchronized (this) {
                    this.f2921e.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final n e(long j) {
        ReentrantLock reentrantLock = this.f2920d;
        reentrantLock.lock();
        try {
            if (!this.f2918b) {
                this.f2919c++;
                reentrantLock.unlock();
                return new n(this, j);
            }
            throw new IllegalStateException("closed");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (this.f2917a) {
            ReentrantLock reentrantLock = this.f2920d;
            reentrantLock.lock();
            try {
                if (!this.f2918b) {
                    synchronized (this) {
                        this.f2921e.getFD().sync();
                    }
                    return;
                }
                throw new IllegalStateException("closed");
            } finally {
                reentrantLock.unlock();
            }
        } else {
            throw new IllegalStateException("file handle is read-only");
        }
    }
}
