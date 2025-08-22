package m8;

import f8.C0966w;

public final class j extends i {

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f20647c;

    public j(Runnable runnable, long j, boolean z9) {
        super(z9, j);
        this.f20647c = runnable;
    }

    public final void run() {
        this.f20647c.run();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f20647c;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(C0966w.l(runnable));
        sb.append(", ");
        sb.append(this.f20645a);
        sb.append(", ");
        if (this.f20646b) {
            str = "Blocking";
        } else {
            str = "Non-blocking";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }
}
