package Z;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import com.google.android.gms.internal.measurement.F1;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p.Q0;
import p.h1;

public final class a extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6569a = 2;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6570b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(F1 f12) {
        super((Handler) null);
        Objects.requireNonNull(f12);
        this.f6570b = f12;
    }

    public boolean deliverSelfNotifications() {
        switch (this.f6569a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    public final void onChange(boolean z9) {
        Cursor cursor;
        switch (this.f6569a) {
            case 0:
                Q0 q02 = (Q0) this.f6570b;
                if (q02.f6572b && (cursor = q02.f6573c) != null && !cursor.isClosed()) {
                    q02.f6571a = q02.f6573c.requery();
                    return;
                }
                return;
            case 1:
                ((AtomicBoolean) ((h1) this.f6570b).f21811a).set(true);
                return;
            default:
                F1 f12 = (F1) this.f6570b;
                synchronized (f12.f13233e) {
                    f12.f13234f = null;
                    f12.f13231c.run();
                }
                synchronized (f12) {
                    try {
                        Iterator it = f12.f13235g.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(h1 h1Var) {
        super((Handler) null);
        Objects.requireNonNull(h1Var);
        this.f6570b = h1Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(Q0 q02) {
        super(new Handler());
        this.f6570b = q02;
    }
}
