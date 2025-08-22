package com.facetec.sdk;

class ai {

    /* renamed from: c  reason: collision with root package name */
    static final /* synthetic */ boolean f9670c = true;

    /* renamed from: b  reason: collision with root package name */
    final Object f9671b = new Object();

    /* renamed from: d  reason: collision with root package name */
    boolean f9672d = false;

    public final void b(boolean z9) {
        synchronized (this.f9671b) {
            try {
                if (this.f9672d != z9) {
                    this.f9672d = z9;
                    this.f9671b.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
