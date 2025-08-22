package n0;

import I4.w;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import c1.K;
import java.nio.ByteBuffer;
import o0.C1478a;

public final class t extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    public final Paint.FontMetricsInt f20779a = new Paint.FontMetricsInt();

    /* renamed from: b  reason: collision with root package name */
    public final s f20780b;

    /* renamed from: c  reason: collision with root package name */
    public short f20781c = -1;

    /* renamed from: d  reason: collision with root package name */
    public float f20782d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    public TextPaint f20783e;

    public t(s sVar) {
        K.d(sVar, "rasterizer cannot be null");
        this.f20780b = sVar;
    }

    public final void draw(Canvas canvas, CharSequence charSequence, int i6, int i9, float f9, int i10, int i11, int i12, Paint paint) {
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint = paint;
        TextPaint textPaint2 = null;
        if (charSequence2 instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence2).getSpans(i6, i9, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (!(characterStyleArr.length == 1 && characterStyleArr[0] == this)) {
                    TextPaint textPaint3 = this.f20783e;
                    if (textPaint3 == null) {
                        textPaint3 = new TextPaint();
                        this.f20783e = textPaint3;
                    }
                    textPaint2 = textPaint3;
                    textPaint2.set(textPaint);
                    for (CharacterStyle updateDrawState : characterStyleArr) {
                        updateDrawState.updateDrawState(textPaint2);
                    }
                }
            }
            if (textPaint instanceof TextPaint) {
                textPaint2 = (TextPaint) textPaint;
            }
        } else if (textPaint instanceof TextPaint) {
            textPaint2 = (TextPaint) textPaint;
        }
        if (!(textPaint2 == null || textPaint2.bgColor == 0)) {
            int color = textPaint2.getColor();
            Paint.Style style = textPaint2.getStyle();
            textPaint2.setColor(textPaint2.bgColor);
            textPaint2.setStyle(Paint.Style.FILL);
            canvas.drawRect(f9, (float) i10, f9 + ((float) this.f20781c), (float) i12, textPaint2);
            textPaint2.setStyle(style);
            textPaint2.setColor(color);
        }
        C1438h.a().getClass();
        float f10 = (float) i11;
        if (textPaint2 != null) {
            textPaint = textPaint2;
        }
        s sVar = this.f20780b;
        w wVar = sVar.f20777b;
        Typeface typeface = textPaint.getTypeface();
        textPaint.setTypeface((Typeface) wVar.f2686e);
        canvas.drawText((char[]) wVar.f2684c, sVar.f20776a * 2, 2, f9, f10, textPaint);
        textPaint.setTypeface(typeface);
    }

    public final int getSize(Paint paint, CharSequence charSequence, int i6, int i9, Paint.FontMetricsInt fontMetricsInt) {
        short s3;
        Paint.FontMetricsInt fontMetricsInt2 = this.f20779a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = ((float) Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent)) * 1.0f;
        s sVar = this.f20780b;
        C1478a c9 = sVar.c();
        int a3 = c9.a(14);
        short s9 = 0;
        if (a3 != 0) {
            s3 = ((ByteBuffer) c9.f3203d).getShort(a3 + c9.f3200a);
        } else {
            s3 = 0;
        }
        this.f20782d = abs / ((float) s3);
        C1478a c10 = sVar.c();
        int a7 = c10.a(14);
        if (a7 != 0) {
            ((ByteBuffer) c10.f3203d).getShort(a7 + c10.f3200a);
        }
        C1478a c11 = sVar.c();
        int a9 = c11.a(12);
        if (a9 != 0) {
            s9 = ((ByteBuffer) c11.f3203d).getShort(a9 + c11.f3200a);
        }
        short s10 = (short) ((int) (((float) s9) * this.f20782d));
        this.f20781c = s10;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s10;
    }
}
