package c4;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: c4.k  reason: case insensitive filesystem */
public enum C0458k implements Executor {
    ;
    

    /* renamed from: b  reason: collision with root package name */
    public static final Handler f9106b = null;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: c4.k[]} */
    /* JADX WARNING: type inference failed for: r1v0, types: [c4.k, java.lang.Enum] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 0
            c4.k r1 = new c4.k
            java.lang.String r2 = "INSTANCE"
            r1.<init>(r2, r0)
            f9105a = r1
            r2 = 1
            c4.k[] r2 = new c4.C0458k[r2]
            r2[r0] = r1
            f9107c = r2
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            f9106b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.C0458k.<clinit>():void");
    }

    public final void execute(Runnable runnable) {
        f9106b.post(runnable);
    }
}
