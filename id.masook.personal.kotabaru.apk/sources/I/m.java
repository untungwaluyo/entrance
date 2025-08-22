package I;

import android.content.Intent;
import androidx.core.app.JobIntentService;

public final class m implements n {

    /* renamed from: a  reason: collision with root package name */
    public final Intent f2108a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2109b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ JobIntentService f2110c;

    public m(JobIntentService jobIntentService, Intent intent, int i6) {
        this.f2110c = jobIntentService;
        this.f2108a = intent;
        this.f2109b = i6;
    }

    public final void a() {
        this.f2110c.stopSelf(this.f2109b);
    }

    public final Intent getIntent() {
        return this.f2108a;
    }
}
