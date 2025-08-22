package J1;

public final class u implements Appendable {

    /* renamed from: a  reason: collision with root package name */
    public final Appendable f3090a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3091b = true;

    public u(Appendable appendable) {
        this.f3090a = appendable;
    }

    public final Appendable append(char c9) {
        boolean z9 = this.f3091b;
        Appendable appendable = this.f3090a;
        boolean z10 = false;
        if (z9) {
            this.f3091b = false;
            appendable.append("  ");
        }
        if (c9 == 10) {
            z10 = true;
        }
        this.f3091b = z10;
        appendable.append(c9);
        return this;
    }

    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    public final Appendable append(CharSequence charSequence, int i6, int i9) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z9 = this.f3091b;
        Appendable appendable = this.f3090a;
        boolean z10 = false;
        if (z9) {
            this.f3091b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i9 - 1) == 10) {
            z10 = true;
        }
        this.f3091b = z10;
        appendable.append(charSequence, i6, i9);
        return this;
    }
}
