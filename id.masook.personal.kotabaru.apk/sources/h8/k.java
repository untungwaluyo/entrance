package h8;

import V7.q;
import f8.C0950f;
import k8.C1375b;
import k8.u;

public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public static final q f17183a = new q(-1, (q) null, (i) null, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final int f17184b = C1375b.l("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 12);

    /* renamed from: c  reason: collision with root package name */
    public static final int f17185c = C1375b.l("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 12);

    /* renamed from: d  reason: collision with root package name */
    public static final u f17186d = new u("BUFFERED", 0);

    /* renamed from: e  reason: collision with root package name */
    public static final u f17187e = new u("SHOULD_BUFFER", 0);

    /* renamed from: f  reason: collision with root package name */
    public static final u f17188f = new u("S_RESUMING_BY_RCV", 0);

    /* renamed from: g  reason: collision with root package name */
    public static final u f17189g = new u("RESUMING_BY_EB", 0);

    /* renamed from: h  reason: collision with root package name */
    public static final u f17190h = new u("POISONED", 0);

    /* renamed from: i  reason: collision with root package name */
    public static final u f17191i = new u("DONE_RCV", 0);
    public static final u j = new u("INTERRUPTED_SEND", 0);

    /* renamed from: k  reason: collision with root package name */
    public static final u f17192k = new u("INTERRUPTED_RCV", 0);

    /* renamed from: l  reason: collision with root package name */
    public static final u f17193l = new u("CHANNEL_CLOSED", 0);

    /* renamed from: m  reason: collision with root package name */
    public static final u f17194m = new u("SUSPEND", 0);

    /* renamed from: n  reason: collision with root package name */
    public static final u f17195n = new u("SUSPEND_NO_WAITER", 0);

    /* renamed from: o  reason: collision with root package name */
    public static final u f17196o = new u("FAILED", 0);

    /* renamed from: p  reason: collision with root package name */
    public static final u f17197p = new u("NO_RECEIVE_RESULT", 0);

    /* renamed from: q  reason: collision with root package name */
    public static final u f17198q = new u("CLOSE_HANDLER_CLOSED", 0);

    /* renamed from: r  reason: collision with root package name */
    public static final u f17199r = new u("CLOSE_HANDLER_INVOKED", 0);

    /* renamed from: s  reason: collision with root package name */
    public static final u f17200s = new u("NO_CLOSE_CAUSE", 0);

    public static final boolean a(C0950f fVar, Object obj, q qVar) {
        u l5 = fVar.l(obj, qVar);
        if (l5 == null) {
            return false;
        }
        fVar.s(l5);
        return true;
    }
}
