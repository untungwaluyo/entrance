package p3;

import H0.W;
import M.b;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: p3.b  reason: case insensitive filesystem */
public final class C1583b extends W {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f22186a;

    /* renamed from: b  reason: collision with root package name */
    public final List f22187b = Collections.unmodifiableList(new ArrayList());

    public C1583b() {
        Paint paint = new Paint();
        this.f22186a = paint;
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    public final void b(Canvas canvas, RecyclerView recyclerView) {
        Paint paint = this.f22186a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        for (C1585d dVar : this.f22187b) {
            dVar.getClass();
            ThreadLocal threadLocal = b.f3875a;
            float f9 = 1.0f - 0.0f;
            paint.setColor(Color.argb((int) ((((float) Color.alpha(-16776961)) * 0.0f) + (((float) Color.alpha(-65281)) * f9)), (int) ((((float) Color.red(-16776961)) * 0.0f) + (((float) Color.red(-65281)) * f9)), (int) ((((float) Color.green(-16776961)) * 0.0f) + (((float) Color.green(-65281)) * f9)), (int) ((((float) Color.blue(-16776961)) * 0.0f) + (((float) Color.blue(-65281)) * f9))));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).B0()) {
                canvas.drawLine(0.0f, (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).f13895q.f(), 0.0f, (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).f13895q.b(), paint);
            } else {
                canvas.drawLine((float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).f13895q.c(), 0.0f, (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).f13895q.d(), 0.0f, paint);
            }
        }
    }
}
