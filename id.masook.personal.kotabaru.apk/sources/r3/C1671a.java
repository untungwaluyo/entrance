package r3;

import android.graphics.Typeface;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.material.chip.Chip;
import y3.C1872A;
import y3.z;

/* renamed from: r3.a  reason: case insensitive filesystem */
public final class C1671a extends A1 {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f22798b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f22799c;

    public /* synthetic */ C1671a(Object obj, int i6) {
        this.f22798b = i6;
        this.f22799c = obj;
    }

    public final void w(int i6) {
        switch (this.f22798b) {
            case 0:
                return;
            default:
                C1872A a3 = (C1872A) this.f22799c;
                a3.f24384e = true;
                z zVar = (z) a3.f24385f.get();
                if (zVar != null) {
                    zVar.a();
                    return;
                }
                return;
        }
    }

    public final void x(Typeface typeface, boolean z9) {
        CharSequence charSequence;
        switch (this.f22798b) {
            case 0:
                Chip chip = (Chip) this.f22799c;
                d dVar = chip.f13899e;
                if (dVar.f22837R0) {
                    charSequence = dVar.f22811E;
                } else {
                    charSequence = chip.getText();
                }
                chip.setText(charSequence);
                chip.requestLayout();
                chip.invalidate();
                return;
            default:
                if (!z9) {
                    C1872A a3 = (C1872A) this.f22799c;
                    a3.f24384e = true;
                    z zVar = (z) a3.f24385f.get();
                    if (zVar != null) {
                        zVar.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void J(int i6) {
    }
}
