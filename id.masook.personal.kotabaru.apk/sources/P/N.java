package p;

import android.widget.TextView;

public abstract class N {
    public static int a(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    public static void b(TextView textView, int i6, int i9, int i10, int i11) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i9, i10, i11);
    }

    public static void c(TextView textView, int[] iArr, int i6) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
    }

    public static boolean d(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }
}
