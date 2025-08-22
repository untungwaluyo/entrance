package io.sentry;

import io.sentry.android.core.internal.util.e;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.concurrent.Callable;

public final /* synthetic */ class G implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18056a;

    public /* synthetic */ G(int i6) {
        this.f18056a = i6;
    }

    public final Object call() {
        switch (this.f18056a) {
            case 0:
                return InetAddress.getLocalHost();
            case 1:
                return null;
            case 2:
                return new ArrayList();
            default:
                return e.f18508c.a();
        }
    }
}
