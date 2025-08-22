package dagger.android;

import V3.b;
import android.app.Application;
import android.content.ContentProvider;
import kotlin.jvm.internal.j;
import w5.C1830c;

public abstract class DaggerContentProvider extends ContentProvider {
    public final boolean onCreate() {
        Application application = (Application) getContext().getApplicationContext();
        if (application instanceof C1830c) {
            b.C(this, (C1830c) application);
            return true;
        }
        throw new RuntimeException(j.g(application.getClass().getCanonicalName(), " does not implement ", C1830c.class.getCanonicalName()));
    }
}
