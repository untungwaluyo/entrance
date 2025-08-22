package E;

import B.d;
import B.h;
import android.view.ViewGroup;

public final class e extends ViewGroup.MarginLayoutParams {

    /* renamed from: A  reason: collision with root package name */
    public int f696A;

    /* renamed from: B  reason: collision with root package name */
    public int f697B;

    /* renamed from: C  reason: collision with root package name */
    public int f698C;

    /* renamed from: D  reason: collision with root package name */
    public int f699D;

    /* renamed from: E  reason: collision with root package name */
    public float f700E;

    /* renamed from: F  reason: collision with root package name */
    public float f701F;

    /* renamed from: G  reason: collision with root package name */
    public String f702G;

    /* renamed from: H  reason: collision with root package name */
    public float f703H;

    /* renamed from: I  reason: collision with root package name */
    public float f704I;

    /* renamed from: J  reason: collision with root package name */
    public int f705J;

    /* renamed from: K  reason: collision with root package name */
    public int f706K;

    /* renamed from: L  reason: collision with root package name */
    public int f707L;

    /* renamed from: M  reason: collision with root package name */
    public int f708M;

    /* renamed from: N  reason: collision with root package name */
    public int f709N;

    /* renamed from: O  reason: collision with root package name */
    public int f710O;

    /* renamed from: P  reason: collision with root package name */
    public int f711P;
    public int Q;

    /* renamed from: R  reason: collision with root package name */
    public float f712R;

    /* renamed from: S  reason: collision with root package name */
    public float f713S;

    /* renamed from: T  reason: collision with root package name */
    public int f714T;

    /* renamed from: U  reason: collision with root package name */
    public int f715U;

    /* renamed from: V  reason: collision with root package name */
    public int f716V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f717W;

    /* renamed from: X  reason: collision with root package name */
    public boolean f718X;

    /* renamed from: Y  reason: collision with root package name */
    public String f719Y;

    /* renamed from: Z  reason: collision with root package name */
    public int f720Z;

    /* renamed from: a  reason: collision with root package name */
    public int f721a;

    /* renamed from: a0  reason: collision with root package name */
    public boolean f722a0;

    /* renamed from: b  reason: collision with root package name */
    public int f723b;

    /* renamed from: b0  reason: collision with root package name */
    public boolean f724b0;

    /* renamed from: c  reason: collision with root package name */
    public float f725c;

    /* renamed from: c0  reason: collision with root package name */
    public boolean f726c0;

    /* renamed from: d  reason: collision with root package name */
    public boolean f727d;

    /* renamed from: d0  reason: collision with root package name */
    public boolean f728d0;

    /* renamed from: e  reason: collision with root package name */
    public int f729e;
    public boolean e0;

    /* renamed from: f  reason: collision with root package name */
    public int f730f;

    /* renamed from: f0  reason: collision with root package name */
    public int f731f0;

    /* renamed from: g  reason: collision with root package name */
    public int f732g;
    public int g0;

    /* renamed from: h  reason: collision with root package name */
    public int f733h;

    /* renamed from: h0  reason: collision with root package name */
    public int f734h0;

    /* renamed from: i  reason: collision with root package name */
    public int f735i;

    /* renamed from: i0  reason: collision with root package name */
    public int f736i0;
    public int j;

    /* renamed from: j0  reason: collision with root package name */
    public int f737j0;

    /* renamed from: k  reason: collision with root package name */
    public int f738k;

    /* renamed from: k0  reason: collision with root package name */
    public int f739k0;

    /* renamed from: l  reason: collision with root package name */
    public int f740l;

    /* renamed from: l0  reason: collision with root package name */
    public float f741l0;

    /* renamed from: m  reason: collision with root package name */
    public int f742m;

    /* renamed from: m0  reason: collision with root package name */
    public int f743m0;

    /* renamed from: n  reason: collision with root package name */
    public int f744n;

    /* renamed from: n0  reason: collision with root package name */
    public int f745n0;

    /* renamed from: o  reason: collision with root package name */
    public int f746o;

    /* renamed from: o0  reason: collision with root package name */
    public float f747o0;

    /* renamed from: p  reason: collision with root package name */
    public int f748p;

    /* renamed from: p0  reason: collision with root package name */
    public d f749p0;

    /* renamed from: q  reason: collision with root package name */
    public int f750q;

    /* renamed from: r  reason: collision with root package name */
    public float f751r;

    /* renamed from: s  reason: collision with root package name */
    public int f752s;

    /* renamed from: t  reason: collision with root package name */
    public int f753t;

    /* renamed from: u  reason: collision with root package name */
    public int f754u;

    /* renamed from: v  reason: collision with root package name */
    public int f755v;

    /* renamed from: w  reason: collision with root package name */
    public int f756w;
    public int x;

    /* renamed from: y  reason: collision with root package name */
    public int f757y;

    /* renamed from: z  reason: collision with root package name */
    public int f758z;

    public final void a() {
        this.f728d0 = false;
        this.f722a0 = true;
        this.f724b0 = true;
        int i6 = this.width;
        if (i6 == -2 && this.f717W) {
            this.f722a0 = false;
            if (this.f707L == 0) {
                this.f707L = 1;
            }
        }
        int i9 = this.height;
        if (i9 == -2 && this.f718X) {
            this.f724b0 = false;
            if (this.f708M == 0) {
                this.f708M = 1;
            }
        }
        if (i6 == 0 || i6 == -1) {
            this.f722a0 = false;
            if (i6 == 0 && this.f707L == 1) {
                this.width = -2;
                this.f717W = true;
            }
        }
        if (i9 == 0 || i9 == -1) {
            this.f724b0 = false;
            if (i9 == 0 && this.f708M == 1) {
                this.height = -2;
                this.f718X = true;
            }
        }
        if (this.f725c != -1.0f || this.f721a != -1 || this.f723b != -1) {
            this.f728d0 = true;
            this.f722a0 = true;
            this.f724b0 = true;
            if (!(this.f749p0 instanceof h)) {
                this.f749p0 = new h();
            }
            ((h) this.f749p0).S(this.f716V);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void resolveLayoutDirection(int r11) {
        /*
            r10 = this;
            int r0 = r10.leftMargin
            int r1 = r10.rightMargin
            super.resolveLayoutDirection(r11)
            int r11 = r10.getLayoutDirection()
            r2 = 0
            r3 = 1
            if (r3 != r11) goto L_0x0011
            r11 = 1
            goto L_0x0012
        L_0x0011:
            r11 = 0
        L_0x0012:
            r4 = -1
            r10.f734h0 = r4
            r10.f736i0 = r4
            r10.f731f0 = r4
            r10.g0 = r4
            int r5 = r10.f756w
            r10.f737j0 = r5
            int r5 = r10.f757y
            r10.f739k0 = r5
            float r5 = r10.f700E
            r10.f741l0 = r5
            int r6 = r10.f721a
            r10.f743m0 = r6
            int r7 = r10.f723b
            r10.f745n0 = r7
            float r8 = r10.f725c
            r10.f747o0 = r8
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r11 == 0) goto L_0x0094
            int r11 = r10.f752s
            if (r11 == r4) goto L_0x003f
            r10.f734h0 = r11
        L_0x003d:
            r2 = 1
            goto L_0x0046
        L_0x003f:
            int r11 = r10.f753t
            if (r11 == r4) goto L_0x0046
            r10.f736i0 = r11
            goto L_0x003d
        L_0x0046:
            int r11 = r10.f754u
            if (r11 == r4) goto L_0x004d
            r10.g0 = r11
            r2 = 1
        L_0x004d:
            int r11 = r10.f755v
            if (r11 == r4) goto L_0x0054
            r10.f731f0 = r11
            r2 = 1
        L_0x0054:
            int r11 = r10.f696A
            if (r11 == r9) goto L_0x005a
            r10.f739k0 = r11
        L_0x005a:
            int r11 = r10.f697B
            if (r11 == r9) goto L_0x0060
            r10.f737j0 = r11
        L_0x0060:
            r11 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L_0x0068
            float r2 = r11 - r5
            r10.f741l0 = r2
        L_0x0068:
            boolean r2 = r10.f728d0
            if (r2 == 0) goto L_0x00b8
            int r2 = r10.f716V
            if (r2 != r3) goto L_0x00b8
            boolean r2 = r10.f727d
            if (r2 == 0) goto L_0x00b8
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 == 0) goto L_0x0082
            float r11 = r11 - r8
            r10.f747o0 = r11
            r10.f743m0 = r4
            r10.f745n0 = r4
            goto L_0x00b8
        L_0x0082:
            if (r6 == r4) goto L_0x008b
            r10.f745n0 = r6
            r10.f743m0 = r4
            r10.f747o0 = r2
            goto L_0x00b8
        L_0x008b:
            if (r7 == r4) goto L_0x00b8
            r10.f743m0 = r7
            r10.f745n0 = r4
            r10.f747o0 = r2
            goto L_0x00b8
        L_0x0094:
            int r11 = r10.f752s
            if (r11 == r4) goto L_0x009a
            r10.g0 = r11
        L_0x009a:
            int r11 = r10.f753t
            if (r11 == r4) goto L_0x00a0
            r10.f731f0 = r11
        L_0x00a0:
            int r11 = r10.f754u
            if (r11 == r4) goto L_0x00a6
            r10.f734h0 = r11
        L_0x00a6:
            int r11 = r10.f755v
            if (r11 == r4) goto L_0x00ac
            r10.f736i0 = r11
        L_0x00ac:
            int r11 = r10.f696A
            if (r11 == r9) goto L_0x00b2
            r10.f737j0 = r11
        L_0x00b2:
            int r11 = r10.f697B
            if (r11 == r9) goto L_0x00b8
            r10.f739k0 = r11
        L_0x00b8:
            int r11 = r10.f754u
            if (r11 != r4) goto L_0x0102
            int r11 = r10.f755v
            if (r11 != r4) goto L_0x0102
            int r11 = r10.f753t
            if (r11 != r4) goto L_0x0102
            int r11 = r10.f752s
            if (r11 != r4) goto L_0x0102
            int r11 = r10.f732g
            if (r11 == r4) goto L_0x00d7
            r10.f734h0 = r11
            int r11 = r10.rightMargin
            if (r11 > 0) goto L_0x00e5
            if (r1 <= 0) goto L_0x00e5
            r10.rightMargin = r1
            goto L_0x00e5
        L_0x00d7:
            int r11 = r10.f733h
            if (r11 == r4) goto L_0x00e5
            r10.f736i0 = r11
            int r11 = r10.rightMargin
            if (r11 > 0) goto L_0x00e5
            if (r1 <= 0) goto L_0x00e5
            r10.rightMargin = r1
        L_0x00e5:
            int r11 = r10.f729e
            if (r11 == r4) goto L_0x00f4
            r10.f731f0 = r11
            int r11 = r10.leftMargin
            if (r11 > 0) goto L_0x0102
            if (r0 <= 0) goto L_0x0102
            r10.leftMargin = r0
            goto L_0x0102
        L_0x00f4:
            int r11 = r10.f730f
            if (r11 == r4) goto L_0x0102
            r10.g0 = r11
            int r11 = r10.leftMargin
            if (r11 > 0) goto L_0x0102
            if (r0 <= 0) goto L_0x0102
            r10.leftMargin = r0
        L_0x0102:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: E.e.resolveLayoutDirection(int):void");
    }
}
