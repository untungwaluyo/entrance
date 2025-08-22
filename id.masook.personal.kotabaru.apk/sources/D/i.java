package d;

import A3.u;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.ComponentActivity;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;

public final class i implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* renamed from: a  reason: collision with root package name */
    public final long f15483a = (SystemClock.uptimeMillis() + ((long) 10000));

    /* renamed from: b  reason: collision with root package name */
    public Runnable f15484b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f15485c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f15486d;

    public i(ComponentActivity componentActivity) {
        this.f15486d = componentActivity;
    }

    public final void a(View view) {
        if (!this.f15485c) {
            this.f15485c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    public final void execute(Runnable runnable) {
        k.f(runnable, "runnable");
        this.f15484b = runnable;
        View decorView = this.f15486d.getWindow().getDecorView();
        k.e(decorView, "window.decorView");
        if (!this.f15485c) {
            decorView.postOnAnimation(new u((Object) this, 19));
        } else if (k.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    public final void onDraw() {
        boolean z9;
        Runnable runnable = this.f15484b;
        if (runnable != null) {
            runnable.run();
            this.f15484b = null;
            m mVar = (m) this.f15486d.f6830g.getValue();
            synchronized (mVar.f15501b) {
                z9 = mVar.f15502c;
            }
            if (z9) {
                this.f15485c = false;
                this.f15486d.getWindow().getDecorView().post(this);
            }
        } else if (SystemClock.uptimeMillis() > this.f15483a) {
            this.f15485c = false;
            this.f15486d.getWindow().getDecorView().post(this);
        }
    }

    public final void run() {
        this.f15486d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
