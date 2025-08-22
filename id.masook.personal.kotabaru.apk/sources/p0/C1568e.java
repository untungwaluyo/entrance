package p0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import b3.C0403z;
import g6.V;

/* renamed from: p0.e  reason: case insensitive filesystem */
public final class C1568e implements KeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final KeyListener f21954a;

    /* renamed from: b  reason: collision with root package name */
    public final C0403z f21955b;

    public C1568e(KeyListener keyListener) {
        C0403z zVar = new C0403z(27);
        this.f21954a = keyListener;
        this.f21955b = zVar;
    }

    public final void clearMetaKeyState(View view, Editable editable, int i6) {
        this.f21954a.clearMetaKeyState(view, editable, i6);
    }

    public final int getInputType() {
        return this.f21954a.getInputType();
    }

    public final boolean onKeyDown(View view, Editable editable, int i6, KeyEvent keyEvent) {
        boolean z9;
        boolean z10;
        this.f21955b.getClass();
        if (i6 == 67) {
            z9 = V.M(editable, keyEvent, false);
        } else if (i6 != 112) {
            z9 = false;
        } else {
            z9 = V.M(editable, keyEvent, true);
        }
        if (z9) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || this.f21954a.onKeyDown(view, editable, i6, keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f21954a.onKeyOther(view, editable, keyEvent);
    }

    public final boolean onKeyUp(View view, Editable editable, int i6, KeyEvent keyEvent) {
        return this.f21954a.onKeyUp(view, editable, i6, keyEvent);
    }
}
