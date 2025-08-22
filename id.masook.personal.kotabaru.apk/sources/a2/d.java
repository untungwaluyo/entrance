package a2;

import G.f;
import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;

public final class d {

    /* renamed from: d  reason: collision with root package name */
    public static Integer f6693d;

    /* renamed from: a  reason: collision with root package name */
    public final ImageView f6694a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f6695b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public f f6696c;

    public d(ImageView imageView) {
        this.f6694a = imageView;
    }

    public final int a(int i6, int i9, int i10) {
        int i11 = i9 - i10;
        if (i11 > 0) {
            return i11;
        }
        int i12 = i6 - i10;
        if (i12 > 0) {
            return i12;
        }
        ImageView imageView = this.f6694a;
        if (imageView.isLayoutRequested() || i9 != -2) {
            return 0;
        }
        Log.isLoggable("ViewTarget", 4);
        Context context = imageView.getContext();
        if (f6693d == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            d2.f.c(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f6693d = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f6693d.intValue();
    }
}
