package I;

import A1.c;
import android.app.Notification;

public final class E {

    /* renamed from: a  reason: collision with root package name */
    public final String f2059a;

    /* renamed from: b  reason: collision with root package name */
    public final Notification f2060b;

    public E(String str, Notification notification) {
        this.f2059a = str;
        this.f2060b = notification;
    }

    public final String toString() {
        return c.n(new StringBuilder("NotifyTask[packageName:"), this.f2059a, ", id:0, tag:null]");
    }
}
