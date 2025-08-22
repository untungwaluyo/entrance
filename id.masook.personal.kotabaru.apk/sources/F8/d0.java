package f8;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class d0 implements U {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16233b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16234c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16235d;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* renamed from: a  reason: collision with root package name */
    public final g0 f16236a;

    static {
        Class<d0> cls = d0.class;
        f16233b = AtomicIntegerFieldUpdater.newUpdater(cls, "_isCompleting$volatile");
        Class<Object> cls2 = Object.class;
        f16234c = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_rootCause$volatile");
        f16235d = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_exceptionsHolder$volatile");
    }

    public d0(g0 g0Var, Throwable th) {
        this.f16236a = g0Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable d9 = d();
        if (d9 == null) {
            f16234c.set(this, th);
        } else if (th != d9) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16235d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
            } else if (obj instanceof Throwable) {
                if (th != obj) {
                    ArrayList arrayList = new ArrayList(4);
                    arrayList.add(obj);
                    arrayList.add(th);
                    atomicReferenceFieldUpdater.set(this, arrayList);
                }
            } else if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
    }

    public final boolean b() {
        if (d() == null) {
            return true;
        }
        return false;
    }

    public final g0 c() {
        return this.f16236a;
    }

    public final Throwable d() {
        return (Throwable) f16234c.get(this);
    }

    public final boolean e() {
        if (d() != null) {
            return true;
        }
        return false;
    }

    public final ArrayList f(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16235d;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else if (obj instanceof ArrayList) {
            arrayList = (ArrayList) obj;
        } else {
            throw new IllegalStateException(("State is " + obj).toString());
        }
        Throwable d9 = d();
        if (d9 != null) {
            arrayList.add(0, d9);
        }
        if (th != null && !th.equals(d9)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, C0966w.f16288h);
        return arrayList;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(e());
        sb.append(", completing=");
        boolean z9 = true;
        if (f16233b.get(this) != 1) {
            z9 = false;
        }
        sb.append(z9);
        sb.append(", rootCause=");
        sb.append(d());
        sb.append(", exceptions=");
        sb.append(f16235d.get(this));
        sb.append(", list=");
        sb.append(this.f16236a);
        sb.append(']');
        return sb.toString();
    }
}
