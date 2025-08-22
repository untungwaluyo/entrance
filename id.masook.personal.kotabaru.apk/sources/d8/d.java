package d8;

import W7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

public final class d implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public final String f15786a;

    /* renamed from: b  reason: collision with root package name */
    public int f15787b;

    /* renamed from: c  reason: collision with root package name */
    public int f15788c;

    /* renamed from: d  reason: collision with root package name */
    public int f15789d;

    /* renamed from: e  reason: collision with root package name */
    public int f15790e;

    public d(String str) {
        k.f(str, "string");
        this.f15786a = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0041, code lost:
        r1 = r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean hasNext() {
        /*
            r9 = this;
            int r0 = r9.f15787b
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x000a
            if (r0 != r2) goto L_0x0009
            r1 = 1
        L_0x0009:
            return r1
        L_0x000a:
            int r0 = r9.f15790e
            r3 = 2
            if (r0 >= 0) goto L_0x0012
            r9.f15787b = r3
            return r1
        L_0x0012:
            java.lang.String r0 = r9.f15786a
            int r1 = r0.length()
            int r4 = r9.f15788c
            int r5 = r0.length()
        L_0x001e:
            if (r4 >= r5) goto L_0x0043
            char r6 = r0.charAt(r4)
            r7 = 13
            r8 = 10
            if (r6 == r8) goto L_0x002f
            if (r6 == r7) goto L_0x002f
            int r4 = r4 + 1
            goto L_0x001e
        L_0x002f:
            if (r6 != r7) goto L_0x0040
            int r1 = r4 + 1
            int r5 = r0.length()
            if (r1 >= r5) goto L_0x0040
            char r0 = r0.charAt(r1)
            if (r0 != r8) goto L_0x0040
            goto L_0x0041
        L_0x0040:
            r3 = 1
        L_0x0041:
            r1 = r4
            goto L_0x0044
        L_0x0043:
            r3 = -1
        L_0x0044:
            r9.f15787b = r2
            r9.f15790e = r3
            r9.f15789d = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.d.hasNext():boolean");
    }

    public final Object next() {
        if (hasNext()) {
            this.f15787b = 0;
            int i6 = this.f15789d;
            int i9 = this.f15788c;
            this.f15788c = this.f15790e + i6;
            return this.f15786a.subSequence(i9, i6).toString();
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
