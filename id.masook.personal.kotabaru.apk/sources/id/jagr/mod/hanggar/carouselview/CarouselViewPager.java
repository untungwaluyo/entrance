package id.jagr.mod.hanggar.carouselview;

import C5.a;
import C5.c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;

public class CarouselViewPager extends ViewPager {

    /* renamed from: s0  reason: collision with root package name */
    public float f17569s0 = 0.0f;

    /* renamed from: t0  reason: collision with root package name */
    public final float f17570t0 = 5.0f;

    /* renamed from: u0  reason: collision with root package name */
    public final a f17571u0 = null;

    /* JADX WARNING: type inference failed for: r1v1, types: [android.widget.Scroller, C5.a, java.lang.Object] */
    public CarouselViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Class<ViewPager> cls = ViewPager.class;
        try {
            Field declaredField = cls.getDeclaredField("i");
            declaredField.setAccessible(true);
            Field declaredField2 = cls.getDeclaredField("r0");
            declaredField2.setAccessible(true);
            ? scroller = new Scroller(getContext(), (Interpolator) declaredField2.get((Object) null));
            scroller.f589a = 600;
            this.f17571u0 = scroller;
            declaredField.set(this, scroller);
        } catch (Exception unused) {
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f17569s0 = motionEvent.getX();
        } else if (action == 1) {
            if (Math.abs(this.f17569s0 - motionEvent.getX()) < this.f17570t0) {
                return true;
            }
            this.f17569s0 = 0.0f;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setTransitionVelocity(int i6) {
        this.f17571u0.f589a = i6;
    }

    public void setImageClickListener(c cVar) {
    }
}
