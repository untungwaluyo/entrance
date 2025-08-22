package d1;

import U3.b;
import com.bumptech.glide.c;
import f8.C0952h;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.k;
import y.C1856h;

public final class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15611a;

    /* renamed from: b  reason: collision with root package name */
    public final b f15612b;

    /* renamed from: c  reason: collision with root package name */
    public final C0952h f15613c;

    public /* synthetic */ j(b bVar, C0952h hVar, int i6) {
        this.f15611a = i6;
        this.f15612b = bVar;
        this.f15613c = hVar;
    }

    public final void run() {
        switch (this.f15611a) {
            case 0:
                b bVar = this.f15612b;
                boolean isCancelled = bVar.isCancelled();
                C0952h hVar = this.f15613c;
                if (isCancelled) {
                    hVar.n((Throwable) null);
                    return;
                }
                try {
                    hVar.h(F.b(bVar));
                    return;
                } catch (ExecutionException e9) {
                    Throwable cause = e9.getCause();
                    k.c(cause);
                    hVar.h(c.f(cause));
                    return;
                }
            default:
                b bVar2 = this.f15612b;
                boolean isCancelled2 = bVar2.isCancelled();
                C0952h hVar2 = this.f15613c;
                if (isCancelled2) {
                    hVar2.n((Throwable) null);
                    return;
                }
                try {
                    hVar2.h(C1856h.g(bVar2));
                    return;
                } catch (ExecutionException e10) {
                    Throwable cause2 = e10.getCause();
                    if (cause2 != null) {
                        hVar2.h(c.f(cause2));
                        return;
                    }
                    NullPointerException nullPointerException = new NullPointerException();
                    k.k(nullPointerException, k.class.getName());
                    throw nullPointerException;
                }
        }
    }
}
