package T;

public final class a {

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f5400e = new byte[1792];

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f5401a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5402b;

    /* renamed from: c  reason: collision with root package name */
    public int f5403c;

    /* renamed from: d  reason: collision with root package name */
    public char f5404d;

    static {
        for (int i6 = 0; i6 < 1792; i6++) {
            f5400e[i6] = Character.getDirectionality(i6);
        }
    }

    public a(CharSequence charSequence) {
        this.f5401a = charSequence;
        this.f5402b = charSequence.length();
    }

    public final byte a() {
        CharSequence charSequence = this.f5401a;
        char charAt = charSequence.charAt(this.f5403c - 1);
        this.f5404d = charAt;
        if (Character.isLowSurrogate(charAt)) {
            int codePointBefore = Character.codePointBefore(charSequence, this.f5403c);
            this.f5403c -= Character.charCount(codePointBefore);
            return Character.getDirectionality(codePointBefore);
        }
        this.f5403c--;
        char c9 = this.f5404d;
        if (c9 < 1792) {
            return f5400e[c9];
        }
        return Character.getDirectionality(c9);
    }
}
