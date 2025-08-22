package p;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import android.widget.TextView;
import c1.K;
import com.bumptech.glide.d;

/* renamed from: p.q  reason: case insensitive filesystem */
public final class C1545q {

    /* renamed from: a  reason: collision with root package name */
    public ColorStateList f21886a = null;

    /* renamed from: b  reason: collision with root package name */
    public PorterDuff.Mode f21887b = null;

    /* renamed from: c  reason: collision with root package name */
    public boolean f21888c = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f21889d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f21890e;

    /* renamed from: f  reason: collision with root package name */
    public final TextView f21891f;

    public /* synthetic */ C1545q(TextView textView) {
        this.f21891f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f21891f;
        Drawable j = K.j(compoundButton);
        if (j == null) {
            return;
        }
        if (this.f21888c || this.f21889d) {
            Drawable mutate = d.H(j).mutate();
            if (this.f21888c) {
                mutate.setTintList(this.f21886a);
            }
            if (this.f21889d) {
                mutate.setTintMode(this.f21887b);
            }
            if (mutate.isStateful()) {
                mutate.setState(compoundButton.getDrawableState());
            }
            compoundButton.setButtonDrawable(mutate);
        }
    }

    public void b() {
        C1543p pVar = (C1543p) this.f21891f;
        Drawable checkMarkDrawable = pVar.getCheckMarkDrawable();
        if (checkMarkDrawable == null) {
            return;
        }
        if (this.f21888c || this.f21889d) {
            Drawable mutate = d.H(checkMarkDrawable).mutate();
            if (this.f21888c) {
                mutate.setTintList(this.f21886a);
            }
            if (this.f21889d) {
                mutate.setTintMode(this.f21887b);
            }
            if (mutate.isStateful()) {
                mutate.setState(pVar.getDrawableState());
            }
            pVar.setCheckMarkDrawable(mutate);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:1|2|(2:6|7)|9|10|(1:14)|15|(1:17)|18|(1:20)|21|22) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x003f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            android.widget.TextView r0 = r10.f21891f
            android.widget.CompoundButton r0 = (android.widget.CompoundButton) r0
            android.content.Context r1 = r0.getContext()
            int[] r3 = h.C1014a.f16816m
            g6.V r8 = g6.V.X(r1, r11, r3, r12)
            java.lang.Object r1 = r8.f16483c
            r9 = r1
            android.content.res.TypedArray r9 = (android.content.res.TypedArray) r9
            android.content.Context r2 = r0.getContext()
            r7 = 0
            java.lang.Object r1 = r8.f16483c
            r5 = r1
            android.content.res.TypedArray r5 = (android.content.res.TypedArray) r5
            r1 = r0
            r4 = r11
            r6 = r12
            androidx.core.view.ViewCompat.a0(r1, r2, r3, r4, r5, r6, r7)
            r11 = 1
            boolean r12 = r9.hasValue(r11)     // Catch:{ all -> 0x003d }
            r1 = 0
            if (r12 == 0) goto L_0x003f
            int r11 = r9.getResourceId(r11, r1)     // Catch:{ all -> 0x003d }
            if (r11 == 0) goto L_0x003f
            android.content.Context r12 = r0.getContext()     // Catch:{ NotFoundException -> 0x003f }
            android.graphics.drawable.Drawable r11 = w.C1807a.n(r12, r11)     // Catch:{ NotFoundException -> 0x003f }
            r0.setButtonDrawable(r11)     // Catch:{ NotFoundException -> 0x003f }
            goto L_0x0056
        L_0x003d:
            r11 = move-exception
            goto L_0x007c
        L_0x003f:
            boolean r11 = r9.hasValue(r1)     // Catch:{ all -> 0x003d }
            if (r11 == 0) goto L_0x0056
            int r11 = r9.getResourceId(r1, r1)     // Catch:{ all -> 0x003d }
            if (r11 == 0) goto L_0x0056
            android.content.Context r12 = r0.getContext()     // Catch:{ all -> 0x003d }
            android.graphics.drawable.Drawable r11 = w.C1807a.n(r12, r11)     // Catch:{ all -> 0x003d }
            r0.setButtonDrawable(r11)     // Catch:{ all -> 0x003d }
        L_0x0056:
            r11 = 2
            boolean r12 = r9.hasValue(r11)     // Catch:{ all -> 0x003d }
            if (r12 == 0) goto L_0x0064
            android.content.res.ColorStateList r11 = r8.P(r11)     // Catch:{ all -> 0x003d }
            r0.setButtonTintList(r11)     // Catch:{ all -> 0x003d }
        L_0x0064:
            r11 = 3
            boolean r12 = r9.hasValue(r11)     // Catch:{ all -> 0x003d }
            if (r12 == 0) goto L_0x0078
            r12 = -1
            int r11 = r9.getInt(r11, r12)     // Catch:{ all -> 0x003d }
            r12 = 0
            android.graphics.PorterDuff$Mode r11 = p.C1524f0.c(r11, r12)     // Catch:{ all -> 0x003d }
            r0.setButtonTintMode(r11)     // Catch:{ all -> 0x003d }
        L_0x0078:
            r8.Z()
            return
        L_0x007c:
            r8.Z()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C1545q.c(android.util.AttributeSet, int):void");
    }
}
