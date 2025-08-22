package N1;

import android.util.Log;
import com.bumptech.glide.g;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import d2.b;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: N1.d  reason: case insensitive filesystem */
public final class C0147d implements e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4205a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4206b;

    public /* synthetic */ C0147d(Object obj, int i6) {
        this.f4205a = i6;
        this.f4206b = obj;
    }

    public final Class a() {
        switch (this.f4205a) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.f4206b.getClass();
        }
    }

    public final void b() {
        int i6 = this.f4205a;
    }

    public final void cancel() {
        int i6 = this.f4205a;
    }

    public final int f() {
        switch (this.f4205a) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }

    public final void g(g gVar, d dVar) {
        switch (this.f4205a) {
            case 0:
                try {
                    dVar.d(b.a((File) this.f4206b));
                    return;
                } catch (IOException e9) {
                    Log.isLoggable("ByteBufferFileLoader", 3);
                    dVar.c(e9);
                    return;
                }
            default:
                dVar.d(this.f4206b);
                return;
        }
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void h() {
    }
}
