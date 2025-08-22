package org.greenrobot.eventbus.android;

import com.bumptech.glide.c;
import io.sentry.hints.i;
import z4.d;

public class AndroidComponentsImpl {

    /* renamed from: c  reason: collision with root package name */
    public static final AndroidComponentsImpl f21361c;

    /* renamed from: a  reason: collision with root package name */
    public final i f21362a;

    /* renamed from: b  reason: collision with root package name */
    public final d f21363b;

    static {
        AndroidComponentsImpl androidComponentsImpl = null;
        if (c.i()) {
            try {
                androidComponentsImpl = AndroidComponentsImpl.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused) {
            }
        }
        f21361c = androidComponentsImpl;
    }

    public AndroidComponentsImpl() {
        i iVar = new i(9);
        d dVar = new d(9);
        this.f21362a = iVar;
        this.f21363b = dVar;
    }
}
