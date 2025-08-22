package m1;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import c1.G;

public abstract class h {
    static {
        G.c("PackageManagerHelper");
    }

    public static void a(Context context, Class cls, boolean z9) {
        int i6;
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z10 = false;
            if (componentEnabledSetting != 0) {
                if (componentEnabledSetting == 1) {
                    z10 = true;
                }
            }
            if (z9 == z10) {
                G.b().getClass();
                return;
            }
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, cls.getName());
            if (z9) {
                i6 = 1;
            } else {
                i6 = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i6, 1);
            G.b().getClass();
        } catch (Exception unused) {
            G.b().getClass();
        }
    }
}
