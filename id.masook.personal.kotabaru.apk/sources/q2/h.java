package Q2;

import A1.d;
import B1.g;
import O3.b;
import android.content.Context;
import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import w1.C1811c;
import z1.C1898D;

public final class h implements b, C1898D {

    /* renamed from: a  reason: collision with root package name */
    public int f4766a;

    public /* synthetic */ h(int i6) {
        this.f4766a = i6;
    }

    public Object a(d dVar, float f9) {
        boolean z9;
        int i6;
        int i9;
        int argb;
        int i10;
        float f10;
        float f11;
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        if (dVar.n0() == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            dVar.b();
        }
        while (dVar.t()) {
            arrayList.add(Float.valueOf((float) dVar.w()));
        }
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f4766a = 2;
        }
        if (z9) {
            dVar.n();
        }
        if (this.f4766a == -1) {
            this.f4766a = arrayList.size() / 4;
        }
        int i12 = this.f4766a;
        float[] fArr = new float[i12];
        int[] iArr = new int[i12];
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i6 = this.f4766a * 4;
            if (i13 >= i6) {
                break;
            }
            int i16 = i13 / 4;
            double floatValue = (double) ((Float) arrayList.get(i13)).floatValue();
            int i17 = i13 % 4;
            if (i17 == 0) {
                if (i16 > 0) {
                    float f12 = (float) floatValue;
                    if (fArr[i16 - 1] >= f12) {
                        fArr[i16] = f12 + 0.01f;
                    }
                }
                fArr[i16] = (float) floatValue;
            } else if (i17 == i11) {
                i14 = (int) (floatValue * 255.0d);
            } else if (i17 == 2) {
                i15 = (int) (floatValue * 255.0d);
            } else if (i17 == 3) {
                iArr[i16] = Color.argb(255, i14, i15, (int) (floatValue * 255.0d));
            }
            i13++;
            i11 = 1;
        }
        C1811c cVar = new C1811c(fArr, iArr);
        if (arrayList.size() <= i6) {
            return cVar;
        }
        int size = (arrayList.size() - i6) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i18 = 0;
        while (i6 < arrayList.size()) {
            if (i6 % 2 == 0) {
                fArr2[i18] = ((Float) arrayList.get(i6)).floatValue();
            } else {
                fArr3[i18] = ((Float) arrayList.get(i6)).floatValue();
                i18++;
            }
            i6++;
        }
        float[] fArr4 = cVar.f23809a;
        if (fArr4.length == 0) {
            fArr4 = fArr2;
        } else if (size != 0) {
            int length = fArr4.length + size;
            float[] fArr5 = new float[length];
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            for (int i22 = 0; i22 < length; i22++) {
                float f13 = Float.NaN;
                if (i20 < fArr4.length) {
                    f11 = fArr4[i20];
                } else {
                    f11 = Float.NaN;
                }
                if (i21 < size) {
                    f13 = fArr2[i21];
                }
                if (Float.isNaN(f13) || f11 < f13) {
                    fArr5[i22] = f11;
                    i20++;
                } else if (Float.isNaN(f11) || f13 < f11) {
                    fArr5[i22] = f13;
                    i21++;
                } else {
                    fArr5[i22] = f11;
                    i20++;
                    i21++;
                    i19++;
                }
            }
            if (i19 == 0) {
                fArr4 = fArr5;
            } else {
                fArr4 = Arrays.copyOf(fArr5, length - i19);
            }
        }
        int length2 = fArr4.length;
        int[] iArr2 = new int[length2];
        int i23 = 0;
        while (i23 < length2) {
            float f14 = fArr4[i23];
            int binarySearch = Arrays.binarySearch(fArr, f14);
            int binarySearch2 = Arrays.binarySearch(fArr2, f14);
            int[] iArr3 = cVar.f23810b;
            if (binarySearch < 0 || binarySearch2 > 0) {
                if (binarySearch2 < 0) {
                    binarySearch2 = -(binarySearch2 + 1);
                }
                float f15 = fArr3[binarySearch2];
                if (iArr3.length < 2 || f14 == fArr[0]) {
                    i9 = iArr3[0];
                } else {
                    int i24 = 1;
                    while (i24 < i12) {
                        float f16 = fArr[i24];
                        if (f16 >= f14 || i24 == i12 - 1) {
                            if (i24 != i12 - 1 || f14 < f16) {
                                int i25 = i24 - 1;
                                float f17 = fArr[i25];
                                int k2 = b.k((f14 - f17) / (f16 - f17), iArr3[i25], iArr3[i24]);
                                argb = Color.argb((int) (f15 * 255.0f), Color.red(k2), Color.green(k2), Color.blue(k2));
                            } else {
                                argb = Color.argb((int) (f15 * 255.0f), Color.red(iArr3[i24]), Color.green(iArr3[i24]), Color.blue(iArr3[i24]));
                            }
                            i9 = argb;
                        } else {
                            i24++;
                        }
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                iArr2[i23] = i9;
            } else {
                int i26 = iArr3[binarySearch];
                if (size < 2 || f14 <= fArr2[0]) {
                    i10 = Color.argb((int) (fArr3[0] * 255.0f), Color.red(i26), Color.green(i26), Color.blue(i26));
                } else {
                    int i27 = 1;
                    while (i27 < size) {
                        float f18 = fArr2[i27];
                        int i28 = (f18 > f14 ? 1 : (f18 == f14 ? 0 : -1));
                        if (i28 >= 0 || i27 == size - 1) {
                            if (i28 <= 0) {
                                f10 = fArr3[i27];
                            } else {
                                int i29 = i27 - 1;
                                float f19 = fArr2[i29];
                                f10 = g.f(fArr3[i29], fArr3[i27], (f14 - f19) / (f18 - f19));
                            }
                            i10 = Color.argb((int) (f10 * 255.0f), Color.red(i26), Color.green(i26), Color.blue(i26));
                        } else {
                            i27++;
                        }
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                iArr2[i23] = i10;
            }
            i23++;
        }
        return new C1811c(fArr4, iArr2);
    }

    public int g(Context context, String str) {
        return this.f4766a;
    }

    public int l(Context context, boolean z9, String str) {
        return 0;
    }
}
