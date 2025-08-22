package com.facetec.sdk;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.fa;
import com.facetec.sdk.ox;
import java.util.Random;

class dj extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    boolean f10821a = true;

    /* renamed from: b  reason: collision with root package name */
    int[] f10822b = new int[0];

    /* renamed from: c  reason: collision with root package name */
    private ImageView f10823c;

    /* renamed from: d  reason: collision with root package name */
    int f10824d = 0;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f10825e;

    /* renamed from: h  reason: collision with root package name */
    private RoundedBitmapDrawable[] f10826h = new RoundedBitmapDrawable[0];

    /* renamed from: i  reason: collision with root package name */
    private boolean f10827i;
    private Handler j;

    public dj(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i6;
        int i9 = 0;
        if (di.aR().length != 0) {
            this.j = new Handler(Looper.getMainLooper());
            this.f10825e = new ImageView(context);
            this.f10823c = new ImageView(context);
            this.f10825e.setAlpha(1.0f);
            this.f10823c.setAlpha(0.0f);
            ImageView imageView = this.f10825e;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            imageView.setScaleType(scaleType);
            this.f10825e.setAdjustViewBounds(true);
            this.f10823c.setScaleType(scaleType);
            this.f10823c.setAdjustViewBounds(true);
            this.f10827i = true;
            addView(this.f10825e);
            addView(this.f10823c);
            GradientDrawable gradientDrawable = new GradientDrawable();
            int e9 = fa.AnonymousClass11.e();
            int d9 = ox.e.d();
            gradientDrawable.setCornerRadius(ba.d((int) (((float) ((Integer) di.c(hl.d(), 1911211816, e9, -1911211799, new Object[0], hl.d(), d9)).intValue()) * di.e())));
            if (di.m() == 0) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            gradientDrawable.setStroke((int) ba.d(Math.max(i6, (int) (((float) di.m()) * di.e()))), di.q(context));
            gradientDrawable.setColor(0);
            setBackground(gradientDrawable);
            setClipToOutline(true);
            setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            if (FaceTecSDK.f9398a.j.enableRetryScreenSlideshowShuffle) {
                int[] aR = di.aR();
                Random random = new Random();
                for (int i10 = 0; i10 < aR.length; i10++) {
                    int nextInt = random.nextInt(aR.length);
                    int i11 = aR[nextInt];
                    aR[nextInt] = aR[i10];
                    aR[i10] = i11;
                }
                this.f10822b = aR;
            } else {
                this.f10822b = di.aR();
            }
            Resources resources = getResources();
            this.f10826h = new RoundedBitmapDrawable[this.f10822b.length];
            while (true) {
                int[] iArr = this.f10822b;
                if (i9 < iArr.length) {
                    this.f10826h[i9] = new RoundedBitmapDrawable(resources, BitmapFactory.decodeResource(resources, iArr[i9]));
                    i9++;
                } else {
                    this.f10825e.setImageDrawable(this.f10826h[this.f10824d]);
                    return;
                }
            }
        }
    }

    private int e() {
        int i6 = this.f10824d;
        if (i6 == this.f10826h.length - 1) {
            return 0;
        }
        return i6 + 1;
    }

    /* renamed from: c */
    public final void d() {
        Handler handler;
        if (!this.f10821a) {
            if (this.f10827i) {
                this.f10823c.animate().alpha(1.0f).setDuration(800).setListener((Animator.AnimatorListener) null).start();
                this.f10825e.animate().alpha(0.0f).setDuration(800).setListener((Animator.AnimatorListener) null).start();
            } else {
                this.f10823c.animate().alpha(0.0f).setDuration(800).setListener((Animator.AnimatorListener) null).start();
                this.f10825e.animate().alpha(1.0f).setDuration(800).setListener((Animator.AnimatorListener) null).start();
            }
            this.f10827i = !this.f10827i;
            Handler handler2 = this.j;
            if (handler2 != null) {
                handler2.postDelayed(new m1(this, 0), 800);
            }
        }
        int i6 = FaceTecSDK.f9398a.j.retryScreenSlideshowInterval;
        if (this.f10821a) {
            i6 /= 2;
            this.f10821a = false;
        }
        int max = Math.max(HttpStatus.HTTP_INTERNAL_SERVER_ERROR, i6);
        if (this.f10822b.length > 1 && (handler = this.j) != null) {
            handler.postDelayed(new m1(this, 1), (long) max);
        }
    }

    /* renamed from: a */
    public final void h() {
        int e9 = e();
        this.f10824d = e9;
        RoundedBitmapDrawable roundedBitmapDrawable = this.f10826h[e9];
        if (this.f10827i) {
            this.f10823c.setImageDrawable(roundedBitmapDrawable);
        } else {
            this.f10825e.setImageDrawable(roundedBitmapDrawable);
        }
    }

    public final void b() {
        Handler handler = this.j;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
            this.j = null;
        }
    }
}
