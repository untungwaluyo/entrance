package E2;

import N2.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import f3.C0939p;
import g6.V;
import h.C1014a;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p.C1524f0;
import p.U0;
import p.r;
import w.C1807a;

public final class q {

    /* renamed from: e  reason: collision with root package name */
    public static q f984e;

    /* renamed from: a  reason: collision with root package name */
    public int f985a = 0;

    /* renamed from: b  reason: collision with root package name */
    public Object f986b;

    /* renamed from: c  reason: collision with root package name */
    public Object f987c;

    /* renamed from: d  reason: collision with root package name */
    public Object f988d;

    public q(ImageView imageView) {
        this.f986b = imageView;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [E2.q, java.lang.Object] */
    public static synchronized q d(Context context) {
        q qVar;
        synchronized (q.class) {
            try {
                if (f984e == null) {
                    ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new a("MessengerIpcClient")));
                    ? obj = new Object();
                    obj.f988d = new n(obj);
                    obj.f985a = 1;
                    obj.f987c = unconfigurableScheduledExecutorService;
                    obj.f986b = context.getApplicationContext();
                    f984e = obj;
                }
                qVar = f984e;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return qVar;
    }

    public void a() {
        ImageView imageView = (ImageView) this.f986b;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            C1524f0.a(drawable);
        }
        if (drawable != null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 <= 21 && i6 == 21) {
                if (((U0) this.f988d) == null) {
                    this.f988d = new Object();
                }
                U0 u02 = (U0) this.f988d;
                u02.f21732c = null;
                u02.f21731b = false;
                u02.f21733d = null;
                u02.f21730a = false;
                ColorStateList imageTintList = imageView.getImageTintList();
                if (imageTintList != null) {
                    u02.f21731b = true;
                    u02.f21732c = imageTintList;
                }
                PorterDuff.Mode imageTintMode = imageView.getImageTintMode();
                if (imageTintMode != null) {
                    u02.f21730a = true;
                    u02.f21733d = imageTintMode;
                }
                if (u02.f21731b || u02.f21730a) {
                    r.e(drawable, u02, imageView.getDrawableState());
                    return;
                }
            }
            U0 u03 = (U0) this.f987c;
            if (u03 != null) {
                r.e(drawable, u03, imageView.getDrawableState());
            }
        }
    }

    public void b(AttributeSet attributeSet, int i6) {
        Drawable drawable;
        Drawable drawable2;
        ImageView imageView = (ImageView) this.f986b;
        Context context = imageView.getContext();
        int[] iArr = C1014a.f16810f;
        V X2 = V.X(context, attributeSet, iArr, i6);
        ViewCompat.a0(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) X2.f16483c, i6, 0);
        try {
            Drawable drawable3 = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) X2.f16483c;
            if (drawable3 == null) {
                int resourceId = typedArray.getResourceId(1, -1);
                if (!(resourceId == -1 || (drawable3 = C1807a.n(imageView.getContext(), resourceId)) == null)) {
                    imageView.setImageDrawable(drawable3);
                }
            }
            if (drawable3 != null) {
                C1524f0.a(drawable3);
            }
            if (typedArray.hasValue(2)) {
                ColorStateList P9 = X2.P(2);
                int i9 = Build.VERSION.SDK_INT;
                imageView.setImageTintList(P9);
                if (!(i9 != 21 || (drawable2 = imageView.getDrawable()) == null || imageView.getImageTintList() == null)) {
                    if (drawable2.isStateful()) {
                        drawable2.setState(imageView.getDrawableState());
                    }
                    imageView.setImageDrawable(drawable2);
                }
            }
            if (typedArray.hasValue(3)) {
                PorterDuff.Mode c9 = C1524f0.c(typedArray.getInt(3, -1), (PorterDuff.Mode) null);
                int i10 = Build.VERSION.SDK_INT;
                imageView.setImageTintMode(c9);
                if (!(i10 != 21 || (drawable = imageView.getDrawable()) == null || imageView.getImageTintList() == null)) {
                    if (drawable.isStateful()) {
                        drawable.setState(imageView.getDrawableState());
                    }
                    imageView.setImageDrawable(drawable);
                }
            }
            X2.Z();
        } catch (Throwable th) {
            X2.Z();
            throw th;
        }
    }

    public void c(int i6) {
        ImageView imageView = (ImageView) this.f986b;
        if (i6 != 0) {
            Drawable n5 = C1807a.n(imageView.getContext(), i6);
            if (n5 != null) {
                C1524f0.a(n5);
            }
            imageView.setImageDrawable(n5);
        } else {
            imageView.setImageDrawable((Drawable) null);
        }
        a();
    }

    public synchronized C0939p e(o oVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(oVar.toString());
            }
            if (!((n) this.f988d).d(oVar)) {
                n nVar = new n(this);
                this.f988d = nVar;
                nVar.d(oVar);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return oVar.f980b.f16151a;
    }
}
