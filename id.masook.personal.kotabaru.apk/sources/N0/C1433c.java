package n0;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import b3.C0403z;

/* renamed from: n0.c  reason: case insensitive filesystem */
public final class C1433c extends C0403z {
    public final Signature[] c(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
