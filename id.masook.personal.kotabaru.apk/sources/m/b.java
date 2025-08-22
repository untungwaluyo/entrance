package M;

import android.graphics.Color;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f3875a = new ThreadLocal();

    public static int a(double d9, double d10, double d11) {
        double d12;
        double d13;
        double d14;
        int i6;
        int i9;
        double d15 = ((-0.4986d * d11) + ((-1.5372d * d10) + (3.2406d * d9))) / 100.0d;
        double d16 = ((0.0415d * d11) + ((1.8758d * d10) + (-0.9689d * d9))) / 100.0d;
        double d17 = ((1.057d * d11) + ((-0.204d * d10) + (0.0557d * d9))) / 100.0d;
        if (d15 > 0.0031308d) {
            d12 = (Math.pow(d15, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d12 = d15 * 12.92d;
        }
        if (d16 > 0.0031308d) {
            d13 = (Math.pow(d16, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d13 = d16 * 12.92d;
        }
        if (d17 > 0.0031308d) {
            d14 = (Math.pow(d17, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d14 = 12.92d * d17;
        }
        int round = (int) Math.round(d12 * 255.0d);
        int i10 = 0;
        if (round < 0) {
            i6 = 0;
        } else {
            i6 = Math.min(round, 255);
        }
        int round2 = (int) Math.round(d13 * 255.0d);
        if (round2 < 0) {
            i9 = 0;
        } else {
            i9 = Math.min(round2, 255);
        }
        int round3 = (int) Math.round(d14 * 255.0d);
        if (round3 >= 0) {
            i10 = Math.min(round3, 255);
        }
        return Color.rgb(i6, i9, i10);
    }

    public static int b(int i6, int i9) {
        int alpha = Color.alpha(i9);
        int alpha2 = Color.alpha(i6);
        int i10 = 255 - (((255 - alpha2) * (255 - alpha)) / 255);
        return Color.argb(i10, c(Color.red(i6), alpha2, Color.red(i9), alpha, i10), c(Color.green(i6), alpha2, Color.green(i9), alpha, i10), c(Color.blue(i6), alpha2, Color.blue(i9), alpha, i10));
    }

    public static int c(int i6, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            return 0;
        }
        return (((255 - i9) * (i10 * i11)) + ((i6 * 255) * i9)) / (i12 * 255);
    }

    public static int d(int i6, int i9) {
        if (i9 >= 0 && i9 <= 255) {
            return (i6 & 16777215) | (i9 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }
}
