package j4;

import A1.c;

public final class h {

    /* renamed from: c  reason: collision with root package name */
    public static final h f19685c = new h(0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f19686a;

    /* renamed from: b  reason: collision with root package name */
    public final int f19687b;

    public h(int i6, int i9) {
        this.f19686a = i6;
        this.f19687b = i9;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(h.class.getSimpleName());
        sb.append("[position = ");
        sb.append(this.f19686a);
        sb.append(", length = ");
        return c.l(sb, this.f19687b, "]");
    }
}
