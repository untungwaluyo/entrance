package p;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

public final class X {

    /* renamed from: l  reason: collision with root package name */
    public static final RectF f21736l = new RectF();

    /* renamed from: m  reason: collision with root package name */
    public static final ConcurrentHashMap f21737m = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public int f21738a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f21739b = false;

    /* renamed from: c  reason: collision with root package name */
    public float f21740c = -1.0f;

    /* renamed from: d  reason: collision with root package name */
    public float f21741d = -1.0f;

    /* renamed from: e  reason: collision with root package name */
    public float f21742e = -1.0f;

    /* renamed from: f  reason: collision with root package name */
    public int[] f21743f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    public boolean f21744g = false;

    /* renamed from: h  reason: collision with root package name */
    public TextPaint f21745h;

    /* renamed from: i  reason: collision with root package name */
    public final TextView f21746i;
    public final Context j;

    /* renamed from: k  reason: collision with root package name */
    public final W f21747k;

    public X(TextView textView) {
        this.f21746i = textView;
        this.j = textView.getContext();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            this.f21747k = new V();
        } else if (i6 >= 23) {
            this.f21747k = new U();
        } else {
            this.f21747k = new W();
        }
    }

    public static int[] b(int[] iArr) {
        if (r0 == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i6 : iArr) {
            if (i6 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i6)) < 0) {
                arrayList.add(Integer.valueOf(i6));
            }
        }
        if (r0 == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i9 = 0; i9 < size; i9++) {
            iArr2[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        return iArr2;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f21737m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                concurrentHashMap.put(str, method);
            }
            return method;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:?, code lost:
        return r2;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object e(java.lang.Object r1, java.lang.Object r2, java.lang.String r3) {
        /*
            java.lang.reflect.Method r3 = d(r3)     // Catch:{ Exception -> 0x000e, all -> 0x000c }
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ Exception -> 0x000e, all -> 0x000c }
            java.lang.Object r2 = r3.invoke(r1, r0)     // Catch:{ Exception -> 0x000e, all -> 0x000c }
            goto L_0x000e
        L_0x000c:
            r1 = move-exception
            throw r1
        L_0x000e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p.X.e(java.lang.Object, java.lang.Object, java.lang.String):java.lang.Object");
    }

    public final void a() {
        int i6;
        if (f()) {
            if (this.f21739b) {
                if (this.f21746i.getMeasuredHeight() > 0 && this.f21746i.getMeasuredWidth() > 0) {
                    if (this.f21747k.b(this.f21746i)) {
                        i6 = 1048576;
                    } else {
                        i6 = (this.f21746i.getMeasuredWidth() - this.f21746i.getTotalPaddingLeft()) - this.f21746i.getTotalPaddingRight();
                    }
                    int height = (this.f21746i.getHeight() - this.f21746i.getCompoundPaddingBottom()) - this.f21746i.getCompoundPaddingTop();
                    if (i6 > 0 && height > 0) {
                        RectF rectF = f21736l;
                        synchronized (rectF) {
                            try {
                                rectF.setEmpty();
                                rectF.right = (float) i6;
                                rectF.bottom = (float) height;
                                float c9 = (float) c(rectF);
                                if (c9 != this.f21746i.getTextSize()) {
                                    g(0, c9);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f21739b = true;
        }
    }

    public final int c(RectF rectF) {
        StaticLayout staticLayout;
        CharSequence transformation;
        RectF rectF2 = rectF;
        int length = this.f21743f.length;
        if (length != 0) {
            int i6 = length - 1;
            int i9 = 1;
            int i10 = 0;
            while (i9 <= i6) {
                int i11 = (i9 + i6) / 2;
                int i12 = this.f21743f[i11];
                TextView textView = this.f21746i;
                CharSequence text = textView.getText();
                TransformationMethod transformationMethod = textView.getTransformationMethod();
                if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null)) {
                    text = transformation;
                }
                int maxLines = textView.getMaxLines();
                TextPaint textPaint = this.f21745h;
                if (textPaint == null) {
                    this.f21745h = new TextPaint();
                } else {
                    textPaint.reset();
                }
                this.f21745h.set(textView.getPaint());
                this.f21745h.setTextSize((float) i12);
                Layout.Alignment alignment = (Layout.Alignment) e(textView, Layout.Alignment.ALIGN_NORMAL, "getLayoutAlignment");
                int round = Math.round(rectF2.right);
                if (Build.VERSION.SDK_INT >= 23) {
                    staticLayout = T.a(text, alignment, round, maxLines, this.f21746i, this.f21745h, this.f21747k);
                } else {
                    staticLayout = new StaticLayout(text, this.f21745h, round, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
                }
                if ((maxLines == -1 || (staticLayout.getLineCount() <= maxLines && staticLayout.getLineEnd(staticLayout.getLineCount() - 1) == text.length())) && ((float) staticLayout.getHeight()) <= rectF2.bottom) {
                    int i13 = i11 + 1;
                    i10 = i9;
                    i9 = i13;
                } else {
                    i10 = i11 - 1;
                    i6 = i10;
                }
            }
            return this.f21743f[i10];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    public final boolean f() {
        if (!j() || this.f21738a == 0) {
            return false;
        }
        return true;
    }

    public final void g(int i6, float f9) {
        Resources resources;
        Context context = this.j;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        float applyDimension = TypedValue.applyDimension(i6, f9, resources.getDisplayMetrics());
        TextView textView = this.f21746i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f21739b = false;
                try {
                    Method d9 = d("nullLayouts");
                    if (d9 != null) {
                        d9.invoke(textView, new Object[0]);
                    }
                } catch (Exception unused) {
                }
                if (!isInLayout) {
                    textView.requestLayout();
                } else {
                    textView.forceLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (!j() || this.f21738a != 1) {
            this.f21739b = false;
        } else {
            if (!this.f21744g || this.f21743f.length == 0) {
                int floor = ((int) Math.floor((double) ((this.f21742e - this.f21741d) / this.f21740c))) + 1;
                int[] iArr = new int[floor];
                for (int i6 = 0; i6 < floor; i6++) {
                    iArr[i6] = Math.round((((float) i6) * this.f21740c) + this.f21741d);
                }
                this.f21743f = b(iArr);
            }
            this.f21739b = true;
        }
        return this.f21739b;
    }

    public final boolean i() {
        boolean z9;
        int[] iArr = this.f21743f;
        int length = iArr.length;
        if (length > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f21744g = z9;
        if (z9) {
            this.f21738a = 1;
            this.f21741d = (float) iArr[0];
            this.f21742e = (float) iArr[length - 1];
            this.f21740c = -1.0f;
        }
        return z9;
    }

    public final boolean j() {
        return !(this.f21746i instanceof AppCompatEditText);
    }

    public final void k(float f9, float f10, float f11) {
        if (f9 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f9 + "px) is less or equal to (0px)");
        } else if (f10 <= f9) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f10 + "px) is less or equal to minimum auto-size text size (" + f9 + "px)");
        } else if (f11 > 0.0f) {
            this.f21738a = 1;
            this.f21741d = f9;
            this.f21742e = f10;
            this.f21740c = f11;
            this.f21744g = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f11 + "px) is less or equal to (0px)");
        }
    }
}
