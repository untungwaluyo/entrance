package Y;

import K.b;
import K.c;
import N.a;
import T.d;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.widget.TextView;
import androidx.core.text.PrecomputedTextCompat$Params;
import c1.K;

public abstract class k {
    @Deprecated
    public static Drawable[] a(TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    public static int b(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    public static int c(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    @Deprecated
    public static int d(TextView textView) {
        return textView.getMaxLines();
    }

    public static PrecomputedTextCompat$Params e(TextView textView) {
        int i6;
        int i9;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            return new PrecomputedTextCompat$Params(a.l(textView));
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        boolean z9 = false;
        if (i10 >= 23) {
            i9 = 1;
            i6 = 1;
        } else {
            i9 = 0;
            i6 = 0;
        }
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        if (i10 >= 23) {
            i9 = K.a.a(textView);
            i6 = K.a.d(textView);
        }
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i10 < 28 || (textView.getInputType() & 15) != 3) {
            if (textView.getLayoutDirection() == 1) {
                z9 = true;
            }
            switch (textView.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z9) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(a.c(b.d(textView.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new PrecomputedTextCompat$Params(textPaint, textDirectionHeuristic, i9, i6);
    }

    public static void f(TextView textView, int i6, int i9, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 27) {
            c.m(textView, i6, i9, i10, i11);
        } else if (textView instanceof b) {
            ((b) textView).setAutoSizeTextTypeUniformWithConfiguration(i6, i9, i10, i11);
        }
    }

    public static void g(TextView textView, int i6) {
        if (Build.VERSION.SDK_INT >= 27) {
            c.n(textView, i6);
        } else if (textView instanceof b) {
            ((b) textView).setAutoSizeTextTypeWithDefaults(i6);
        }
    }

    public static void h(TextView textView, ColorStateList colorStateList) {
        textView.getClass();
        if (Build.VERSION.SDK_INT >= 24) {
            K.a.j(textView, colorStateList);
        } else if (textView instanceof n) {
            ((n) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    public static void i(TextView textView, PorterDuff.Mode mode) {
        textView.getClass();
        if (Build.VERSION.SDK_INT >= 24) {
            K.a.k(textView, mode);
        } else if (textView instanceof n) {
            ((n) textView).setSupportCompoundDrawablesTintMode(mode);
        }
    }

    @Deprecated
    public static void j(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    public static void k(TextView textView, int i6) {
        int i9;
        K.c(i6);
        if (Build.VERSION.SDK_INT >= 28) {
            a.o(textView, i6);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        if (textView.getIncludeFontPadding()) {
            i9 = fontMetricsInt.top;
        } else {
            i9 = fontMetricsInt.ascent;
        }
        if (i6 > Math.abs(i9)) {
            textView.setPadding(textView.getPaddingLeft(), i6 + i9, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void l(TextView textView, int i6) {
        int i9;
        K.c(i6);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        if (textView.getIncludeFontPadding()) {
            i9 = fontMetricsInt.bottom;
        } else {
            i9 = fontMetricsInt.descent;
        }
        if (i6 > Math.abs(i9)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i6 - i9);
        }
    }

    public static void m(TextView textView, int i6) {
        K.c(i6);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt((Paint.FontMetricsInt) null);
        if (i6 != fontMetricsInt) {
            textView.setLineSpacing((float) (i6 - fontMetricsInt), 1.0f);
        }
    }

    public static void n(TextView textView, d dVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        e(textView);
        throw null;
    }

    public static void o(TextView textView, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i6);
        } else {
            textView.setTextAppearance(textView.getContext(), i6);
        }
    }

    public static void p(TextView textView, PrecomputedTextCompat$Params precomputedTextCompat$Params) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic d9 = precomputedTextCompat$Params.d();
        TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i6 = 1;
        if (!(d9 == textDirectionHeuristic2 || d9 == (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR))) {
            if (d9 == TextDirectionHeuristics.ANYRTL_LTR) {
                i6 = 2;
            } else if (d9 == TextDirectionHeuristics.LTR) {
                i6 = 3;
            } else if (d9 == TextDirectionHeuristics.RTL) {
                i6 = 4;
            } else if (d9 == TextDirectionHeuristics.LOCALE) {
                i6 = 5;
            } else if (d9 == textDirectionHeuristic) {
                i6 = 6;
            } else if (d9 == textDirectionHeuristic2) {
                i6 = 7;
            }
        }
        textView.setTextDirection(i6);
        if (Build.VERSION.SDK_INT < 23) {
            float textScaleX = precomputedTextCompat$Params.e().getTextScaleX();
            textView.getPaint().set(precomputedTextCompat$Params.e());
            if (textScaleX == textView.getTextScaleX()) {
                textView.setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            textView.setTextScaleX(textScaleX);
            return;
        }
        textView.getPaint().set(precomputedTextCompat$Params.e());
        K.a.i(textView, precomputedTextCompat$Params.b());
        K.a.l(textView, precomputedTextCompat$Params.c());
    }

    public static ActionMode.Callback q(ActionMode.Callback callback) {
        if (!(callback instanceof j) || Build.VERSION.SDK_INT < 26) {
            return callback;
        }
        return ((j) callback).f6430a;
    }

    public static ActionMode.Callback r(TextView textView, ActionMode.Callback callback) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 26 || i6 > 27 || (callback instanceof j) || callback == null) {
            return callback;
        }
        return new j(textView, callback);
    }
}
