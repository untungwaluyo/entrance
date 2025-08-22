package r3;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import c0.C0428b;
import com.google.android.material.chip.Chip;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;

public final class b extends C0428b {

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ Chip f22800n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(Chip chip, Chip chip2) {
        super(chip2);
        this.f22800n = chip;
    }

    public final void c(ArrayList arrayList) {
        d dVar;
        arrayList.add(0);
        Rect rect = Chip.x;
        Chip chip = this.f22800n;
        if (chip.c() && (dVar = chip.f13899e) != null && dVar.f22823K && chip.f13902h != null) {
            arrayList.add(1);
        }
    }

    public final void f(int i6, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        CharSequence charSequence = "";
        if (i6 == 1) {
            Chip chip = this.f22800n;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfoCompat.f0(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                Context context = chip.getContext();
                if (!TextUtils.isEmpty(text)) {
                    charSequence = text;
                }
                accessibilityNodeInfoCompat.f0(context.getString(R.string.mtrl_chip_close_icon_content_description, new Object[]{charSequence}).trim());
            }
            accessibilityNodeInfoCompat.X(chip.getCloseIconTouchBoundsInt());
            accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7286i);
            accessibilityNodeInfoCompat.h0(chip.isEnabled());
            return;
        }
        accessibilityNodeInfoCompat.f0(charSequence);
        accessibilityNodeInfoCompat.X(Chip.x);
    }
}
