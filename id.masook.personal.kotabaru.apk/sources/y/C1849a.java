package y;

import java.util.concurrent.CancellationException;

/* renamed from: y.a  reason: case insensitive filesystem */
public final class C1849a {

    /* renamed from: c  reason: collision with root package name */
    public static final C1849a f24333c;

    /* renamed from: d  reason: collision with root package name */
    public static final C1849a f24334d;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f24335a;

    /* renamed from: b  reason: collision with root package name */
    public final CancellationException f24336b;

    static {
        if (C1856h.f24350d) {
            f24334d = null;
            f24333c = null;
            return;
        }
        f24334d = new C1849a(false, (CancellationException) null);
        f24333c = new C1849a(true, (CancellationException) null);
    }

    public C1849a(boolean z9, CancellationException cancellationException) {
        this.f24335a = z9;
        this.f24336b = cancellationException;
    }
}
