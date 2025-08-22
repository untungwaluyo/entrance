package p;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* renamed from: p.c  reason: case insensitive filesystem */
public final class C1517c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21762a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f21763b;

    public /* synthetic */ C1517c(ActionBarOverlayLayout actionBarOverlayLayout, int i6) {
        this.f21762a = i6;
        this.f21763b = actionBarOverlayLayout;
    }

    public final void run() {
        switch (this.f21762a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f21763b;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f6927w = actionBarOverlayLayout.f6909d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.x);
                return;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f21763b;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f6927w = actionBarOverlayLayout2.f6909d.animate().translationY((float) (-actionBarOverlayLayout2.f6909d.getHeight())).setListener(actionBarOverlayLayout2.x);
                return;
        }
    }
}
