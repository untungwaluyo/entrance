package b3;

import I2.D;
import android.content.SharedPreferences;
import java.util.Objects;

public final /* synthetic */ class Q0 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ R0 f8325a;

    public /* synthetic */ Q0(R0 r02) {
        this.f8325a = r02;
    }

    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        R0 r02 = this.f8325a;
        C0389s0 s0Var = (C0389s0) r02.f2148b;
        boolean w7 = s0Var.f8735d.w((String) null, H.f8150a1);
        Y y8 = s0Var.f8737f;
        if (!w7) {
            if (Objects.equals(str, "IABTCF_TCString")) {
                C0389s0.l(y8);
                y8.f8428o.a("IABTCF_TCString change picked up in listener.");
                J0 j02 = r02.f8346w;
                D.g(j02);
                j02.b(500);
            }
        } else if (Objects.equals(str, "IABTCF_TCString") || Objects.equals(str, "IABTCF_gdprApplies") || Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
            C0389s0.l(y8);
            y8.f8428o.a("IABTCF_TCString change picked up in listener.");
            J0 j03 = r02.f8346w;
            D.g(j03);
            j03.b(500);
        }
    }
}
