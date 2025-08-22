package A3;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import id.masook.personal.kotabaru.R;
import j3.C1288a;
import m3.C1411a;
import p.l1;

public final class e implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f34a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f35b;

    public /* synthetic */ e(ViewGroup viewGroup, int i6) {
        this.f34a = i6;
        this.f35b = viewGroup;
    }

    public final void onLayoutChange(View view, int i6, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        C1288a aVar;
        int i16;
        ViewGroup viewGroup = this.f35b;
        switch (this.f34a) {
            case 0:
                C1411a aVar2 = (C1411a) viewGroup;
                ImageView imageView = aVar2.f62n;
                if (imageView.getVisibility() == 0 && (aVar = aVar2.f49F) != null) {
                    Rect rect = new Rect();
                    imageView.getDrawingRect(rect);
                    aVar.setBounds(rect);
                    aVar.i(imageView, (FrameLayout) null);
                    return;
                }
                return;
            default:
                SearchView searchView = (SearchView) viewGroup;
                View view2 = searchView.x;
                boolean z9 = true;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.f7046r.getPaddingLeft();
                    Rect rect2 = new Rect();
                    boolean z10 = l1.f21858a;
                    int i17 = 0;
                    if (searchView.getLayoutDirection() != 1) {
                        z9 = false;
                    }
                    if (searchView.f7033N) {
                        i17 = resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width);
                    }
                    SearchView.SearchAutoComplete searchAutoComplete = searchView.f7042p;
                    searchAutoComplete.getDropDownBackground().getPadding(rect2);
                    if (z9) {
                        i16 = -rect2.left;
                    } else {
                        i16 = paddingLeft - (rect2.left + i17);
                    }
                    searchAutoComplete.setDropDownHorizontalOffset(i16);
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect2.left) + rect2.right) + i17) - paddingLeft);
                    return;
                }
                return;
        }
    }
}
