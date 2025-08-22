package io.sentry.cache.tape;

import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class h implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public int f18873a = 0;

    /* renamed from: b  reason: collision with root package name */
    public long f18874b;

    /* renamed from: c  reason: collision with root package name */
    public int f18875c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i f18876d;

    public h(i iVar) {
        this.f18876d = iVar;
        this.f18874b = iVar.f18882e.f18871a;
        this.f18875c = iVar.f18885h;
    }

    public final boolean hasNext() {
        i iVar = this.f18876d;
        if (iVar.j) {
            throw new IllegalStateException("closed");
        } else if (iVar.f18885h != this.f18875c) {
            throw new ConcurrentModificationException();
        } else if (this.f18873a != iVar.f18881d) {
            return true;
        } else {
            return false;
        }
    }

    public final Object next() {
        byte[] bArr = i.f18877k;
        i iVar = this.f18876d;
        if (iVar.j) {
            throw new IllegalStateException("closed");
        } else if (iVar.f18885h == this.f18875c) {
            int i6 = iVar.f18881d;
            if (i6 == 0) {
                throw new NoSuchElementException();
            } else if (this.f18873a < i6) {
                try {
                    g b9 = iVar.b(this.f18874b);
                    int i9 = b9.f18872b;
                    long j = b9.f18871a;
                    byte[] bArr2 = new byte[i9];
                    long j5 = j + 4;
                    long s02 = iVar.s0(j5);
                    this.f18874b = s02;
                    if (!iVar.q0(i9, s02, bArr2)) {
                        this.f18873a = iVar.f18881d;
                        return bArr;
                    }
                    this.f18874b = iVar.s0(j5 + ((long) i9));
                    this.f18873a++;
                    return bArr2;
                } catch (IOException e9) {
                    throw e9;
                } catch (OutOfMemoryError unused) {
                    iVar.p0();
                    this.f18873a = iVar.f18881d;
                    return bArr;
                }
            } else {
                throw new NoSuchElementException();
            }
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public final void remove() {
        i iVar = this.f18876d;
        if (iVar.f18885h != this.f18875c) {
            throw new ConcurrentModificationException();
        } else if (iVar.f18881d == 0) {
            throw new NoSuchElementException();
        } else if (this.f18873a == 1) {
            iVar.n0(1);
            this.f18875c = iVar.f18885h;
            this.f18873a--;
        } else {
            throw new UnsupportedOperationException("Removal is only permitted from the head.");
        }
    }
}
