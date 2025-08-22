package io.sentry.transport;

import java.util.concurrent.locks.AbstractQueuedSynchronizer;

public final class p extends AbstractQueuedSynchronizer {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f19451a = 0;

    public p() {
        setState(0);
    }

    public static int a(p pVar) {
        return pVar.getState();
    }

    public static void b(p pVar) {
        int state;
        do {
            state = pVar.getState();
        } while (!pVar.compareAndSetState(state, state + 1));
    }

    public final int tryAcquireShared(int i6) {
        if (getState() == 0) {
            return 1;
        }
        return -1;
    }

    public final boolean tryReleaseShared(int i6) {
        int state;
        int i9;
        do {
            state = getState();
            if (state == 0) {
                return false;
            }
            i9 = state - 1;
        } while (!compareAndSetState(state, i9));
        if (i9 == 0) {
            return true;
        }
        return false;
    }
}
