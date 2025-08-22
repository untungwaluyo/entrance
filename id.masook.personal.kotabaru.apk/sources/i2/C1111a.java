package i2;

import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* renamed from: i2.a  reason: case insensitive filesystem */
public final class C1111a {

    /* renamed from: a  reason: collision with root package name */
    public final int f17423a;

    /* renamed from: b  reason: collision with root package name */
    public final CharSequence f17424b;

    /* renamed from: c  reason: collision with root package name */
    public final Drawable[] f17425c;

    public C1111a(int i6, CharSequence charSequence, Drawable[] drawableArr) {
        this.f17423a = i6;
        this.f17424b = charSequence;
        this.f17425c = drawableArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (i2.C1111a) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof i2.C1111a
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            i2.a r5 = (i2.C1111a) r5
            int r1 = r5.f17423a
            int r3 = r4.f17423a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            java.lang.CharSequence r1 = r4.f17424b
            java.lang.CharSequence r3 = r5.f17424b
            boolean r1 = kotlin.jvm.internal.k.a(r1, r3)
            if (r1 != 0) goto L_0x001e
            return r2
        L_0x001e:
            android.graphics.drawable.Drawable[] r1 = r4.f17425c
            android.graphics.drawable.Drawable[] r5 = r5.f17425c
            boolean r5 = kotlin.jvm.internal.k.a(r1, r5)
            if (r5 != 0) goto L_0x0029
            return r2
        L_0x0029:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.C1111a.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = this.f17424b.hashCode();
        return Arrays.hashCode(this.f17425c) + ((hashCode + (this.f17423a * 31)) * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.f17425c);
        return "InitialState(initialWidth=" + this.f17423a + ", initialText=" + this.f17424b + ", compoundDrawables=" + arrays + ")";
    }
}
