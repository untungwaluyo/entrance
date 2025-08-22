package q1;

import B1.g;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;

/* renamed from: q1.a  reason: case insensitive filesystem */
public final class C1603a extends Paint {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22319a;

    public /* synthetic */ C1603a() {
        this.f22319a = 0;
    }

    public void setAlpha(int i6) {
        switch (this.f22319a) {
            case 0:
                if (Build.VERSION.SDK_INT < 30) {
                    setColor((g.c(i6) << 24) | (getColor() & 16777215));
                    return;
                }
                super.setAlpha(g.c(i6));
                return;
            default:
                super.setAlpha(i6);
                return;
        }
    }

    public void setTextLocales(LocaleList localeList) {
        switch (this.f22319a) {
            case 0:
                return;
            default:
                super.setTextLocales(localeList);
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1603a(int i6, int i9) {
        super(i6);
        this.f22319a = i9;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1603a(PorterDuff.Mode mode) {
        super(1);
        this.f22319a = 0;
        setXfermode(new PorterDuffXfermode(mode));
    }

    private final void a(LocaleList localeList) {
    }
}
