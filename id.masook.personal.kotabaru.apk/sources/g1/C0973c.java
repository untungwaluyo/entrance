package g1;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import c1.G;

/* renamed from: g1.c  reason: case insensitive filesystem */
public final class C0973c {

    /* renamed from: a  reason: collision with root package name */
    public final ComponentName f16295a;

    /* renamed from: b  reason: collision with root package name */
    public final G f16296b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f16297c;

    static {
        G.c("SystemJobInfoConverter");
    }

    public C0973c(Context context, G g5, boolean z9) {
        this.f16296b = g5;
        this.f16295a = new ComponentName(context.getApplicationContext(), SystemJobService.class);
        this.f16297c = z9;
    }
}
