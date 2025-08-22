package X0;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;

/* renamed from: X0.b  reason: case insensitive filesystem */
public final class C0245b extends Property {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6301a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0245b(Class cls, String str, int i6) {
        super(cls, str);
        this.f6301a = i6;
    }

    public final Object get(Object obj) {
        switch (this.f6301a) {
            case 0:
                C0248e eVar = (C0248e) obj;
                return null;
            case 1:
                C0248e eVar2 = (C0248e) obj;
                return null;
            case 2:
                View view = (View) obj;
                return null;
            case 3:
                View view2 = (View) obj;
                return null;
            case 4:
                View view3 = (View) obj;
                return null;
            case 5:
                return Float.valueOf(x.f6369a.i((View) obj));
            case 6:
                return ((View) obj).getClipBounds();
            default:
                return Float.valueOf(((SwitchCompat) obj).f7104z);
        }
    }

    public final void set(Object obj, Object obj2) {
        switch (this.f6301a) {
            case 0:
                C0248e eVar = (C0248e) obj;
                PointF pointF = (PointF) obj2;
                eVar.getClass();
                eVar.f6304a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                eVar.f6305b = round;
                int i6 = eVar.f6309f + 1;
                eVar.f6309f = i6;
                if (i6 == eVar.f6310g) {
                    x.a(eVar.f6308e, eVar.f6304a, round, eVar.f6306c, eVar.f6307d);
                    eVar.f6309f = 0;
                    eVar.f6310g = 0;
                    return;
                }
                return;
            case 1:
                C0248e eVar2 = (C0248e) obj;
                PointF pointF2 = (PointF) obj2;
                eVar2.getClass();
                eVar2.f6306c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                eVar2.f6307d = round2;
                int i9 = eVar2.f6310g + 1;
                eVar2.f6310g = i9;
                if (eVar2.f6309f == i9) {
                    x.a(eVar2.f6308e, eVar2.f6304a, eVar2.f6305b, eVar2.f6306c, round2);
                    eVar2.f6309f = 0;
                    eVar2.f6310g = 0;
                    return;
                }
                return;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                x.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                return;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                x.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                return;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                x.a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                return;
            case 5:
                float floatValue = ((Float) obj2).floatValue();
                x.f6369a.l((View) obj, floatValue);
                return;
            case 6:
                ((View) obj).setClipBounds((Rect) obj2);
                return;
            default:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                return;
        }
    }
}
