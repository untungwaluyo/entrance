package o3;

import F3.f;
import F3.g;
import F3.k;
import F3.u;
import K5.e;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import androidx.core.view.ViewCompat;
import com.google.android.material.button.MaterialButton;
import id.masook.personal.kotabaru.R;

/* renamed from: o3.c  reason: case insensitive filesystem */
public final class C1499c {

    /* renamed from: u  reason: collision with root package name */
    public static final boolean f21262u = true;

    /* renamed from: v  reason: collision with root package name */
    public static final boolean f21263v;

    /* renamed from: a  reason: collision with root package name */
    public final MaterialButton f21264a;

    /* renamed from: b  reason: collision with root package name */
    public k f21265b;

    /* renamed from: c  reason: collision with root package name */
    public int f21266c;

    /* renamed from: d  reason: collision with root package name */
    public int f21267d;

    /* renamed from: e  reason: collision with root package name */
    public int f21268e;

    /* renamed from: f  reason: collision with root package name */
    public int f21269f;

    /* renamed from: g  reason: collision with root package name */
    public int f21270g;

    /* renamed from: h  reason: collision with root package name */
    public int f21271h;

    /* renamed from: i  reason: collision with root package name */
    public PorterDuff.Mode f21272i;
    public ColorStateList j;

    /* renamed from: k  reason: collision with root package name */
    public ColorStateList f21273k;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f21274l;

    /* renamed from: m  reason: collision with root package name */
    public Drawable f21275m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f21276n = false;

    /* renamed from: o  reason: collision with root package name */
    public boolean f21277o = false;

    /* renamed from: p  reason: collision with root package name */
    public boolean f21278p = false;

    /* renamed from: q  reason: collision with root package name */
    public boolean f21279q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f21280r = true;

    /* renamed from: s  reason: collision with root package name */
    public LayerDrawable f21281s;

    /* renamed from: t  reason: collision with root package name */
    public int f21282t;

    static {
        int i6 = Build.VERSION.SDK_INT;
        boolean z9 = true;
        if (i6 > 22) {
            z9 = false;
        }
        f21263v = z9;
    }

    public C1499c(MaterialButton materialButton, k kVar) {
        this.f21264a = materialButton;
        this.f21265b = kVar;
    }

    public final u a() {
        LayerDrawable layerDrawable = this.f21281s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        if (this.f21281s.getNumberOfLayers() > 2) {
            return (u) this.f21281s.getDrawable(2);
        }
        return (u) this.f21281s.getDrawable(1);
    }

    public final g b(boolean z9) {
        LayerDrawable layerDrawable = this.f21281s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        if (f21262u) {
            return (g) ((LayerDrawable) ((InsetDrawable) this.f21281s.getDrawable(0)).getDrawable()).getDrawable(z9 ^ true ? 1 : 0);
        }
        return (g) this.f21281s.getDrawable(z9 ^ true ? 1 : 0);
    }

    public final void c(k kVar) {
        this.f21265b = kVar;
        if (!f21263v || this.f21277o) {
            if (b(false) != null) {
                b(false).setShapeAppearanceModel(kVar);
            }
            if (b(true) != null) {
                b(true).setShapeAppearanceModel(kVar);
            }
            if (a() != null) {
                a().setShapeAppearanceModel(kVar);
                return;
            }
            return;
        }
        MaterialButton materialButton = this.f21264a;
        int x = ViewCompat.x(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int w7 = ViewCompat.w(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        e();
        ViewCompat.n0(materialButton, x, paddingTop, w7, paddingBottom);
    }

    public final void d(int i6, int i9) {
        MaterialButton materialButton = this.f21264a;
        int x = ViewCompat.x(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int w7 = ViewCompat.w(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        int i10 = this.f21268e;
        int i11 = this.f21269f;
        this.f21269f = i9;
        this.f21268e = i6;
        if (!this.f21277o) {
            e();
        }
        ViewCompat.n0(materialButton, x, (paddingTop + i6) - i10, w7, (paddingBottom + i9) - i11);
    }

    /* JADX WARNING: type inference failed for: r8v2, types: [android.graphics.drawable.Drawable$ConstantState, D3.a] */
    /* JADX WARNING: type inference failed for: r6v11, types: [android.graphics.drawable.LayerDrawable, android.graphics.drawable.RippleDrawable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r14 = this;
            r0 = 1
            r1 = 2
            r2 = 0
            F3.g r3 = new F3.g
            F3.k r4 = r14.f21265b
            r3.<init>((F3.k) r4)
            com.google.android.material.button.MaterialButton r4 = r14.f21264a
            android.content.Context r5 = r4.getContext()
            r3.j(r5)
            android.content.res.ColorStateList r5 = r14.j
            r3.setTintList(r5)
            android.graphics.PorterDuff$Mode r5 = r14.f21272i
            if (r5 == 0) goto L_0x001f
            r3.setTintMode(r5)
        L_0x001f:
            int r5 = r14.f21271h
            float r5 = (float) r5
            android.content.res.ColorStateList r6 = r14.f21273k
            F3.f r7 = r3.f1209a
            r7.j = r5
            r3.invalidateSelf()
            F3.f r5 = r3.f1209a
            android.content.res.ColorStateList r7 = r5.f1194d
            if (r7 == r6) goto L_0x003a
            r5.f1194d = r6
            int[] r5 = r3.getState()
            r3.onStateChange(r5)
        L_0x003a:
            F3.g r5 = new F3.g
            F3.k r6 = r14.f21265b
            r5.<init>((F3.k) r6)
            r5.setTint(r2)
            int r6 = r14.f21271h
            float r6 = (float) r6
            boolean r7 = r14.f21276n
            if (r7 == 0) goto L_0x0053
            r7 = 2130903354(0x7f03013a, float:1.7413524E38)
            int r7 = K5.e.o(r4, r7)
            goto L_0x0054
        L_0x0053:
            r7 = 0
        L_0x0054:
            F3.f r8 = r5.f1209a
            r8.j = r6
            r5.invalidateSelf()
            android.content.res.ColorStateList r6 = android.content.res.ColorStateList.valueOf(r7)
            F3.f r7 = r5.f1209a
            android.content.res.ColorStateList r8 = r7.f1194d
            if (r8 == r6) goto L_0x006e
            r7.f1194d = r6
            int[] r6 = r5.getState()
            r5.onStateChange(r6)
        L_0x006e:
            boolean r6 = f21262u
            if (r6 == 0) goto L_0x00a8
            F3.g r6 = new F3.g
            F3.k r7 = r14.f21265b
            r6.<init>((F3.k) r7)
            r14.f21275m = r6
            r7 = -1
            r6.setTint(r7)
            android.graphics.drawable.RippleDrawable r6 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r7 = r14.f21274l
            android.content.res.ColorStateList r7 = D3.d.c(r7)
            android.graphics.drawable.LayerDrawable r9 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            r1[r2] = r5
            r1[r0] = r3
            r9.<init>(r1)
            android.graphics.drawable.InsetDrawable r0 = new android.graphics.drawable.InsetDrawable
            int r10 = r14.f21266c
            int r11 = r14.f21268e
            int r12 = r14.f21267d
            int r13 = r14.f21269f
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13)
            android.graphics.drawable.Drawable r1 = r14.f21275m
            r6.<init>(r7, r0, r1)
            r14.f21281s = r6
            goto L_0x00e8
        L_0x00a8:
            D3.b r6 = new D3.b
            F3.k r7 = r14.f21265b
            D3.a r8 = new D3.a
            F3.g r9 = new F3.g
            r9.<init>((F3.k) r7)
            r8.<init>()
            r8.f616a = r9
            r8.f617b = r2
            r6.<init>(r8)
            r14.f21275m = r6
            android.content.res.ColorStateList r7 = r14.f21274l
            android.content.res.ColorStateList r7 = D3.d.c(r7)
            r6.setTintList(r7)
            android.graphics.drawable.LayerDrawable r9 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable r6 = r14.f21275m
            r7 = 3
            android.graphics.drawable.Drawable[] r7 = new android.graphics.drawable.Drawable[r7]
            r7[r2] = r5
            r7[r0] = r3
            r7[r1] = r6
            r9.<init>(r7)
            r14.f21281s = r9
            android.graphics.drawable.InsetDrawable r6 = new android.graphics.drawable.InsetDrawable
            int r10 = r14.f21266c
            int r11 = r14.f21268e
            int r12 = r14.f21267d
            int r13 = r14.f21269f
            r8 = r6
            r8.<init>(r9, r10, r11, r12, r13)
        L_0x00e8:
            r4.setInternalBackground(r6)
            F3.g r0 = r14.b(r2)
            if (r0 == 0) goto L_0x00fe
            int r1 = r14.f21282t
            float r1 = (float) r1
            r0.k(r1)
            int[] r1 = r4.getDrawableState()
            r0.setState(r1)
        L_0x00fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.C1499c.e():void");
    }

    public final void f() {
        int i6 = 0;
        g b9 = b(false);
        g b10 = b(true);
        if (b9 != null) {
            ColorStateList colorStateList = this.f21273k;
            b9.f1209a.j = (float) this.f21271h;
            b9.invalidateSelf();
            f fVar = b9.f1209a;
            if (fVar.f1194d != colorStateList) {
                fVar.f1194d = colorStateList;
                b9.onStateChange(b9.getState());
            }
            if (b10 != null) {
                float f9 = (float) this.f21271h;
                if (this.f21276n) {
                    i6 = e.o(this.f21264a, R.attr.colorSurface);
                }
                b10.f1209a.j = f9;
                b10.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(i6);
                f fVar2 = b10.f1209a;
                if (fVar2.f1194d != valueOf) {
                    fVar2.f1194d = valueOf;
                    b10.onStateChange(b10.getState());
                }
            }
        }
    }
}
