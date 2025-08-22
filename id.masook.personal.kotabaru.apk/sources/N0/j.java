package n0;

import I4.w;
import android.support.v4.media.session.i;
import java.util.concurrent.ThreadPoolExecutor;

public final class j extends i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f20752a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f20753b;

    public j(i iVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f20752a = iVar;
        this.f20753b = threadPoolExecutor;
    }

    public final void w(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f20753b;
        try {
            this.f20752a.w(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    public final void x(w wVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f20753b;
        try {
            this.f20752a.x(wVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
