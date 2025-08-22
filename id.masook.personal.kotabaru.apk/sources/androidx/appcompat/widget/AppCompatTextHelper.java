package androidx.appcompat.widget;

import X.b;
import X.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import g6.V;
import h.C1014a;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.jvm.internal.j;
import p.K;
import p.N;
import p.O;
import p.U0;
import p.X;
import p.r;

public final class AppCompatTextHelper {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f6975a;

    /* renamed from: b  reason: collision with root package name */
    public U0 f6976b;

    /* renamed from: c  reason: collision with root package name */
    public U0 f6977c;

    /* renamed from: d  reason: collision with root package name */
    public U0 f6978d;

    /* renamed from: e  reason: collision with root package name */
    public U0 f6979e;

    /* renamed from: f  reason: collision with root package name */
    public U0 f6980f;

    /* renamed from: g  reason: collision with root package name */
    public U0 f6981g;

    /* renamed from: h  reason: collision with root package name */
    public U0 f6982h;

    /* renamed from: i  reason: collision with root package name */
    public final X f6983i;
    public int j = 0;

    /* renamed from: k  reason: collision with root package name */
    public int f6984k = -1;

    /* renamed from: l  reason: collision with root package name */
    public Typeface f6985l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6986m;

    public AppCompatTextHelper(TextView textView) {
        this.f6975a = textView;
        this.f6983i = new X(textView);
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, p.U0] */
    public static U0 c(Context context, r rVar, int i6) {
        ColorStateList i9;
        synchronized (rVar) {
            i9 = rVar.f21894a.i(context, i6);
        }
        if (i9 == null) {
            return null;
        }
        ? obj = new Object();
        obj.f21731b = true;
        obj.f21732c = i9;
        return obj;
    }

    public static void h(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i6;
        int i9;
        CharSequence charSequence;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 && inputConnection != null) {
            CharSequence text = textView.getText();
            if (i10 >= 30) {
                b.a(editorInfo, text);
                return;
            }
            text.getClass();
            if (i10 >= 30) {
                b.a(editorInfo, text);
                return;
            }
            int i11 = editorInfo.initialSelStart;
            int i12 = editorInfo.initialSelEnd;
            if (i11 > i12) {
                i6 = i12;
            } else {
                i6 = i11;
            }
            if (i11 <= i12) {
                i11 = i12;
            }
            int length = text.length();
            if (i6 < 0 || i11 > length) {
                c.a(editorInfo, (CharSequence) null, 0, 0);
                return;
            }
            int i13 = editorInfo.inputType & 4095;
            if (i13 == 129 || i13 == 225 || i13 == 18) {
                c.a(editorInfo, (CharSequence) null, 0, 0);
            } else if (length <= 2048) {
                c.a(editorInfo, text, i6, i11);
            } else {
                int i14 = i11 - i6;
                if (i14 > 1024) {
                    i9 = 0;
                } else {
                    i9 = i14;
                }
                int i15 = 2048 - i9;
                int min = Math.min(text.length() - i11, i15 - Math.min(i6, (int) (((double) i15) * 0.8d)));
                int min2 = Math.min(i6, i15 - min);
                int i16 = i6 - min2;
                if (Character.isLowSurrogate(text.charAt(i16))) {
                    i16++;
                    min2--;
                }
                if (Character.isHighSurrogate(text.charAt((i11 + min) - 1))) {
                    min--;
                }
                int i17 = min2 + i9;
                int i18 = i17 + min;
                if (i9 != i14) {
                    charSequence = TextUtils.concat(new CharSequence[]{text.subSequence(i16, i16 + min2), text.subSequence(i11, min + i11)});
                } else {
                    charSequence = text.subSequence(i16, i18 + i16);
                }
                c.a(editorInfo, charSequence, min2, i17);
            }
        }
    }

    public final void a(Drawable drawable, U0 u02) {
        if (drawable != null && u02 != null) {
            r.e(drawable, u02, this.f6975a.getDrawableState());
        }
    }

    public final void b() {
        U0 u02 = this.f6976b;
        TextView textView = this.f6975a;
        if (!(u02 == null && this.f6977c == null && this.f6978d == null && this.f6979e == null)) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f6976b);
            a(compoundDrawables[1], this.f6977c);
            a(compoundDrawables[2], this.f6978d);
            a(compoundDrawables[3], this.f6979e);
        }
        if (this.f6980f != null || this.f6981g != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f6980f);
            a(compoundDrawablesRelative[2], this.f6981g);
        }
    }

    public final ColorStateList d() {
        U0 u02 = this.f6982h;
        if (u02 != null) {
            return (ColorStateList) u02.f21732c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        U0 u02 = this.f6982h;
        if (u02 != null) {
            return (PorterDuff.Mode) u02.f21733d;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x0234  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0244  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x024a  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0253  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0258  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0260  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0265  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0284  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x02a8  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x02de  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0323  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x032a  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x0332  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x0337  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0340  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x0346  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x034e  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0353  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x035c  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0361  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0369  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x036e  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x03c3  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x03c9  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x03ce  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x03d4  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x03e2  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x0405  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x0415  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x0429  */
    /* JADX WARNING: Removed duplicated region for block: B:254:0x0447  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x0450  */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x0455  */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x045e  */
    /* JADX WARNING: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0121  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(android.util.AttributeSet r29, int r30) {
        /*
            r28 = this;
            r0 = r28
            r8 = r29
            r9 = r30
            android.widget.TextView r10 = r0.f6975a
            android.content.Context r11 = r10.getContext()
            p.r r12 = p.r.a()
            int[] r3 = h.C1014a.f16812h
            g6.V r13 = g6.V.X(r11, r8, r3, r9)
            android.content.Context r2 = r10.getContext()
            r7 = 0
            java.lang.Object r1 = r13.f16483c
            r5 = r1
            android.content.res.TypedArray r5 = (android.content.res.TypedArray) r5
            r1 = r10
            r4 = r29
            r6 = r30
            androidx.core.view.ViewCompat.a0(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r1 = r13.f16483c
            android.content.res.TypedArray r1 = (android.content.res.TypedArray) r1
            r14 = 0
            r15 = -1
            int r2 = r1.getResourceId(r14, r15)
            r7 = 3
            boolean r3 = r1.hasValue(r7)
            if (r3 == 0) goto L_0x0043
            int r3 = r1.getResourceId(r7, r14)
            p.U0 r3 = c(r11, r12, r3)
            r0.f6976b = r3
        L_0x0043:
            r6 = 1
            boolean r3 = r1.hasValue(r6)
            if (r3 == 0) goto L_0x0054
            int r3 = r1.getResourceId(r6, r14)
            p.U0 r3 = c(r11, r12, r3)
            r0.f6977c = r3
        L_0x0054:
            r5 = 4
            boolean r3 = r1.hasValue(r5)
            if (r3 == 0) goto L_0x0065
            int r3 = r1.getResourceId(r5, r14)
            p.U0 r3 = c(r11, r12, r3)
            r0.f6978d = r3
        L_0x0065:
            r4 = 2
            boolean r3 = r1.hasValue(r4)
            if (r3 == 0) goto L_0x0076
            int r3 = r1.getResourceId(r4, r14)
            p.U0 r3 = c(r11, r12, r3)
            r0.f6979e = r3
        L_0x0076:
            r3 = 5
            boolean r16 = r1.hasValue(r3)
            if (r16 == 0) goto L_0x0087
            int r4 = r1.getResourceId(r3, r14)
            p.U0 r4 = c(r11, r12, r4)
            r0.f6980f = r4
        L_0x0087:
            r4 = 6
            boolean r17 = r1.hasValue(r4)
            if (r17 == 0) goto L_0x0098
            int r1 = r1.getResourceId(r4, r14)
            p.U0 r1 = c(r11, r12, r1)
            r0.f6981g = r1
        L_0x0098:
            r13.Z()
            android.text.method.TransformationMethod r1 = r10.getTransformationMethod()
            boolean r1 = r1 instanceof android.text.method.PasswordTransformationMethod
            int[] r13 = h.C1014a.f16827y
            r6 = 23
            r4 = 14
            if (r2 == r15) goto L_0x0126
            g6.V r3 = new g6.V
            android.content.res.TypedArray r2 = r11.obtainStyledAttributes(r2, r13)
            r3.<init>((android.content.Context) r11, (android.content.res.TypedArray) r2)
            if (r1 != 0) goto L_0x00c1
            boolean r22 = r2.hasValue(r4)
            if (r22 == 0) goto L_0x00c1
            boolean r22 = r2.getBoolean(r4, r14)
            r23 = 1
            goto L_0x00c5
        L_0x00c1:
            r22 = 0
            r23 = 0
        L_0x00c5:
            r0.n(r11, r3)
            int r15 = android.os.Build.VERSION.SDK_INT
            if (r15 >= r6) goto L_0x00fa
            boolean r24 = r2.hasValue(r7)
            if (r24 == 0) goto L_0x00d7
            android.content.res.ColorStateList r24 = r3.P(r7)
            goto L_0x00d9
        L_0x00d7:
            r24 = 0
        L_0x00d9:
            boolean r25 = r2.hasValue(r5)
            if (r25 == 0) goto L_0x00e5
            android.content.res.ColorStateList r25 = r3.P(r5)
            r5 = 5
            goto L_0x00e8
        L_0x00e5:
            r5 = 5
            r25 = 0
        L_0x00e8:
            boolean r17 = r2.hasValue(r5)
            if (r17 == 0) goto L_0x00f5
            android.content.res.ColorStateList r26 = r3.P(r5)
            r5 = 15
            goto L_0x0101
        L_0x00f5:
            r5 = 15
        L_0x00f7:
            r26 = 0
            goto L_0x0101
        L_0x00fa:
            r5 = 15
            r24 = 0
            r25 = 0
            goto L_0x00f7
        L_0x0101:
            boolean r20 = r2.hasValue(r5)
            if (r20 == 0) goto L_0x010e
            java.lang.String r27 = r2.getString(r5)
            r5 = 26
            goto L_0x0112
        L_0x010e:
            r5 = 26
            r27 = 0
        L_0x0112:
            if (r15 < r5) goto L_0x0121
            r5 = 13
            boolean r15 = r2.hasValue(r5)
            if (r15 == 0) goto L_0x0121
            java.lang.String r2 = r2.getString(r5)
            goto L_0x0122
        L_0x0121:
            r2 = 0
        L_0x0122:
            r3.Z()
            goto L_0x0133
        L_0x0126:
            r2 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
        L_0x0133:
            g6.V r3 = new g6.V
            android.content.res.TypedArray r5 = r11.obtainStyledAttributes(r8, r13, r9, r14)
            r3.<init>((android.content.Context) r11, (android.content.res.TypedArray) r5)
            if (r1 != 0) goto L_0x014d
            boolean r13 = r5.hasValue(r4)
            if (r13 == 0) goto L_0x014d
            boolean r22 = r5.getBoolean(r4, r14)
            r4 = r22
            r23 = 1
            goto L_0x014f
        L_0x014d:
            r4 = r22
        L_0x014f:
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 >= r6) goto L_0x0173
            boolean r6 = r5.hasValue(r7)
            if (r6 == 0) goto L_0x015d
            android.content.res.ColorStateList r24 = r3.P(r7)
        L_0x015d:
            r6 = 4
            boolean r15 = r5.hasValue(r6)
            if (r15 == 0) goto L_0x0168
            android.content.res.ColorStateList r25 = r3.P(r6)
        L_0x0168:
            r15 = 5
            boolean r17 = r5.hasValue(r15)
            if (r17 == 0) goto L_0x0173
            android.content.res.ColorStateList r26 = r3.P(r15)
        L_0x0173:
            r6 = r24
            r7 = r25
            r15 = r26
            r14 = 15
            boolean r24 = r5.hasValue(r14)
            if (r24 == 0) goto L_0x0185
            java.lang.String r27 = r5.getString(r14)
        L_0x0185:
            r19 = r2
            r14 = r27
            r2 = 26
            if (r13 < r2) goto L_0x019e
            r2 = 13
            boolean r21 = r5.hasValue(r2)
            if (r21 == 0) goto L_0x0199
            java.lang.String r19 = r5.getString(r2)
        L_0x0199:
            r2 = r19
            r19 = r12
            goto L_0x01a1
        L_0x019e:
            r2 = 13
            goto L_0x0199
        L_0x01a1:
            r12 = 28
            if (r13 < r12) goto L_0x01b7
            r12 = 0
            boolean r22 = r5.hasValue(r12)
            if (r22 == 0) goto L_0x01b7
            r8 = -1
            int r5 = r5.getDimensionPixelSize(r12, r8)
            if (r5 != 0) goto L_0x01b7
            r5 = 0
            r10.setTextSize(r12, r5)
        L_0x01b7:
            r0.n(r11, r3)
            r3.Z()
            if (r6 == 0) goto L_0x01c2
            r10.setTextColor(r6)
        L_0x01c2:
            if (r7 == 0) goto L_0x01c7
            r10.setHintTextColor(r7)
        L_0x01c7:
            if (r15 == 0) goto L_0x01cc
            r10.setLinkTextColor(r15)
        L_0x01cc:
            if (r1 != 0) goto L_0x01d3
            if (r23 == 0) goto L_0x01d3
            r10.setAllCaps(r4)
        L_0x01d3:
            android.graphics.Typeface r1 = r0.f6985l
            if (r1 == 0) goto L_0x01e5
            int r3 = r0.f6984k
            r4 = -1
            if (r3 != r4) goto L_0x01e2
            int r3 = r0.j
            r10.setTypeface(r1, r3)
            goto L_0x01e5
        L_0x01e2:
            r10.setTypeface(r1)
        L_0x01e5:
            if (r2 == 0) goto L_0x01ea
            p.N.d(r10, r2)
        L_0x01ea:
            if (r14 == 0) goto L_0x01f7
            r1 = 24
            if (r13 < r1) goto L_0x01f9
            android.os.LocaleList r1 = p.M.a(r14)
            p.M.b(r10, r1)
        L_0x01f7:
            r2 = 0
            goto L_0x0209
        L_0x01f9:
            java.lang.String r1 = ","
            java.lang.String[] r1 = r14.split(r1)
            r2 = 0
            r1 = r1[r2]
            java.util.Locale r1 = p.L.a(r1)
            r10.setTextLocale(r1)
        L_0x0209:
            int[] r8 = h.C1014a.f16813i
            p.X r12 = r0.f6983i
            android.content.Context r13 = r12.j
            r14 = r29
            android.content.res.TypedArray r15 = r13.obtainStyledAttributes(r14, r8, r9, r2)
            android.widget.TextView r1 = r12.f21746i
            android.content.Context r2 = r1.getContext()
            r7 = 0
            r3 = 13
            r4 = 15
            r5 = 5
            r6 = 0
            r3 = r8
            r4 = r29
            r5 = r15
            r0 = 1
            r6 = r30
            r9 = 3
            androidx.core.view.ViewCompat.a0(r1, r2, r3, r4, r5, r6, r7)
            r1 = 5
            boolean r2 = r15.hasValue(r1)
            if (r2 == 0) goto L_0x023b
            r2 = 0
            int r3 = r15.getInt(r1, r2)
            r12.f21738a = r3
        L_0x023b:
            r2 = 4
            boolean r3 = r15.hasValue(r2)
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r3 == 0) goto L_0x024a
            float r2 = r15.getDimension(r2, r4)
        L_0x0248:
            r3 = 2
            goto L_0x024d
        L_0x024a:
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x0248
        L_0x024d:
            boolean r5 = r15.hasValue(r3)
            if (r5 == 0) goto L_0x0258
            float r5 = r15.getDimension(r3, r4)
            goto L_0x025a
        L_0x0258:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x025a:
            boolean r6 = r15.hasValue(r0)
            if (r6 == 0) goto L_0x0265
            float r6 = r15.getDimension(r0, r4)
            goto L_0x0267
        L_0x0265:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x0267:
            boolean r7 = r15.hasValue(r9)
            if (r7 == 0) goto L_0x029f
            r7 = 0
            int r1 = r15.getResourceId(r9, r7)
            if (r1 <= 0) goto L_0x029f
            android.content.res.Resources r7 = r15.getResources()
            android.content.res.TypedArray r1 = r7.obtainTypedArray(r1)
            int r7 = r1.length()
            int[] r9 = new int[r7]
            if (r7 <= 0) goto L_0x029c
            r3 = 0
        L_0x0285:
            if (r3 >= r7) goto L_0x0293
            r4 = -1
            int r18 = r1.getDimensionPixelSize(r3, r4)
            r9[r3] = r18
            int r3 = r3 + 1
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x0285
        L_0x0293:
            int[] r3 = p.X.b(r9)
            r12.f21743f = r3
            r12.i()
        L_0x029c:
            r1.recycle()
        L_0x029f:
            r15.recycle()
            boolean r1 = r12.j()
            if (r1 == 0) goto L_0x02de
            int r1 = r12.f21738a
            if (r1 != r0) goto L_0x02e1
            boolean r1 = r12.f21744g
            if (r1 != 0) goto L_0x02da
            android.content.res.Resources r1 = r13.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r4 != 0) goto L_0x02c6
            r4 = 1094713344(0x41400000, float:12.0)
            r7 = 2
            float r5 = android.util.TypedValue.applyDimension(r7, r4, r1)
            goto L_0x02c7
        L_0x02c6:
            r7 = 2
        L_0x02c7:
            int r4 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r4 != 0) goto L_0x02d1
            r4 = 1121976320(0x42e00000, float:112.0)
            float r6 = android.util.TypedValue.applyDimension(r7, r4, r1)
        L_0x02d1:
            int r1 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x02d7
            r2 = 1065353216(0x3f800000, float:1.0)
        L_0x02d7:
            r12.k(r5, r6, r2)
        L_0x02da:
            r12.h()
            goto L_0x02e1
        L_0x02de:
            r1 = 0
            r12.f21738a = r1
        L_0x02e1:
            boolean r1 = p.l1.f21860c
            if (r1 == 0) goto L_0x0314
            int r1 = r12.f21738a
            if (r1 == 0) goto L_0x0314
            int[] r1 = r12.f21743f
            int r2 = r1.length
            if (r2 <= 0) goto L_0x0314
            int r2 = p.N.a(r10)
            float r2 = (float) r2
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x0310
            float r1 = r12.f21741d
            int r1 = java.lang.Math.round(r1)
            float r2 = r12.f21742e
            int r2 = java.lang.Math.round(r2)
            float r3 = r12.f21740c
            int r3 = java.lang.Math.round(r3)
            r4 = 0
            p.N.b(r10, r1, r2, r3, r4)
            goto L_0x0314
        L_0x0310:
            r4 = 0
            p.N.c(r10, r1, r4)
        L_0x0314:
            android.content.res.TypedArray r1 = r11.obtainStyledAttributes(r14, r8)
            r2 = 8
            r3 = -1
            int r2 = r1.getResourceId(r2, r3)
            r4 = r19
            if (r2 == r3) goto L_0x032a
            android.graphics.drawable.Drawable r2 = r4.b(r11, r2)
        L_0x0327:
            r5 = 13
            goto L_0x032c
        L_0x032a:
            r2 = 0
            goto L_0x0327
        L_0x032c:
            int r5 = r1.getResourceId(r5, r3)
            if (r5 == r3) goto L_0x0337
            android.graphics.drawable.Drawable r5 = r4.b(r11, r5)
            goto L_0x0338
        L_0x0337:
            r5 = 0
        L_0x0338:
            r6 = 9
            int r6 = r1.getResourceId(r6, r3)
            if (r6 == r3) goto L_0x0346
            android.graphics.drawable.Drawable r6 = r4.b(r11, r6)
        L_0x0344:
            r7 = 6
            goto L_0x0348
        L_0x0346:
            r6 = 0
            goto L_0x0344
        L_0x0348:
            int r7 = r1.getResourceId(r7, r3)
            if (r7 == r3) goto L_0x0353
            android.graphics.drawable.Drawable r7 = r4.b(r11, r7)
            goto L_0x0354
        L_0x0353:
            r7 = 0
        L_0x0354:
            r8 = 10
            int r8 = r1.getResourceId(r8, r3)
            if (r8 == r3) goto L_0x0361
            android.graphics.drawable.Drawable r8 = r4.b(r11, r8)
            goto L_0x0362
        L_0x0361:
            r8 = 0
        L_0x0362:
            r9 = 7
            int r9 = r1.getResourceId(r9, r3)
            if (r9 == r3) goto L_0x036e
            android.graphics.drawable.Drawable r3 = r4.b(r11, r9)
            goto L_0x036f
        L_0x036e:
            r3 = 0
        L_0x036f:
            if (r8 != 0) goto L_0x03bc
            if (r3 == 0) goto L_0x0374
            goto L_0x03bc
        L_0x0374:
            if (r2 != 0) goto L_0x037c
            if (r5 != 0) goto L_0x037c
            if (r6 != 0) goto L_0x037c
            if (r7 == 0) goto L_0x03da
        L_0x037c:
            android.graphics.drawable.Drawable[] r3 = r10.getCompoundDrawablesRelative()
            r4 = 0
            r8 = r3[r4]
            if (r8 != 0) goto L_0x038a
            r9 = 2
            r12 = r3[r9]
            if (r12 == 0) goto L_0x038c
        L_0x038a:
            r4 = 3
            goto L_0x03aa
        L_0x038c:
            android.graphics.drawable.Drawable[] r3 = r10.getCompoundDrawables()
            if (r2 == 0) goto L_0x0393
            goto L_0x0395
        L_0x0393:
            r2 = r3[r4]
        L_0x0395:
            if (r5 == 0) goto L_0x0398
            goto L_0x039a
        L_0x0398:
            r5 = r3[r0]
        L_0x039a:
            if (r6 == 0) goto L_0x039d
            goto L_0x03a0
        L_0x039d:
            r0 = 2
            r6 = r3[r0]
        L_0x03a0:
            if (r7 == 0) goto L_0x03a3
            goto L_0x03a6
        L_0x03a3:
            r4 = 3
            r7 = r3[r4]
        L_0x03a6:
            r10.setCompoundDrawablesWithIntrinsicBounds(r2, r5, r6, r7)
            goto L_0x03da
        L_0x03aa:
            if (r5 == 0) goto L_0x03ad
            goto L_0x03af
        L_0x03ad:
            r5 = r3[r0]
        L_0x03af:
            if (r7 == 0) goto L_0x03b3
        L_0x03b1:
            r0 = 2
            goto L_0x03b6
        L_0x03b3:
            r7 = r3[r4]
            goto L_0x03b1
        L_0x03b6:
            r0 = r3[r0]
            r10.setCompoundDrawablesRelativeWithIntrinsicBounds(r8, r5, r0, r7)
            goto L_0x03da
        L_0x03bc:
            android.graphics.drawable.Drawable[] r2 = r10.getCompoundDrawablesRelative()
            if (r8 == 0) goto L_0x03c3
            goto L_0x03c6
        L_0x03c3:
            r4 = 0
            r8 = r2[r4]
        L_0x03c6:
            if (r5 == 0) goto L_0x03c9
            goto L_0x03cb
        L_0x03c9:
            r5 = r2[r0]
        L_0x03cb:
            if (r3 == 0) goto L_0x03ce
            goto L_0x03d1
        L_0x03ce:
            r0 = 2
            r3 = r2[r0]
        L_0x03d1:
            if (r7 == 0) goto L_0x03d4
            goto L_0x03d7
        L_0x03d4:
            r0 = 3
            r7 = r2[r0]
        L_0x03d7:
            r10.setCompoundDrawablesRelativeWithIntrinsicBounds(r8, r5, r3, r7)
        L_0x03da:
            r0 = 11
            boolean r2 = r1.hasValue(r0)
            if (r2 == 0) goto L_0x03fd
            boolean r2 = r1.hasValue(r0)
            if (r2 == 0) goto L_0x03f6
            r2 = 0
            int r2 = r1.getResourceId(r0, r2)
            if (r2 == 0) goto L_0x03f6
            android.content.res.ColorStateList r2 = K.e.d(r11, r2)
            if (r2 == 0) goto L_0x03f6
            goto L_0x03fa
        L_0x03f6:
            android.content.res.ColorStateList r2 = r1.getColorStateList(r0)
        L_0x03fa:
            Y.k.h(r10, r2)
        L_0x03fd:
            r0 = 12
            boolean r2 = r1.hasValue(r0)
            if (r2 == 0) goto L_0x0415
            r2 = -1
            int r0 = r1.getInt(r0, r2)
            r3 = 0
            android.graphics.PorterDuff$Mode r0 = p.C1524f0.c(r0, r3)
            Y.k.i(r10, r0)
        L_0x0412:
            r0 = 15
            goto L_0x0417
        L_0x0415:
            r2 = -1
            goto L_0x0412
        L_0x0417:
            int r0 = r1.getDimensionPixelSize(r0, r2)
            r3 = 18
            int r3 = r1.getDimensionPixelSize(r3, r2)
            r2 = 19
            boolean r4 = r1.hasValue(r2)
            if (r4 == 0) goto L_0x0447
            android.util.TypedValue r4 = r1.peekValue(r2)
            if (r4 == 0) goto L_0x043f
            int r5 = r4.type
            r6 = 5
            if (r5 != r6) goto L_0x043f
            int r2 = r4.data
            r8 = r2 & 15
            float r2 = android.util.TypedValue.complexToFloat(r2)
            r4 = r8
            r8 = -1
            goto L_0x044b
        L_0x043f:
            r8 = -1
            int r2 = r1.getDimensionPixelSize(r2, r8)
            float r2 = (float) r2
        L_0x0445:
            r4 = -1
            goto L_0x044b
        L_0x0447:
            r8 = -1
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x0445
        L_0x044b:
            r1.recycle()
            if (r0 == r8) goto L_0x0453
            Y.k.k(r10, r0)
        L_0x0453:
            if (r3 == r8) goto L_0x0458
            Y.k.l(r10, r3)
        L_0x0458:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x0482
            if (r4 != r8) goto L_0x0465
            int r0 = (int) r2
            Y.k.m(r10, r0)
            goto L_0x0482
        L_0x0465:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L_0x046f
            V.C0212w.k(r10, r4, r2)
            goto L_0x0482
        L_0x046f:
            android.content.res.Resources r0 = r10.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r2, r0)
            int r0 = java.lang.Math.round(r0)
            Y.k.m(r10, r0)
        L_0x0482:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatTextHelper.f(android.util.AttributeSet, int):void");
    }

    public final void g(Context context, int i6) {
        String string;
        ColorStateList P9;
        ColorStateList P10;
        ColorStateList P11;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, C1014a.f16827y);
        V v9 = new V(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f6975a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 23) {
            if (obtainStyledAttributes.hasValue(3) && (P11 = v9.P(3)) != null) {
                textView.setTextColor(P11);
            }
            if (obtainStyledAttributes.hasValue(5) && (P10 = v9.P(5)) != null) {
                textView.setLinkTextColor(P10);
            }
            if (obtainStyledAttributes.hasValue(4) && (P9 = v9.P(4)) != null) {
                textView.setHintTextColor(P9);
            }
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, v9);
        if (i9 >= 26 && obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            N.d(textView, string);
        }
        v9.Z();
        Typeface typeface = this.f6985l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void i(int i6, int i9, int i10, int i11) {
        X x = this.f6983i;
        if (x.j()) {
            DisplayMetrics displayMetrics = x.j.getResources().getDisplayMetrics();
            x.k(TypedValue.applyDimension(i11, (float) i6, displayMetrics), TypedValue.applyDimension(i11, (float) i9, displayMetrics), TypedValue.applyDimension(i11, (float) i10, displayMetrics));
            if (x.h()) {
                x.a();
            }
        }
    }

    public final void j(int[] iArr, int i6) {
        X x = this.f6983i;
        if (x.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i6 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = x.j.getResources().getDisplayMetrics();
                    for (int i9 = 0; i9 < length; i9++) {
                        iArr2[i9] = Math.round(TypedValue.applyDimension(i6, (float) iArr[i9], displayMetrics));
                    }
                }
                x.f21743f = X.b(iArr2);
                if (!x.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                x.f21744g = false;
            }
            if (x.h()) {
                x.a();
            }
        }
    }

    public final void k(int i6) {
        X x = this.f6983i;
        if (!x.j()) {
            return;
        }
        if (i6 == 0) {
            x.f21738a = 0;
            x.f21741d = -1.0f;
            x.f21742e = -1.0f;
            x.f21740c = -1.0f;
            x.f21743f = new int[0];
            x.f21739b = false;
        } else if (i6 == 1) {
            DisplayMetrics displayMetrics = x.j.getResources().getDisplayMetrics();
            x.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (x.h()) {
                x.a();
            }
        } else {
            throw new IllegalArgumentException(j.e(i6, "Unknown auto-size text type: "));
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, p.U0] */
    public final void l(ColorStateList colorStateList) {
        boolean z9;
        if (this.f6982h == null) {
            this.f6982h = new Object();
        }
        U0 u02 = this.f6982h;
        u02.f21732c = colorStateList;
        if (colorStateList != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        u02.f21731b = z9;
        this.f6976b = u02;
        this.f6977c = u02;
        this.f6978d = u02;
        this.f6979e = u02;
        this.f6980f = u02;
        this.f6981g = u02;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, p.U0] */
    public final void m(PorterDuff.Mode mode) {
        boolean z9;
        if (this.f6982h == null) {
            this.f6982h = new Object();
        }
        U0 u02 = this.f6982h;
        u02.f21733d = mode;
        if (mode != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        u02.f21730a = z9;
        this.f6976b = u02;
        this.f6977c = u02;
        this.f6978d = u02;
        this.f6979e = u02;
        this.f6980f = u02;
        this.f6981g = u02;
    }

    public final void n(Context context, V v9) {
        String string;
        boolean z9;
        boolean z10;
        int i6 = this.j;
        TypedArray typedArray = (TypedArray) v9.f16483c;
        this.j = typedArray.getInt(2, i6);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            int i10 = typedArray.getInt(11, -1);
            this.f6984k = i10;
            if (i10 != -1) {
                this.j &= 2;
            }
        }
        int i11 = 10;
        boolean z11 = false;
        if (typedArray.hasValue(10) || typedArray.hasValue(12)) {
            this.f6985l = null;
            if (typedArray.hasValue(12)) {
                i11 = 12;
            }
            int i12 = this.f6984k;
            int i13 = this.j;
            if (!context.isRestricted()) {
                try {
                    Typeface S9 = v9.S(i11, this.j, new K(this, i12, i13, new WeakReference(this.f6975a)));
                    if (S9 != null) {
                        if (i9 < 28 || this.f6984k == -1) {
                            this.f6985l = S9;
                        } else {
                            Typeface create = Typeface.create(S9, 0);
                            int i14 = this.f6984k;
                            if ((this.j & 2) != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            this.f6985l = O.a(create, i14, z10);
                        }
                    }
                    if (this.f6985l == null) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    this.f6986m = z9;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f6985l == null && (string = typedArray.getString(i11)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f6984k == -1) {
                    this.f6985l = Typeface.create(string, this.j);
                    return;
                }
                Typeface create2 = Typeface.create(string, 0);
                int i15 = this.f6984k;
                if ((this.j & 2) != 0) {
                    z11 = true;
                }
                this.f6985l = O.a(create2, i15, z11);
            }
        } else if (typedArray.hasValue(1)) {
            this.f6986m = false;
            int i16 = typedArray.getInt(1, 1);
            if (i16 == 1) {
                this.f6985l = Typeface.SANS_SERIF;
            } else if (i16 == 2) {
                this.f6985l = Typeface.SERIF;
            } else if (i16 == 3) {
                this.f6985l = Typeface.MONOSPACE;
            }
        }
    }
}
