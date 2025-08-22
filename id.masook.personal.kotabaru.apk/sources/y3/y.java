package y3;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;

public final class y {

    /* renamed from: l  reason: collision with root package name */
    public static final int f24514l;

    /* renamed from: m  reason: collision with root package name */
    public static boolean f24515m;

    /* renamed from: n  reason: collision with root package name */
    public static Constructor f24516n;

    /* renamed from: o  reason: collision with root package name */
    public static TextDirectionHeuristic f24517o;

    /* renamed from: a  reason: collision with root package name */
    public CharSequence f24518a;

    /* renamed from: b  reason: collision with root package name */
    public final TextPaint f24519b;

    /* renamed from: c  reason: collision with root package name */
    public final int f24520c;

    /* renamed from: d  reason: collision with root package name */
    public int f24521d;

    /* renamed from: e  reason: collision with root package name */
    public Layout.Alignment f24522e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f  reason: collision with root package name */
    public int f24523f = Integer.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    public float f24524g = 1.0f;

    /* renamed from: h  reason: collision with root package name */
    public int f24525h = f24514l;

    /* renamed from: i  reason: collision with root package name */
    public boolean f24526i = true;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public TextUtils.TruncateAt f24527k = null;

    static {
        int i6;
        if (Build.VERSION.SDK_INT >= 23) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        f24514l = i6;
    }

    public y(CharSequence charSequence, TextPaint textPaint, int i6) {
        this.f24518a = charSequence;
        this.f24519b = textPaint;
        this.f24520c = i6;
        this.f24521d = charSequence.length();
    }

    public final StaticLayout a() {
        boolean z9;
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2;
        if (this.f24518a == null) {
            this.f24518a = "";
        }
        int max = Math.max(0, this.f24520c);
        CharSequence charSequence = this.f24518a;
        int i6 = this.f24523f;
        TextPaint textPaint = this.f24519b;
        if (i6 == 1) {
            charSequence = TextUtils.ellipsize(charSequence, textPaint, (float) max, this.f24527k);
        }
        int min = Math.min(charSequence.length(), this.f24521d);
        this.f24521d = min;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 23) {
            if (this.j && this.f24523f == 1) {
                this.f24522e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder c9 = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
            c9.setAlignment(this.f24522e);
            c9.setIncludePad(this.f24526i);
            if (this.j) {
                textDirectionHeuristic2 = TextDirectionHeuristics.RTL;
            } else {
                textDirectionHeuristic2 = TextDirectionHeuristics.LTR;
            }
            c9.setTextDirection(textDirectionHeuristic2);
            TextUtils.TruncateAt truncateAt = this.f24527k;
            if (truncateAt != null) {
                c9.setEllipsize(truncateAt);
            }
            c9.setMaxLines(this.f24523f);
            float f9 = this.f24524g;
            if (f9 != 1.0f) {
                c9.setLineSpacing(0.0f, f9);
            }
            if (this.f24523f > 1) {
                c9.setHyphenationFrequency(this.f24525h);
            }
            return c9.build();
        }
        if (!f24515m) {
            try {
                if (!this.j || i9 < 23) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (z9) {
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                } else {
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                }
                f24517o = textDirectionHeuristic;
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(new Class[]{CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls});
                f24516n = declaredConstructor;
                declaredConstructor.setAccessible(true);
                f24515m = true;
            } catch (Exception e9) {
                throw new x(e9);
            }
        }
        try {
            Constructor constructor = f24516n;
            constructor.getClass();
            Integer valueOf = Integer.valueOf(this.f24521d);
            Integer valueOf2 = Integer.valueOf(max);
            Layout.Alignment alignment = this.f24522e;
            TextDirectionHeuristic textDirectionHeuristic3 = f24517o;
            textDirectionHeuristic3.getClass();
            return (StaticLayout) constructor.newInstance(new Object[]{charSequence, 0, valueOf, textPaint, valueOf2, alignment, textDirectionHeuristic3, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f24526i), null, Integer.valueOf(max), Integer.valueOf(this.f24523f)});
        } catch (Exception e10) {
            throw new x(e10);
        }
    }
}
