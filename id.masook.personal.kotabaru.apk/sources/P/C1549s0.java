package p;

/* renamed from: p.s0  reason: case insensitive filesystem */
public final class C1549s0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21896a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1555v0 f21897b;

    public /* synthetic */ C1549s0(C1555v0 v0Var, int i6) {
        this.f21896a = i6;
        this.f21897b = v0Var;
    }

    public final void run() {
        switch (this.f21896a) {
            case 0:
                C1536l0 l0Var = this.f21897b.f21913c;
                if (l0Var != null) {
                    l0Var.setListSelectionHidden(true);
                    l0Var.requestLayout();
                    return;
                }
                return;
            default:
                C1555v0 v0Var = this.f21897b;
                C1536l0 l0Var2 = v0Var.f21913c;
                if (l0Var2 != null && l0Var2.isAttachedToWindow() && v0Var.f21913c.getCount() > v0Var.f21913c.getChildCount() && v0Var.f21913c.getChildCount() <= v0Var.f21922m) {
                    v0Var.f21934z.setInputMethodMode(2);
                    v0Var.c();
                    return;
                }
                return;
        }
    }
}
