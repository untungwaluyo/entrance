package Q1;

import android.os.Build;
import android.util.Log;
import com.facebook.stetho.server.http.HttpStatus;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

public final class x {

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f4734e;

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f4735f;

    /* renamed from: g  reason: collision with root package name */
    public static final File f4736g = new File("/proc/self/fd");

    /* renamed from: h  reason: collision with root package name */
    public static volatile x f4737h;

    /* renamed from: a  reason: collision with root package name */
    public final int f4738a = 20000;

    /* renamed from: b  reason: collision with root package name */
    public int f4739b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4740c = true;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f4741d = new AtomicBoolean(false);

    static {
        boolean z9;
        int i6 = Build.VERSION.SDK_INT;
        boolean z10 = false;
        if (i6 < 29) {
            z9 = true;
        } else {
            z9 = false;
        }
        f4734e = z9;
        if (i6 >= 28) {
            z10 = true;
        }
        f4735f = z10;
    }

    public static x a() {
        if (f4737h == null) {
            synchronized (x.class) {
                try {
                    if (f4737h == null) {
                        f4737h = new x();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f4737h;
    }

    public final int b() {
        if (Build.VERSION.SDK_INT == 28) {
            for (String startsWith : Arrays.asList(new String[]{"GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013"})) {
                if (Build.MODEL.startsWith(startsWith)) {
                    return HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
                }
            }
        }
        return this.f4738a;
    }

    public final boolean c(int i6, int i9, boolean z9, boolean z10) {
        boolean z11;
        boolean z12;
        if (!z9) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        } else if (!f4735f) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        } else if (f4734e && !this.f4741d.get()) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        } else if (z10) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        } else if (i6 < 0 || i9 < 0) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        } else {
            synchronized (this) {
                try {
                    int i10 = this.f4739b + 1;
                    this.f4739b = i10;
                    if (i10 >= 50) {
                        this.f4739b = 0;
                        if (((long) f4736g.list().length) < ((long) b())) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        this.f4740c = z12;
                        if (!z12) {
                            Log.isLoggable("Downsampler", 5);
                        }
                    }
                    z11 = this.f4740c;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            if (z11) {
                return true;
            }
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
    }
}
