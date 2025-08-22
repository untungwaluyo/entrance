package n8;

import L7.i;
import java.util.concurrent.atomic.AtomicReferenceArray;
import k8.s;

public final class k extends s {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f20980e = new AtomicReferenceArray(j.f20979f);

    public k(long j, k kVar, int i6) {
        super(j, kVar, i6);
    }

    public final int f() {
        return j.f20979f;
    }

    public final void g(int i6, i iVar) {
        this.f20980e.set(i6, j.f20978e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f20306c + ", hashCode=" + hashCode() + ']';
    }
}
