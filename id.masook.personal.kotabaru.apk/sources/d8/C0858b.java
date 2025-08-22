package d8;

import A1.c;
import W7.a;
import a8.C0273c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

/* renamed from: d8.b  reason: case insensitive filesystem */
public final class C0858b implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public int f15777a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f15778b;

    /* renamed from: c  reason: collision with root package name */
    public int f15779c;

    /* renamed from: d  reason: collision with root package name */
    public C0273c f15780d;

    /* renamed from: e  reason: collision with root package name */
    public int f15781e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ c f15782f;

    public C0858b(c cVar) {
        this.f15782f = cVar;
        cVar.getClass();
        int length = cVar.f15783a.length();
        if (length >= 0) {
            length = length >= 0 ? 0 : length;
            this.f15778b = length;
            this.f15779c = length;
            return;
        }
        throw new IllegalArgumentException(c.g(length, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [a8.c, a8.a] */
    /* JADX WARNING: type inference failed for: r0v8, types: [a8.c, a8.a] */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0018, code lost:
        if (r6 < r3) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.f15779c
            r1 = 0
            if (r0 >= 0) goto L_0x000b
            r7.f15777a = r1
            r0 = 0
            r7.f15780d = r0
            goto L_0x007b
        L_0x000b:
            d8.c r2 = r7.f15782f
            int r3 = r2.f15784b
            r4 = -1
            r5 = 1
            if (r3 <= 0) goto L_0x001a
            int r6 = r7.f15781e
            int r6 = r6 + r5
            r7.f15781e = r6
            if (r6 >= r3) goto L_0x0022
        L_0x001a:
            java.lang.CharSequence r3 = r2.f15783a
            int r3 = r3.length()
            if (r0 <= r3) goto L_0x0034
        L_0x0022:
            a8.c r0 = new a8.c
            int r1 = r7.f15778b
            java.lang.CharSequence r2 = r2.f15783a
            int r2 = d8.l.H(r2)
            r0.<init>(r1, r2, r5)
            r7.f15780d = r0
            r7.f15779c = r4
            goto L_0x0079
        L_0x0034:
            V7.p r0 = r2.f15785c
            java.lang.CharSequence r3 = r2.f15783a
            int r6 = r7.f15779c
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.invoke(r3, r6)
            H7.g r0 = (H7.g) r0
            if (r0 != 0) goto L_0x0058
            a8.c r0 = new a8.c
            int r1 = r7.f15778b
            java.lang.CharSequence r2 = r2.f15783a
            int r2 = d8.l.H(r2)
            r0.<init>(r1, r2, r5)
            r7.f15780d = r0
            r7.f15779c = r4
            goto L_0x0079
        L_0x0058:
            java.lang.Object r2 = r0.f2047a
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f2048b
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.f15778b
            a8.c r3 = l1.C1393f.x(r3, r2)
            r7.f15780d = r3
            int r2 = r2 + r0
            r7.f15778b = r2
            if (r0 != 0) goto L_0x0076
            r1 = 1
        L_0x0076:
            int r2 = r2 + r1
            r7.f15779c = r2
        L_0x0079:
            r7.f15777a = r5
        L_0x007b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.C0858b.a():void");
    }

    public final boolean hasNext() {
        if (this.f15777a == -1) {
            a();
        }
        if (this.f15777a == 1) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (this.f15777a == -1) {
            a();
        }
        if (this.f15777a != 0) {
            C0273c cVar = this.f15780d;
            k.d(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f15780d = null;
            this.f15777a = -1;
            return cVar;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
