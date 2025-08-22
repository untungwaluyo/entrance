package E;

import B.d;

public final class a extends c {

    /* renamed from: h  reason: collision with root package name */
    public int f679h;

    /* renamed from: i  reason: collision with root package name */
    public int f680i;
    public B.a j;

    public boolean getAllowsGoneWidget() {
        return this.j.f163t0;
    }

    public int getMargin() {
        return this.j.f164u0;
    }

    public int getType() {
        return this.f679h;
    }

    public final void h(d dVar, boolean z9) {
        int i6 = this.f679h;
        this.f680i = i6;
        if (z9) {
            if (i6 == 5) {
                this.f680i = 1;
            } else if (i6 == 6) {
                this.f680i = 0;
            }
        } else if (i6 == 5) {
            this.f680i = 0;
        } else if (i6 == 6) {
            this.f680i = 1;
        }
        if (dVar instanceof B.a) {
            ((B.a) dVar).f162s0 = this.f680i;
        }
    }

    public void setAllowsGoneWidget(boolean z9) {
        this.j.f163t0 = z9;
    }

    public void setDpMargin(int i6) {
        this.j.f164u0 = (int) ((((float) i6) * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i6) {
        this.j.f164u0 = i6;
    }

    public void setType(int i6) {
        this.f679h = i6;
    }
}
