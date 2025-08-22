package z;

import g6.V;
import java.util.Arrays;
import kotlin.jvm.internal.j;

/* renamed from: z.a  reason: case insensitive filesystem */
public final class C1892a {

    /* renamed from: a  reason: collision with root package name */
    public int f24548a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C1893b f24549b;

    /* renamed from: c  reason: collision with root package name */
    public final V f24550c;

    /* renamed from: d  reason: collision with root package name */
    public int f24551d = 8;

    /* renamed from: e  reason: collision with root package name */
    public int[] f24552e = new int[8];

    /* renamed from: f  reason: collision with root package name */
    public int[] f24553f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    public float[] f24554g = new float[8];

    /* renamed from: h  reason: collision with root package name */
    public int f24555h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f24556i = -1;
    public boolean j = false;

    public C1892a(C1893b bVar, V v9) {
        this.f24549b = bVar;
        this.f24550c = v9;
    }

    public final void a(f fVar, float f9, boolean z9) {
        if (f9 <= -0.001f || f9 >= 0.001f) {
            int i6 = this.f24555h;
            C1893b bVar = this.f24549b;
            if (i6 == -1) {
                this.f24555h = 0;
                this.f24554g[0] = f9;
                this.f24552e[0] = fVar.f24584b;
                this.f24553f[0] = -1;
                fVar.f24592k++;
                fVar.a(bVar);
                this.f24548a++;
                if (!this.j) {
                    int i9 = this.f24556i + 1;
                    this.f24556i = i9;
                    int[] iArr = this.f24552e;
                    if (i9 >= iArr.length) {
                        this.j = true;
                        this.f24556i = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i10 = 0;
            int i11 = -1;
            while (i6 != -1 && i10 < this.f24548a) {
                int i12 = this.f24552e[i6];
                int i13 = fVar.f24584b;
                if (i12 == i13) {
                    float[] fArr = this.f24554g;
                    float f10 = fArr[i6] + f9;
                    if (f10 > -0.001f && f10 < 0.001f) {
                        f10 = 0.0f;
                    }
                    fArr[i6] = f10;
                    if (f10 == 0.0f) {
                        if (i6 == this.f24555h) {
                            this.f24555h = this.f24553f[i6];
                        } else {
                            int[] iArr2 = this.f24553f;
                            iArr2[i11] = iArr2[i6];
                        }
                        if (z9) {
                            fVar.b(bVar);
                        }
                        if (this.j) {
                            this.f24556i = i6;
                        }
                        fVar.f24592k--;
                        this.f24548a--;
                        return;
                    }
                    return;
                }
                if (i12 < i13) {
                    i11 = i6;
                }
                i6 = this.f24553f[i6];
                i10++;
            }
            int i14 = this.f24556i;
            int i15 = i14 + 1;
            if (this.j) {
                int[] iArr3 = this.f24552e;
                if (iArr3[i14] != -1) {
                    i14 = iArr3.length;
                }
            } else {
                i14 = i15;
            }
            int[] iArr4 = this.f24552e;
            if (i14 >= iArr4.length && this.f24548a < iArr4.length) {
                int i16 = 0;
                while (true) {
                    int[] iArr5 = this.f24552e;
                    if (i16 >= iArr5.length) {
                        break;
                    } else if (iArr5[i16] == -1) {
                        i14 = i16;
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            int[] iArr6 = this.f24552e;
            if (i14 >= iArr6.length) {
                i14 = iArr6.length;
                int i17 = this.f24551d * 2;
                this.f24551d = i17;
                this.j = false;
                this.f24556i = i14 - 1;
                this.f24554g = Arrays.copyOf(this.f24554g, i17);
                this.f24552e = Arrays.copyOf(this.f24552e, this.f24551d);
                this.f24553f = Arrays.copyOf(this.f24553f, this.f24551d);
            }
            this.f24552e[i14] = fVar.f24584b;
            this.f24554g[i14] = f9;
            if (i11 != -1) {
                int[] iArr7 = this.f24553f;
                iArr7[i14] = iArr7[i11];
                iArr7[i11] = i14;
            } else {
                this.f24553f[i14] = this.f24555h;
                this.f24555h = i14;
            }
            fVar.f24592k++;
            fVar.a(bVar);
            this.f24548a++;
            if (!this.j) {
                this.f24556i++;
            }
            int i18 = this.f24556i;
            int[] iArr8 = this.f24552e;
            if (i18 >= iArr8.length) {
                this.j = true;
                this.f24556i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i6 = this.f24555h;
        int i9 = 0;
        while (i6 != -1 && i9 < this.f24548a) {
            f fVar = ((f[]) this.f24550c.f16484d)[this.f24552e[i6]];
            if (fVar != null) {
                fVar.b(this.f24549b);
            }
            i6 = this.f24553f[i6];
            i9++;
        }
        this.f24555h = -1;
        this.f24556i = -1;
        this.j = false;
        this.f24548a = 0;
    }

    public final float c(f fVar) {
        int i6 = this.f24555h;
        int i9 = 0;
        while (i6 != -1 && i9 < this.f24548a) {
            if (this.f24552e[i6] == fVar.f24584b) {
                return this.f24554g[i6];
            }
            i6 = this.f24553f[i6];
            i9++;
        }
        return 0.0f;
    }

    public final int d() {
        return this.f24548a;
    }

    public final f e(int i6) {
        int i9 = this.f24555h;
        int i10 = 0;
        while (i9 != -1 && i10 < this.f24548a) {
            if (i10 == i6) {
                return ((f[]) this.f24550c.f16484d)[this.f24552e[i9]];
            }
            i9 = this.f24553f[i9];
            i10++;
        }
        return null;
    }

    public final float f(int i6) {
        int i9 = this.f24555h;
        int i10 = 0;
        while (i9 != -1 && i10 < this.f24548a) {
            if (i10 == i6) {
                return this.f24554g[i9];
            }
            i9 = this.f24553f[i9];
            i10++;
        }
        return 0.0f;
    }

    public final void g(f fVar, float f9) {
        if (f9 == 0.0f) {
            h(fVar, true);
            return;
        }
        int i6 = this.f24555h;
        C1893b bVar = this.f24549b;
        if (i6 == -1) {
            this.f24555h = 0;
            this.f24554g[0] = f9;
            this.f24552e[0] = fVar.f24584b;
            this.f24553f[0] = -1;
            fVar.f24592k++;
            fVar.a(bVar);
            this.f24548a++;
            if (!this.j) {
                int i9 = this.f24556i + 1;
                this.f24556i = i9;
                int[] iArr = this.f24552e;
                if (i9 >= iArr.length) {
                    this.j = true;
                    this.f24556i = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i10 = 0;
        int i11 = -1;
        while (i6 != -1 && i10 < this.f24548a) {
            int i12 = this.f24552e[i6];
            int i13 = fVar.f24584b;
            if (i12 == i13) {
                this.f24554g[i6] = f9;
                return;
            }
            if (i12 < i13) {
                i11 = i6;
            }
            i6 = this.f24553f[i6];
            i10++;
        }
        int i14 = this.f24556i;
        int i15 = i14 + 1;
        if (this.j) {
            int[] iArr2 = this.f24552e;
            if (iArr2[i14] != -1) {
                i14 = iArr2.length;
            }
        } else {
            i14 = i15;
        }
        int[] iArr3 = this.f24552e;
        if (i14 >= iArr3.length && this.f24548a < iArr3.length) {
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f24552e;
                if (i16 >= iArr4.length) {
                    break;
                } else if (iArr4[i16] == -1) {
                    i14 = i16;
                    break;
                } else {
                    i16++;
                }
            }
        }
        int[] iArr5 = this.f24552e;
        if (i14 >= iArr5.length) {
            i14 = iArr5.length;
            int i17 = this.f24551d * 2;
            this.f24551d = i17;
            this.j = false;
            this.f24556i = i14 - 1;
            this.f24554g = Arrays.copyOf(this.f24554g, i17);
            this.f24552e = Arrays.copyOf(this.f24552e, this.f24551d);
            this.f24553f = Arrays.copyOf(this.f24553f, this.f24551d);
        }
        this.f24552e[i14] = fVar.f24584b;
        this.f24554g[i14] = f9;
        if (i11 != -1) {
            int[] iArr6 = this.f24553f;
            iArr6[i14] = iArr6[i11];
            iArr6[i11] = i14;
        } else {
            this.f24553f[i14] = this.f24555h;
            this.f24555h = i14;
        }
        fVar.f24592k++;
        fVar.a(bVar);
        int i18 = this.f24548a + 1;
        this.f24548a = i18;
        if (!this.j) {
            this.f24556i++;
        }
        int[] iArr7 = this.f24552e;
        if (i18 >= iArr7.length) {
            this.j = true;
        }
        if (this.f24556i >= iArr7.length) {
            this.j = true;
            this.f24556i = iArr7.length - 1;
        }
    }

    public final float h(f fVar, boolean z9) {
        int i6 = this.f24555h;
        if (i6 == -1) {
            return 0.0f;
        }
        int i9 = 0;
        int i10 = -1;
        while (i6 != -1 && i9 < this.f24548a) {
            if (this.f24552e[i6] == fVar.f24584b) {
                if (i6 == this.f24555h) {
                    this.f24555h = this.f24553f[i6];
                } else {
                    int[] iArr = this.f24553f;
                    iArr[i10] = iArr[i6];
                }
                if (z9) {
                    fVar.b(this.f24549b);
                }
                fVar.f24592k--;
                this.f24548a--;
                this.f24552e[i6] = -1;
                if (this.j) {
                    this.f24556i = i6;
                }
                return this.f24554g[i6];
            }
            i9++;
            i10 = i6;
            i6 = this.f24553f[i6];
        }
        return 0.0f;
    }

    public final String toString() {
        int i6 = this.f24555h;
        String str = "";
        int i9 = 0;
        while (i6 != -1 && i9 < this.f24548a) {
            StringBuilder b9 = e.b(j.f(str, " -> "));
            b9.append(this.f24554g[i6]);
            b9.append(" : ");
            StringBuilder b10 = e.b(b9.toString());
            b10.append(((f[]) this.f24550c.f16484d)[this.f24552e[i6]]);
            str = b10.toString();
            i6 = this.f24553f[i6];
            i9++;
        }
        return str;
    }
}
