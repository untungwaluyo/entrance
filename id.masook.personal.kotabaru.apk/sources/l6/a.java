package L6;

import android.content.SharedPreferences;
import android.widget.CompoundButton;
import g6.C1001q;
import id.masook.masookpersonal.ui.preferensi.PreferensiActivity;
import kotlin.jvm.internal.k;

public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3815a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PreferensiActivity f3816b;

    public /* synthetic */ a(PreferensiActivity preferensiActivity, int i6) {
        this.f3815a = i6;
        this.f3816b = preferensiActivity;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
        PreferensiActivity preferensiActivity = this.f3816b;
        switch (this.f3815a) {
            case 0:
                int i6 = PreferensiActivity.f17822E;
                SharedPreferences.Editor edit = preferensiActivity.r().f4123a.edit();
                edit.putBoolean("isAlarmEnabled", z9);
                edit.apply();
                C1001q qVar = preferensiActivity.f17825D;
                if (qVar != null) {
                    qVar.f16693u.setExpanded(z9);
                    return;
                } else {
                    k.m("binding");
                    throw null;
                }
            case 1:
                int i9 = PreferensiActivity.f17822E;
                SharedPreferences.Editor edit2 = preferensiActivity.r().f4123a.edit();
                edit2.putBoolean("isAlarmScreenOn", z9);
                edit2.apply();
                return;
            case 2:
                int i10 = PreferensiActivity.f17822E;
                SharedPreferences.Editor edit3 = preferensiActivity.r().f4123a.edit();
                edit3.putBoolean("isAlarmVibrate", z9);
                edit3.apply();
                return;
            default:
                int i11 = PreferensiActivity.f17822E;
                SharedPreferences.Editor edit4 = preferensiActivity.r().f4123a.edit();
                edit4.putBoolean("isAlarmUseSound", z9);
                edit4.apply();
                return;
        }
    }
}
