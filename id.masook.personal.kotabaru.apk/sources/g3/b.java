package G3;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.sidesheet.SideSheetBehavior;

public final /* synthetic */ class b implements AccessibilityViewCommand {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f1409a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1410b;

    public /* synthetic */ b(SideSheetBehavior sideSheetBehavior, int i6) {
        this.f1409a = sideSheetBehavior;
        this.f1410b = i6;
    }

    public final boolean a(View view) {
        this.f1409a.v(this.f1410b);
        return true;
    }
}
