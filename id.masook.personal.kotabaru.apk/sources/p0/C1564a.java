package p0;

import android.text.Editable;
import n0.r;

/* renamed from: p0.a  reason: case insensitive filesystem */
public final class C1564a extends Editable.Factory {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f21945a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static volatile C1564a f21946b;

    /* renamed from: c  reason: collision with root package name */
    public static Class f21947c;

    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f21947c;
        if (cls != null) {
            return new r(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
