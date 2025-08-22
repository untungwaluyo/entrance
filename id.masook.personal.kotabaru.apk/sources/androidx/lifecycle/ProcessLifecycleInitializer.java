package androidx.lifecycle;

import I7.s;
import V0.a;
import V0.b;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import kotlin.jvm.internal.k;

public final class ProcessLifecycleInitializer implements b {
    public final List a() {
        return s.f2836a;
    }

    public final Object b(Context context) {
        k.f(context, "context");
        a c9 = a.c(context);
        k.e(c9, "getInstance(...)");
        if (c9.f5895b.contains(ProcessLifecycleInitializer.class)) {
            if (!C0319s.f7636a.getAndSet(true)) {
                Context applicationContext = context.getApplicationContext();
                k.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new r());
            }
            ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f7580i;
            processLifecycleOwner.getClass();
            processLifecycleOwner.f7585e = new Handler();
            processLifecycleOwner.f7586f.d(C0315n.ON_CREATE);
            Context applicationContext2 = context.getApplicationContext();
            k.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new J(processLifecycleOwner));
            return processLifecycleOwner;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }
}
