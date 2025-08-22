package m8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class m {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20655b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20656c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20657d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20658e;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReferenceArray f20659a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Class<m> cls = m.class;
        f20655b = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "lastScheduledTask$volatile");
        f20656c = AtomicIntegerFieldUpdater.newUpdater(cls, "producerIndex$volatile");
        f20657d = AtomicIntegerFieldUpdater.newUpdater(cls, "consumerIndex$volatile");
        f20658e = AtomicIntegerFieldUpdater.newUpdater(cls, "blockingTasksInBuffer$volatile");
    }

    public final i a(i iVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20656c;
        if (atomicIntegerFieldUpdater.get(this) - f20657d.get(this) == 127) {
            return iVar;
        }
        if (iVar.f20646b) {
            f20658e.incrementAndGet(this);
        }
        int i6 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f20659a;
            if (atomicReferenceArray.get(i6) != null) {
                Thread.yield();
            } else {
                atomicReferenceArray.lazySet(i6, iVar);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
        }
    }

    public final i b() {
        i iVar;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f20657d;
            int i6 = atomicIntegerFieldUpdater.get(this);
            if (i6 - f20656c.get(this) == 0) {
                return null;
            }
            int i9 = i6 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i6, i6 + 1) && (iVar = (i) this.f20659a.getAndSet(i9, (Object) null)) != null) {
                if (iVar.f20646b) {
                    f20658e.decrementAndGet(this);
                }
                return iVar;
            }
        }
    }

    public final i c(int i6, boolean z9) {
        int i9 = i6 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f20659a;
        i iVar = (i) atomicReferenceArray.get(i9);
        if (iVar == null || iVar.f20646b != z9) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i9, iVar, (Object) null)) {
            if (atomicReferenceArray.get(i9) != iVar) {
                return null;
            }
        }
        if (z9) {
            f20658e.decrementAndGet(this);
        }
        return iVar;
    }
}
