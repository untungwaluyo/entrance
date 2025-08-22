package O3;

import I4.C0094h;
import android.content.Context;
import android.net.ConnectivityManager;
import android.support.v4.media.session.i;
import d2.g;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n0.C1431a;
import n0.C1437g;

public final class f implements g, C1437g {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4490a;

    public /* synthetic */ f(Context context, boolean z9) {
        this.f4490a = context;
    }

    public void a(i iVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new C1431a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new C0094h(this, iVar, threadPoolExecutor, 13));
    }

    public Object get() {
        return (ConnectivityManager) this.f4490a.getSystemService("connectivity");
    }

    public f(Context context) {
        this.f4490a = context.getApplicationContext();
    }
}
