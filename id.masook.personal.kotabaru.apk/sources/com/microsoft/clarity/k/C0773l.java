package com.microsoft.clarity.k;

import H7.r;
import V7.a;
import android.app.Activity;
import com.microsoft.clarity.l.b;
import com.microsoft.clarity.models.LogLevel;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.k.l  reason: case insensitive filesystem */
public final class C0773l extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f15111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f15112b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0773l(n nVar, Activity activity) {
        super(0);
        this.f15111a = nVar;
        this.f15112b = activity;
    }

    public final Object invoke() {
        Activity activity;
        boolean z9;
        WeakReference weakReference = this.f15111a.f15118e;
        if (weakReference != null) {
            activity = (Activity) weakReference.get();
        } else {
            activity = null;
        }
        if (!k.a(activity, this.f15112b) || this.f15111a.f15116c.get(Integer.valueOf(this.f15112b.hashCode())) != C0768g.ON_RESUME) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (!z9) {
            n nVar = this.f15111a;
            Activity activity2 = this.f15112b;
            nVar.getClass();
            k.f(activity2, "activity");
            nVar.f15116c.put(Integer.valueOf(activity2.hashCode()), C0768g.ON_RESUME);
            nVar.f15117d = new WeakReference(activity2);
        }
        if (this.f15111a.f15120g && !z9) {
            LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
            com.microsoft.clarity.q.l.d(this.f15112b + " is resumed.");
            Iterator it = this.f15111a.f15115b.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onActivityResumed(this.f15112b);
            }
            this.f15111a.f15118e = new WeakReference(this.f15112b);
        }
        return r.f2055a;
    }
}
