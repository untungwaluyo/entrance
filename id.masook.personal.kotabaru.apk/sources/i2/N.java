package I2;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;

public final class N implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ O f2463a;

    public /* synthetic */ N(O o5) {
        this.f2463a = o5;
    }

    public final boolean handleMessage(Message message) {
        int i6 = message.what;
        if (i6 == 0) {
            synchronized (this.f2463a.f2467a) {
                try {
                    L l5 = (L) message.obj;
                    M m4 = (M) this.f2463a.f2467a.get(l5);
                    if (m4 != null && m4.f2456a.isEmpty()) {
                        if (m4.f2458c) {
                            m4.f2462g.f2469c.removeMessages(1, m4.f2460e);
                            O o5 = m4.f2462g;
                            o5.f2470d.c(o5.f2468b, m4);
                            m4.f2458c = false;
                            m4.f2457b = 2;
                        }
                        this.f2463a.f2467a.remove(l5);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        } else if (i6 != 1) {
            return false;
        } else {
            synchronized (this.f2463a.f2467a) {
                try {
                    L l7 = (L) message.obj;
                    M m9 = (M) this.f2463a.f2467a.get(l7);
                    if (m9 != null && m9.f2457b == 3) {
                        String.valueOf(l7);
                        new Exception();
                        ComponentName componentName = m9.f2461f;
                        if (componentName == null) {
                            l7.getClass();
                            componentName = null;
                        }
                        if (componentName == null) {
                            String str = l7.f2454b;
                            D.g(str);
                            componentName = new ComponentName(str, "unknown");
                        }
                        m9.onServiceDisconnected(componentName);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }
}
