package com.facetec.sdk;

import K.e;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.Html;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import java.lang.ref.WeakReference;
import java.util.Objects;

final class dm {

    /* renamed from: a  reason: collision with root package name */
    private static final C0483j<Resources> f10837a = new C0483j<>();

    /* renamed from: b  reason: collision with root package name */
    private static final C0483j<Resources> f10838b = new C0483j<>();

    /* renamed from: c  reason: collision with root package name */
    private static final C0483j<DisplayMetrics> f10839c = new C0483j<>();

    /* renamed from: d  reason: collision with root package name */
    static final boolean f10840d = ba.c(new String[]{"Surface Duo 2", "HZ1-00006", "SM-F90"});

    /* renamed from: e  reason: collision with root package name */
    private static final C0483j<FaceTecSize> f10841e = new C0483j<>();

    /* renamed from: g  reason: collision with root package name */
    private static WeakReference<Activity> f10842g = null;

    /* renamed from: com.facetec.sdk.dm$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f10843e;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.facetec.sdk.dm$b[] r0 = com.facetec.sdk.dm.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10843e = r0
                com.facetec.sdk.dm$b r1 = com.facetec.sdk.dm.b.RESOURCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10843e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.dm$b r1 = com.facetec.sdk.dm.b.COLOR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dm.AnonymousClass3.<clinit>():void");
        }
    }

    public enum b {
        COLOR,
        RESOURCE
    }

    public static Resources a() {
        return f10838b.e(new C0488l0(4));
    }

    public static Resources b(Context context) {
        C0483j<Resources> jVar = f10837a;
        Objects.requireNonNull(context);
        return jVar.e(new F(context, 2));
    }

    public static FaceTecSize d() {
        DisplayMetrics b9 = b();
        return new FaceTecSize(b9.widthPixels, b9.heightPixels);
    }

    /* access modifiers changed from: private */
    public static FaceTecSize e(Activity activity) {
        float f9;
        try {
            f9 = ah.g();
        } catch (am unused) {
            f9 = 1.77f;
        }
        int measuredWidth = activity.getWindow().getDecorView().getMeasuredWidth();
        return new FaceTecSize(measuredWidth, (int) (((double) measuredWidth) * ((double) f9)));
    }

    public static FaceTecSize a(Activity activity) {
        return e(activity);
    }

    public static DisplayMetrics b() {
        return f10839c.e(new C0488l0(5));
    }

    public static b a(Context context, int i6) {
        long j = ((long) i6) & 4294967295L;
        if (j == 0 || j > 16777215) {
            return b.COLOR;
        }
        try {
            b(context).getValue(i6, new TypedValue(), true);
            return b.RESOURCE;
        } catch (Exception unused) {
            return b.COLOR;
        }
    }

    public static GradientDrawable c(Context context, GradientDrawable gradientDrawable, int i6) {
        if (Build.VERSION.SDK_INT >= 24) {
            int[] B9 = gradientDrawable.getColors();
            if (B9 != null) {
                for (int i9 = 0; i9 < B9.length; i9++) {
                    int i10 = AnonymousClass3.f10843e[a(context, B9[i9]).ordinal()];
                    if (i10 == 1) {
                        B9[i9] = a(e(context, B9[i9]), 255);
                    } else if (i10 == 2) {
                        B9[i9] = a(B9[i9], 255);
                    }
                }
            }
            gradientDrawable.setColors(B9);
        } else {
            gradientDrawable.setColor(a(i6, 255));
        }
        return gradientDrawable;
    }

    public static void d(Drawable drawable, int i6) {
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i6);
        } else if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(i6);
        } else if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i6);
        }
    }

    public static FaceTecSize e() {
        Activity activity;
        if (!f10840d) {
            return d();
        }
        WeakReference<Activity> weakReference = f10842g;
        if (weakReference == null) {
            activity = null;
        } else {
            activity = weakReference.get();
        }
        if (activity == null) {
            return d();
        }
        C0483j<FaceTecSize> jVar = f10841e;
        if (jVar.b() != null && (jVar.b().height == 0 || jVar.b().width == 0)) {
            jVar.d();
        }
        return jVar.e(new F(activity, 1));
    }

    public static int a(int i6) {
        return Color.argb(Math.round(((float) Color.alpha(i6)) * 0.5f), Color.red(i6), Color.green(i6), Color.blue(i6));
    }

    public static void d(Drawable drawable, int i6, int i9, double d9) {
        if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            gradientDrawable.setStroke(i9, i6);
            gradientDrawable.setCornerRadius((float) d9);
        }
    }

    public static void c(Context context, Drawable drawable, int i6) {
        int i9 = AnonymousClass3.f10843e[a(context, i6).ordinal()];
        if (i9 != 1) {
            if (i9 == 2 && (drawable instanceof GradientDrawable)) {
                ((GradientDrawable) drawable).setColor(i6);
            }
        } else if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(e.c(context, i6));
        }
    }

    public static void d(Button button, int i6) {
        button.setTextColor(i6);
    }

    public static int e(Context context, int i6) {
        if (AnonymousClass3.f10843e[a(context, i6).ordinal()] != 1) {
            return i6;
        }
        try {
            return e.c(context, i6);
        } catch (Throwable unused) {
            return i6;
        }
    }

    public static int a(int i6, int i9) {
        return Color.argb(i9, Color.red(i6), Color.green(i6), Color.blue(i6));
    }

    public static void d(bf bfVar) {
        f10841e.d();
        f10842g = new WeakReference<>(bfVar);
    }

    public static int e(Context context, int i6, int i9) {
        int c9;
        int c10;
        int i10 = AnonymousClass3.f10843e[a(context, i6).ordinal()];
        if (i10 == 1) {
            Drawable e9 = e.e(context, i6);
            if (e9 == null) {
                c9 = e.c(context, i6) >> 24;
            } else if (e9 instanceof ShapeDrawable) {
                return ((ShapeDrawable) e9).getPaint().getAlpha();
            } else {
                if (e9 instanceof GradientDrawable) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        int[] B9 = ((GradientDrawable) e9).getColors();
                        if (B9 == null) {
                            return 255;
                        }
                        int i11 = 0;
                        for (int i12 : B9) {
                            int i13 = AnonymousClass3.f10843e[a(context, i12).ordinal()];
                            if (i13 == 1) {
                                c10 = e.c(context, i12) >> 24;
                            } else if (i13 != 2) {
                            } else {
                                c10 = i12 >> 24;
                            }
                            i11 += c10 & 255;
                        }
                        return i11 / B9.length;
                    }
                    c9 = i9 >> 24;
                } else if (e9 instanceof ColorDrawable) {
                    return e9.getAlpha();
                } else {
                    return 255;
                }
            }
            return 255 & c9;
        } else if (i10 != 2) {
            return 255;
        } else {
            return (i6 >> 24) & 255;
        }
    }

    public static void c(Drawable drawable, int i6) {
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i6);
        } else if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i6);
        } else if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(i6);
        }
    }

    public static void a(View view, int i6, int i9) {
        int i10 = AnonymousClass3.f10843e[a(view.getContext(), i6).ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                view.setBackgroundColor(a(i6, 255));
            }
        } else if (e.e(view.getContext(), i6) != null) {
            Drawable mutate = e.e(view.getContext(), i6).mutate();
            if (mutate instanceof ShapeDrawable) {
                ((ShapeDrawable) mutate).getPaint().setAlpha(255);
            } else if (mutate instanceof GradientDrawable) {
                mutate = c(view.getContext(), (GradientDrawable) mutate, i9);
            } else if (mutate instanceof ColorDrawable) {
                mutate.setAlpha(255);
            }
            view.setBackground(mutate);
        } else {
            view.setBackgroundColor(a(e.c(view.getContext(), i6), 255));
        }
    }

    public static void c(Context context, TextView textView, Drawable drawable, int i6) {
        int i9 = AnonymousClass3.f10843e[a(textView.getContext(), i6).ordinal()];
        if (i9 != 1) {
            if (i9 == 2) {
                if (drawable instanceof ShapeDrawable) {
                    ((ShapeDrawable) drawable).getPaint().setColor(i6);
                } else if (drawable instanceof GradientDrawable) {
                    ((GradientDrawable) drawable).setColor(i6);
                } else if (drawable instanceof ColorDrawable) {
                    ((ColorDrawable) drawable).setColor(i6);
                }
            }
        } else if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(e.c(context, i6));
        } else if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(e.c(context, i6));
        } else if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(e.c(context, i6));
        }
    }

    public static void a(TextView textView, String str) {
        String replace = str.replace("\n", "<br/>");
        if (Build.VERSION.SDK_INT >= 24) {
            textView.setText(Html.fromHtml(replace, 63));
        } else {
            textView.setText(Html.fromHtml(replace));
        }
    }

    public static void a(TextView textView, int i6) {
        int i9 = AnonymousClass3.f10843e[a(textView.getContext(), i6).ordinal()];
        if (i9 == 1) {
            textView.setTextColor(e.c(textView.getContext(), i6));
        } else if (i9 == 2) {
            textView.setTextColor(i6);
        }
    }

    public static void a(Context context, TextView textView, Drawable drawable, int i6, int i9, double d9) {
        int i10 = AnonymousClass3.f10843e[a(textView.getContext(), i6).ordinal()];
        if (i10 != 1) {
            if (i10 == 2 && (drawable instanceof GradientDrawable)) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                gradientDrawable.setStroke(i9, i6);
                gradientDrawable.setCornerRadius((float) d9);
            }
        } else if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawable;
            gradientDrawable2.setStroke(i9, e.c(context, i6));
            gradientDrawable2.setCornerRadius((float) d9);
        }
    }

    public static void a(ImageView imageView, int i6, Animatable2Compat$AnimationCallback animatable2Compat$AnimationCallback, boolean z9) {
        Drawable e9;
        AnimatedVectorDrawableCompat b9;
        if (imageView != null && (e9 = e.e(imageView.getContext(), i6)) != null) {
            if (!(e9 instanceof Animatable) || (b9 = ba.b(imageView.getContext(), i6)) == null) {
                imageView.setImageDrawable(e9);
                return;
            }
            imageView.setImageDrawable(b9);
            if (animatable2Compat$AnimationCallback != null) {
                b9.c(animatable2Compat$AnimationCallback);
            }
            if (z9) {
                a(imageView);
            }
        }
    }

    public static void a(ImageView imageView) {
        Drawable drawable;
        if (imageView != null && (drawable = imageView.getDrawable()) != null && (drawable instanceof Animatable)) {
            try {
                ((Animatable) drawable).start();
            } catch (Exception unused) {
            }
        }
    }

    public static ObjectAnimator a(View view, float f9, Runnable runnable) {
        if (view == null) {
            return null;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{view.getAlpha(), f9});
        ofFloat.setDuration(500);
        ofFloat.addListener(new C0480h0(runnable, 2));
        ofFloat.start();
        return ofFloat;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(Runnable runnable, Animator animator) {
        if (runnable != null) {
            runnable.run();
        }
    }
}
