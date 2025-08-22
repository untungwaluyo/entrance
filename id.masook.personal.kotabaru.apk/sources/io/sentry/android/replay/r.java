package io.sentry.android.replay;

import java.util.concurrent.CopyOnWriteArrayList;

public final class r extends CopyOnWriteArrayList {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f18763a;

    public r(s sVar) {
        this.f18763a = sVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0030, code lost:
        android.support.v4.media.session.i.i(r1, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0033, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean add(java.lang.Object r5) {
        /*
            r4 = this;
            io.sentry.android.replay.e r5 = (io.sentry.android.replay.e) r5
            io.sentry.android.replay.s r0 = r4.f18763a
            io.sentry.util.a r1 = r0.f18765b
            io.sentry.q r1 = r1.a()
            io.sentry.android.replay.q r0 = r0.f18767d     // Catch:{ all -> 0x0023 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0023 }
        L_0x0010:
            boolean r2 = r0.hasNext()     // Catch:{ all -> 0x0023 }
            if (r2 == 0) goto L_0x0025
            java.lang.Object r2 = r0.next()     // Catch:{ all -> 0x0023 }
            android.view.View r2 = (android.view.View) r2     // Catch:{ all -> 0x0023 }
            if (r5 == 0) goto L_0x0010
            r3 = 1
            r5.a(r2, r3)     // Catch:{ all -> 0x0023 }
            goto L_0x0010
        L_0x0023:
            r5 = move-exception
            goto L_0x002e
        L_0x0025:
            r0 = 0
            android.support.v4.media.session.i.i(r1, r0)
            boolean r5 = super.add(r5)
            return r5
        L_0x002e:
            throw r5     // Catch:{ all -> 0x002f }
        L_0x002f:
            r0 = move-exception
            android.support.v4.media.session.i.i(r1, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.r.add(java.lang.Object):boolean");
    }

    public final /* bridge */ boolean contains(Object obj) {
        boolean z9;
        if (obj == null) {
            z9 = true;
        } else {
            z9 = obj instanceof e;
        }
        if (!z9) {
            return false;
        }
        return super.contains((e) obj);
    }

    public final /* bridge */ int indexOf(Object obj) {
        boolean z9;
        if (obj == null) {
            z9 = true;
        } else {
            z9 = obj instanceof e;
        }
        if (!z9) {
            return -1;
        }
        return super.indexOf((e) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        boolean z9;
        if (obj == null) {
            z9 = true;
        } else {
            z9 = obj instanceof e;
        }
        if (!z9) {
            return -1;
        }
        return super.lastIndexOf((e) obj);
    }

    public final /* bridge */ boolean remove(Object obj) {
        boolean z9;
        if (obj == null) {
            z9 = true;
        } else {
            z9 = obj instanceof e;
        }
        if (!z9) {
            return false;
        }
        return super.remove((e) obj);
    }
}
