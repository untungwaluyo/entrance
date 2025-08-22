package J6;

import H7.g;
import M5.b;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v4.media.session.i;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import kotlin.jvm.internal.k;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3177a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f3178b;

    public /* synthetic */ c(d dVar, int i6) {
        this.f3177a = i6;
        this.f3178b = dVar;
    }

    public final void onClick(View view) {
        boolean z9;
        Intent intent;
        d dVar = this.f3178b;
        switch (this.f3177a) {
            case 0:
                b bVar = dVar.f3179W;
                if (bVar != null) {
                    SharedPreferences.Editor edit = bVar.f4130c.edit();
                    edit.putBoolean("finishGuide", true);
                    edit.apply();
                    FragmentActivity l5 = dVar.l();
                    if (l5 == null || (intent = l5.getIntent()) == null || !intent.getBooleanExtra("internetAvailability", false)) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    dVar.f3181Y = z9;
                    b bVar2 = dVar.f3179W;
                    if (bVar2 == null) {
                        k.m("sessionManager");
                        throw null;
                    } else if (bVar2.l()) {
                        Intent f9 = V3.b.f(dVar.P(), MainActivity.class, new g[]{new g("internetAvailability", Boolean.valueOf(dVar.f3181Y))});
                        f9.addFlags(32768);
                        f9.addFlags(268435456);
                        dVar.Y(f9);
                        FragmentActivity l7 = dVar.l();
                        if (l7 != null) {
                            l7.finish();
                            return;
                        }
                        return;
                    } else {
                        Intent f10 = V3.b.f(dVar.P(), LoginActivity.class, new g[]{new g("internetAvailability", Boolean.valueOf(dVar.f3181Y))});
                        f10.addFlags(32768);
                        f10.addFlags(268435456);
                        dVar.Y(f10);
                        FragmentActivity l8 = dVar.l();
                        if (l8 != null) {
                            l8.finish();
                            return;
                        }
                        return;
                    }
                } else {
                    k.m("sessionManager");
                    throw null;
                }
            default:
                i.e(dVar.P(), "https://bantuan.masook.id");
                return;
        }
    }
}
