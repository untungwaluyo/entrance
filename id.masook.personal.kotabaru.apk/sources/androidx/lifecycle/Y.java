package androidx.lifecycle;

import android.app.Application;
import io.sentry.hints.i;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.k;
import w0.c;

public final class Y extends P {

    /* renamed from: d  reason: collision with root package name */
    public static Y f7610d;

    /* renamed from: e  reason: collision with root package name */
    public static final i f7611e = new i(19);

    /* renamed from: c  reason: collision with root package name */
    public final Application f7612c;

    public Y(Application application) {
        super(1);
        this.f7612c = application;
    }

    public final X a(Class cls) {
        Application application = this.f7612c;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    public final X c(Class cls, c cVar) {
        if (this.f7612c != null) {
            return a(cls);
        }
        Application application = (Application) cVar.f23803a.get(f7611e);
        if (application != null) {
            return d(cls, application);
        }
        if (!C0302a.class.isAssignableFrom(cls)) {
            return android.support.v4.media.session.i.n(cls);
        }
        throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
    }

    public final X d(Class cls, Application application) {
        if (!C0302a.class.isAssignableFrom(cls)) {
            return android.support.v4.media.session.i.n(cls);
        }
        try {
            X x = (X) cls.getConstructor(new Class[]{Application.class}).newInstance(new Object[]{application});
            k.c(x);
            return x;
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        }
    }
}
