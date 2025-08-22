package G5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.PictureDrawable;

public final class h extends PictureDrawable {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f1492e = 0;

    /* renamed from: a  reason: collision with root package name */
    public float f1493a;

    /* renamed from: b  reason: collision with root package name */
    public float f1494b;

    /* renamed from: c  reason: collision with root package name */
    public float f1495c;

    /* renamed from: d  reason: collision with root package name */
    public int f1496d;

    static {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
    }

    public final void draw(Canvas canvas) {
        System.currentTimeMillis();
        Picture picture = getPicture();
        if (picture != null) {
            Rect bounds = getBounds();
            if (canvas != null) {
                if (this.f1496d != 255) {
                    canvas.saveLayerAlpha(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight(), this.f1496d);
                } else {
                    canvas.save();
                }
                canvas.clipRect(bounds);
                canvas.translate((float) bounds.left, (float) bounds.top);
                canvas.scale(this.f1493a, this.f1494b, 0.0f, 0.0f);
                canvas.drawPicture(picture);
                canvas.restore();
            }
        }
        String str = a.f1429b;
    }

    public final int getAlpha() {
        return this.f1496d;
    }

    public final void setAlpha(int i6) {
        this.f1496d = i6;
        invalidateSelf();
    }

    public final void setBounds(int i6, int i9, int i10, int i11) {
        Picture picture = getPicture();
        this.f1493a = ((float) (i10 - i6)) / ((float) picture.getWidth());
        this.f1494b = ((float) (i11 - i9)) / ((float) picture.getHeight());
        super.setBounds(i6, i9, i10, i11);
    }
}
