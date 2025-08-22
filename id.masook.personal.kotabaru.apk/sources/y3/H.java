package y3;

import android.widget.ImageButton;

public abstract class H extends ImageButton {

    /* renamed from: a  reason: collision with root package name */
    public int f24399a;

    public final void a(int i6, boolean z9) {
        super.setVisibility(i6);
        if (z9) {
            this.f24399a = i6;
        }
    }

    public final int getUserSetVisibility() {
        return this.f24399a;
    }

    public void setVisibility(int i6) {
        a(i6, true);
    }
}
