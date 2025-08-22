package F3;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import de.hdodenhof.circleimageview.CircleImageView;
import r3.d;

public final class x extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1289a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1290b;

    public /* synthetic */ x(Object obj, int i6) {
        this.f1289a = i6;
        this.f1290b = obj;
    }

    public final void getOutline(View view, Outline outline) {
        switch (this.f1289a) {
            case 0:
                y yVar = (y) this.f1290b;
                if (yVar.f1286c != null && !yVar.f1287d.isEmpty()) {
                    RectF rectF = yVar.f1287d;
                    outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, yVar.f1292g);
                    return;
                }
                return;
            case 1:
                Path path = ((z) this.f1290b).f1288e;
                if (!path.isEmpty()) {
                    outline.setPath(path);
                    return;
                }
                return;
            case 2:
                d dVar = ((Chip) this.f1290b).f13899e;
                if (dVar != null) {
                    dVar.getOutline(outline);
                    return;
                } else {
                    outline.setAlpha(0.0f);
                    return;
                }
            default:
                CircleImageView circleImageView = (CircleImageView) this.f1290b;
                if (circleImageView.f15827t) {
                    ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                    return;
                }
                Rect rect = new Rect();
                circleImageView.f15810b.roundOut(rect);
                outline.setRoundRect(rect, ((float) rect.width()) / 2.0f);
                return;
        }
    }
}
