package h4;

import android.os.Bundle;
import java.util.concurrent.Callable;

public final class l implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f16960a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m f16961b;

    public l(m mVar, long j) {
        this.f16961b = mVar;
        this.f16960a = j;
    }

    public final Object call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong("timestamp", this.f16960a);
        this.f16961b.f16973k.h(bundle);
        return null;
    }
}
