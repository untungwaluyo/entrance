package com.facetec.sdk;

import V.C0192b;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

class ba {

    /* renamed from: c  reason: collision with root package name */
    private static /* synthetic */ boolean f9948c = true;

    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public static int f9949a;

        /* renamed from: c  reason: collision with root package name */
        public static int f9950c;

        /* renamed from: d  reason: collision with root package name */
        private int f9951d;

        /* renamed from: e  reason: collision with root package name */
        private int f9952e;

        public e(int i6, int i9) {
            this.f9951d = i6;
            this.f9952e = i9;
        }

        public static int e() {
            int i6 = f9950c;
            int i9 = i6 % 6095170;
            f9950c = i6 + 1;
            if (i9 != 0) {
                return f9949a;
            }
            int activeCount = Thread.activeCount();
            f9949a = activeCount;
            return activeCount;
        }

        public final int c() {
            return this.f9952e;
        }

        public final int d() {
            return this.f9951d;
        }
    }

    public static float a(int i6) {
        return ((float) i6) / (((float) dm.b().densityDpi) / 160.0f);
    }

    public static void b(View view) {
        ViewCompat.b0(view, new C0192b() {
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.U(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f7286i);
                accessibilityNodeInfoCompat.c0(false);
            }
        });
    }

    public static void c(Activity activity) {
        View findViewById = activity.findViewById(R.id.backgroundColor);
        if (findViewById != null) {
            findViewById.setVisibility(4);
        }
    }

    public static void d() {
    }

    public static float e(int i6) {
        return TypedValue.applyDimension(2, (float) i6, dm.b());
    }

    private static e a(String str, int i6, Typeface typeface, Paint paint) {
        paint.setTextSize((float) i6);
        paint.setTypeface(typeface);
        paint.setFlags(1);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setAntiAlias(true);
        int round = Math.round(paint.measureText(str));
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return new e(round, Math.round(fontMetrics.descent - fontMetrics.ascent));
    }

    public static WindowManager b(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getWindowManager();
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (f9948c || windowManager != null) {
            return windowManager;
        }
        throw new AssertionError();
    }

    public static float d(int i6) {
        return TypedValue.applyDimension(1, (float) i6, dm.b());
    }

    public static int c(TextView textView, e eVar, int i6, int i9) {
        int ceil;
        Typeface typeface = textView.getTypeface();
        String charSequence = textView.getText().toString();
        if (charSequence.contains("\n")) {
            charSequence = charSequence.substring(0, charSequence.indexOf("\n"));
        }
        int i10 = i9 - i6;
        Paint paint = new Paint();
        do {
            i10--;
            ceil = (int) Math.ceil(((double) (i9 + i6)) / 2.0d);
            e a3 = a(charSequence, ceil, typeface, paint);
            if (a3.d() > eVar.d() || a3.c() > eVar.c()) {
                i9 = ceil - 1;
            } else {
                i6 = ceil;
            }
            if (i6 == i9) {
                break;
            }
        } while (i10 > 0);
        return ceil - 1;
    }

    public static String e(int i6, int i9) {
        return bk.b(d(i6, i9));
    }

    public static String d(Context context) {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(context.getApplicationInfo().packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : "Unknown");
    }

    public static int e(Context context) {
        int rotation = b(context).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 0;
        }
        if (rotation != 2) {
            return rotation != 3 ? 1 : 8;
        }
        String str = Build.MODEL;
        if (str.contains("Mi MIX 2") || str.contains("RCT6773W22BM")) {
            return 1;
        }
        return 9;
    }

    public static AnimatedVectorDrawableCompat b(Context context, int i6) {
        try {
            return (AnimatedVectorDrawableCompat) AnimatedVectorDrawableCompat.a(context, i6).mutate();
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] d(int i6, int i9) {
        SecureRandom secureRandom = new SecureRandom();
        if (i9 != 0) {
            i6 += secureRandom.nextInt(i9 + 1);
        }
        byte[] bArr = new byte[i6];
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    public static Fragment e(Activity activity) {
        FragmentManager fragmentManager;
        if (!(activity == null || (fragmentManager = activity.getFragmentManager()) == null)) {
            List<Fragment> s3 = Build.VERSION.SDK_INT >= 26 ? fragmentManager.getFragments() : null;
            if (s3 != null) {
                for (Fragment fragment : s3) {
                    if (fragment != null && fragment.isVisible()) {
                        return fragment;
                    }
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void b(View view, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        if (view != null) {
            view.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            view.invalidate();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void b(GradientDrawable gradientDrawable, int i6, ValueAnimator valueAnimator, List list, ValueAnimator valueAnimator2) {
        if (gradientDrawable != null) {
            gradientDrawable.setStroke(i6, ((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            View view = (View) list.get(i9);
            if (!(view == null || gradientDrawable == null)) {
                view.setBackground(gradientDrawable);
            }
        }
    }

    public static ValueAnimator a(View view, int i6, int i9) {
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i6), Integer.valueOf(i9)});
        ofObject.setDuration(1000);
        ofObject.addUpdateListener(new C0466a0(view, ofObject));
        return ofObject;
    }

    public static ValueAnimator c(Paint paint, View view, int i6, int i9) {
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i6), Integer.valueOf(i9)});
        ofObject.setDuration(1000);
        ofObject.addUpdateListener(new C0466a0(paint, view, 0));
        return ofObject;
    }

    public static String d(String str) {
        return str == null ? "Unknown Error" : str;
    }

    public static e d(String str, int i6, Typeface typeface) {
        return a(str, i6, typeface, new Paint());
    }

    public static ValueAnimator e(List<Drawable> list, List<View> list2, int i6, int i9) {
        if (f9948c || list.size() == list2.size()) {
            ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i6), Integer.valueOf(i9)});
            ofObject.setDuration(1000);
            ofObject.addUpdateListener(new C0472d0(list, list2, ofObject));
            return ofObject;
        }
        throw new AssertionError();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(List list, List list2, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            Drawable drawable = (Drawable) list.get(i6);
            View view = (View) list2.get(i6);
            if (!(view == null || view.getBackground() == null || drawable == null)) {
                dm.c(view.getContext(), drawable, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                view.setBackground(drawable);
            }
        }
    }

    public static ValueAnimator c(List<View> list, GradientDrawable gradientDrawable, int i6, int i9, int i10) {
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i9), Integer.valueOf(i10)});
        ofObject.setDuration(1000);
        ofObject.addUpdateListener(new C0468b0(gradientDrawable, i6, ofObject, list));
        return ofObject;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(Paint paint, View view, ValueAnimator valueAnimator) {
        if (paint != null) {
            paint.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            if (view != null) {
                view.postInvalidateOnAnimation();
            }
        }
    }

    public static ValueAnimator d(ImageView imageView, int i6, int i9) {
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i6), Integer.valueOf(i9)});
        ofObject.setDuration(1000);
        ofObject.addUpdateListener(new C0466a0(imageView, ofObject, 2));
        return ofObject;
    }

    public static ValueAnimator e(List<TextView> list, int i6, int i9) {
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i6), Integer.valueOf(i9)});
        ofObject.setDuration(1000);
        ofObject.addUpdateListener(new C0470c0(list, 0));
        return ofObject;
    }

    public static boolean c(Drawable drawable, Drawable drawable2) {
        Bitmap e9 = e(drawable);
        Bitmap e10 = e(drawable2);
        if (e9.getWidth() == e10.getWidth() && e9.getHeight() == e10.getHeight()) {
            return Arrays.equals(a(e9), a(e10));
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(ImageView imageView, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        if (imageView != null) {
            imageView.setColorFilter(((Integer) valueAnimator.getAnimatedValue()).intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e(List list, ValueAnimator valueAnimator) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            TextView textView = (TextView) list.get(i6);
            if (textView != null) {
                textView.setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(Drawable drawable, View view, ValueAnimator valueAnimator) {
        if (drawable != null) {
            dm.d(drawable, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            if (view != null) {
                view.postInvalidateOnAnimation();
            }
        }
    }

    private static byte[] a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static ValueAnimator e(Drawable drawable, View view, int i6, int i9) {
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i6), Integer.valueOf(i9)});
        ofObject.setDuration(1000);
        ofObject.addUpdateListener(new C0466a0(drawable, view, 1));
        return ofObject;
    }

    public static boolean c(String[] strArr) {
        for (String contains : strArr) {
            if (Build.MODEL.contains(contains)) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(Activity activity) {
        return activity != null && !activity.isFinishing();
    }

    private static Bitmap e(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    public static boolean e(String[] strArr) {
        for (String contains : strArr) {
            if (Locale.getDefault().getLanguage().contains(contains)) {
                return true;
            }
        }
        return false;
    }
}
