package E3;

import M.b;
import android.graphics.Paint;
import android.graphics.Path;

public final class a {

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f992i = new int[3];
    public static final float[] j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f993k = new int[4];

    /* renamed from: l  reason: collision with root package name */
    public static final float[] f994l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a  reason: collision with root package name */
    public final Paint f995a;

    /* renamed from: b  reason: collision with root package name */
    public final Paint f996b;

    /* renamed from: c  reason: collision with root package name */
    public final Paint f997c;

    /* renamed from: d  reason: collision with root package name */
    public int f998d;

    /* renamed from: e  reason: collision with root package name */
    public int f999e;

    /* renamed from: f  reason: collision with root package name */
    public int f1000f;

    /* renamed from: g  reason: collision with root package name */
    public final Path f1001g = new Path();

    /* renamed from: h  reason: collision with root package name */
    public final Paint f1002h;

    public a() {
        Paint paint = new Paint();
        this.f1002h = paint;
        this.f995a = new Paint();
        this.f998d = b.d(-16777216, 68);
        this.f999e = b.d(-16777216, 20);
        this.f1000f = b.d(-16777216, 0);
        this.f995a.setColor(this.f998d);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f996b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f997c = new Paint(paint2);
    }
}
