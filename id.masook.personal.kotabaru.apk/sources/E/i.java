package E;

import java.util.Arrays;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public int[] f775a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f776b;

    /* renamed from: c  reason: collision with root package name */
    public int f777c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f778d;

    /* renamed from: e  reason: collision with root package name */
    public float[] f779e;

    /* renamed from: f  reason: collision with root package name */
    public int f780f;

    /* renamed from: g  reason: collision with root package name */
    public int[] f781g;

    /* renamed from: h  reason: collision with root package name */
    public String[] f782h;

    /* renamed from: i  reason: collision with root package name */
    public int f783i;
    public int[] j;

    /* renamed from: k  reason: collision with root package name */
    public boolean[] f784k;

    /* renamed from: l  reason: collision with root package name */
    public int f785l;

    public final void a(int i6, float f9) {
        int i9 = this.f780f;
        int[] iArr = this.f778d;
        if (i9 >= iArr.length) {
            this.f778d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f779e;
            this.f779e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f778d;
        int i10 = this.f780f;
        iArr2[i10] = i6;
        float[] fArr2 = this.f779e;
        this.f780f = i10 + 1;
        fArr2[i10] = f9;
    }

    public final void b(int i6, int i9) {
        int i10 = this.f777c;
        int[] iArr = this.f775a;
        if (i10 >= iArr.length) {
            this.f775a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f776b;
            this.f776b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f775a;
        int i11 = this.f777c;
        iArr3[i11] = i6;
        int[] iArr4 = this.f776b;
        this.f777c = i11 + 1;
        iArr4[i11] = i9;
    }

    public final void c(int i6, String str) {
        int i9 = this.f783i;
        int[] iArr = this.f781g;
        if (i9 >= iArr.length) {
            this.f781g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f782h;
            this.f782h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f781g;
        int i10 = this.f783i;
        iArr2[i10] = i6;
        String[] strArr2 = this.f782h;
        this.f783i = i10 + 1;
        strArr2[i10] = str;
    }

    public final void d(int i6, boolean z9) {
        int i9 = this.f785l;
        int[] iArr = this.j;
        if (i9 >= iArr.length) {
            this.j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f784k;
            this.f784k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.j;
        int i10 = this.f785l;
        iArr2[i10] = i6;
        boolean[] zArr2 = this.f784k;
        this.f785l = i10 + 1;
        zArr2[i10] = z9;
    }
}
