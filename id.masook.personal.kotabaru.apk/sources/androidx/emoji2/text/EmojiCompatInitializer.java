package androidx.emoji2.text;

import H0.J;
import O3.f;
import V0.a;
import V0.b;
import android.content.Context;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import n0.C1437g;
import n0.C1438h;
import n0.C1439i;

public class EmojiCompatInitializer implements b {
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [n0.o, H0.J] */
    public final Object b(Context context) {
        ? j = new J((C1437g) new f(context));
        j.f1570a = 1;
        if (C1438h.f20740k == null) {
            synchronized (C1438h.j) {
                try {
                    if (C1438h.f20740k == null) {
                        C1438h.f20740k = new C1438h(j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        a c9 = a.c(context);
        Class<ProcessLifecycleInitializer> cls = ProcessLifecycleInitializer.class;
        c9.getClass();
        synchronized (a.f5893e) {
            try {
                obj = c9.f5894a.get(cls);
                if (obj == null) {
                    obj = c9.b(cls, new HashSet());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C0324x h5 = ((C0322v) obj).h();
        h5.a(new C1439i(this, h5));
    }
}
