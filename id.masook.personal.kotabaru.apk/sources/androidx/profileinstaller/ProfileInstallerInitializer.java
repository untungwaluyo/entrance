package androidx.profileinstaller;

import F0.f;
import V0.b;
import android.content.Context;
import android.os.Build;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import z4.d;

public class ProfileInstallerInitializer implements b {
    public final List a() {
        return Collections.emptyList();
    }

    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new d(2);
        }
        Choreographer.getInstance().postFrameCallback(new f(this, context.getApplicationContext()));
        return new d(2);
    }
}
