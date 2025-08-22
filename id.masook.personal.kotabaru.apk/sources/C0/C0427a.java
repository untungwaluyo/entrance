package c0;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import com.google.android.material.chip.Chip;
import r3.b;

/* renamed from: c0.a  reason: case insensitive filesystem */
public final class C0427a extends AccessibilityNodeProviderCompat {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0428b f8911b;

    public C0427a(C0428b bVar) {
        this.f8911b = bVar;
    }

    public final AccessibilityNodeInfoCompat b(int i6) {
        return AccessibilityNodeInfoCompat.R(this.f8911b.e(i6));
    }

    public final AccessibilityNodeInfoCompat d(int i6) {
        int i9;
        C0428b bVar = this.f8911b;
        if (i6 == 2) {
            i9 = bVar.f8922h;
        } else {
            i9 = bVar.f8923i;
        }
        if (i9 == Integer.MIN_VALUE) {
            return null;
        }
        return b(i9);
    }

    public final boolean f(int i6, int i9, Bundle bundle) {
        int i10;
        C0428b bVar = this.f8911b;
        Chip chip = bVar.f8920f;
        if (i6 == -1) {
            return ViewCompat.R(chip, i9, bundle);
        }
        boolean z9 = true;
        if (i9 == 1) {
            return bVar.g(i6);
        }
        if (i9 == 2) {
            return bVar.a(i6);
        }
        boolean z10 = false;
        if (i9 == 64) {
            AccessibilityManager accessibilityManager = bVar.f8919e;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i10 = bVar.f8922h) != i6) {
                if (i10 != Integer.MIN_VALUE) {
                    bVar.f8922h = Integer.MIN_VALUE;
                    chip.invalidate();
                    bVar.h(i10, 65536);
                }
                bVar.f8922h = i6;
                chip.invalidate();
                bVar.h(i6, 32768);
                return z9;
            }
        } else if (i9 != 128) {
            b bVar2 = (b) bVar;
            if (i9 != 16) {
                return false;
            }
            Chip chip2 = bVar2.f22800n;
            if (i6 == 0) {
                return chip2.performClick();
            }
            if (i6 != 1) {
                return false;
            }
            chip2.playSoundEffect(0);
            View.OnClickListener onClickListener = chip2.f13902h;
            if (onClickListener != null) {
                onClickListener.onClick(chip2);
                z10 = true;
            }
            if (!chip2.f13913t) {
                return z10;
            }
            chip2.f13912s.h(1, 1);
            return z10;
        } else if (bVar.f8922h == i6) {
            bVar.f8922h = Integer.MIN_VALUE;
            chip.invalidate();
            bVar.h(i6, 65536);
            return z9;
        }
        z9 = false;
        return z9;
    }
}
