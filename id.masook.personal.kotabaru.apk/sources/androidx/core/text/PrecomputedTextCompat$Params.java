package androidx.core.text;

import C3.f;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

public final class PrecomputedTextCompat$Params {

    /* renamed from: a  reason: collision with root package name */
    public final TextPaint f7240a;

    /* renamed from: b  reason: collision with root package name */
    public final TextDirectionHeuristic f7241b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7242c;

    /* renamed from: d  reason: collision with root package name */
    public final int f7243d;

    public PrecomputedTextCompat$Params(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i6, int i9) {
        if (Build.VERSION.SDK_INT >= 29) {
            f.l(textPaint).setBreakStrategy(i6).setHyphenationFrequency(i9).setTextDirection(textDirectionHeuristic).build();
        }
        this.f7240a = textPaint;
        this.f7241b = textDirectionHeuristic;
        this.f7242c = i6;
        this.f7243d = i9;
    }

    public boolean a(PrecomputedTextCompat$Params precomputedTextCompat$Params) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 23 && (this.f7242c != precomputedTextCompat$Params.b() || this.f7243d != precomputedTextCompat$Params.c())) {
            return false;
        }
        TextPaint textPaint = this.f7240a;
        if (textPaint.getTextSize() != precomputedTextCompat$Params.e().getTextSize() || textPaint.getTextScaleX() != precomputedTextCompat$Params.e().getTextScaleX() || textPaint.getTextSkewX() != precomputedTextCompat$Params.e().getTextSkewX() || textPaint.getLetterSpacing() != precomputedTextCompat$Params.e().getLetterSpacing() || !TextUtils.equals(textPaint.getFontFeatureSettings(), precomputedTextCompat$Params.e().getFontFeatureSettings()) || textPaint.getFlags() != precomputedTextCompat$Params.e().getFlags()) {
            return false;
        }
        if (i6 >= 24) {
            if (!textPaint.getTextLocales().equals(precomputedTextCompat$Params.e().getTextLocales())) {
                return false;
            }
        } else if (!textPaint.getTextLocale().equals(precomputedTextCompat$Params.e().getTextLocale())) {
            return false;
        }
        if (textPaint.getTypeface() == null) {
            if (precomputedTextCompat$Params.e().getTypeface() != null) {
                return false;
            }
            return true;
        } else if (!textPaint.getTypeface().equals(precomputedTextCompat$Params.e().getTypeface())) {
            return false;
        } else {
            return true;
        }
    }

    public int b() {
        return this.f7242c;
    }

    public int c() {
        return this.f7243d;
    }

    public TextDirectionHeuristic d() {
        return this.f7241b;
    }

    public TextPaint e() {
        return this.f7240a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrecomputedTextCompat$Params)) {
            return false;
        }
        PrecomputedTextCompat$Params precomputedTextCompat$Params = (PrecomputedTextCompat$Params) obj;
        if (a(precomputedTextCompat$Params) && this.f7241b == precomputedTextCompat$Params.d()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        TextDirectionHeuristic textDirectionHeuristic = this.f7241b;
        int i6 = Build.VERSION.SDK_INT;
        int i9 = this.f7243d;
        int i10 = this.f7242c;
        TextPaint textPaint = this.f7240a;
        if (i6 >= 24) {
            return Objects.hash(new Object[]{Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), textDirectionHeuristic, Integer.valueOf(i10), Integer.valueOf(i9)});
        }
        return Objects.hash(new Object[]{Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocale(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), textDirectionHeuristic, Integer.valueOf(i10), Integer.valueOf(i9)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f7240a;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        int i6 = Build.VERSION.SDK_INT;
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        if (i6 >= 24) {
            sb.append(", textLocale=" + textPaint.getTextLocales());
        } else {
            sb.append(", textLocale=" + textPaint.getTextLocale());
        }
        sb.append(", typeface=" + textPaint.getTypeface());
        if (i6 >= 26) {
            sb.append(", variationSettings=" + textPaint.getFontVariationSettings());
        }
        sb.append(", textDir=" + this.f7241b);
        sb.append(", breakStrategy=" + this.f7242c);
        sb.append(", hyphenationFrequency=" + this.f7243d);
        sb.append("}");
        return sb.toString();
    }

    public PrecomputedTextCompat$Params(PrecomputedText.Params params) {
        this.f7240a = params.getTextPaint();
        this.f7241b = params.getTextDirection();
        this.f7242c = params.getBreakStrategy();
        this.f7243d = params.getHyphenationFrequency();
    }
}
