package D6;

import F6.e;
import S0.c;
import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
import g6.O;
import h0.C1015a;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import kotlin.jvm.internal.k;
import y3.C1879f;

public final /* synthetic */ class d implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f656a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f657b;

    public /* synthetic */ d(Object obj, int i6) {
        this.f656a = i6;
        this.f657b = obj;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [D6.f, java.lang.Object] */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
        switch (this.f656a) {
            case 0:
                L8.d b9 = L8.d.b();
                DataKategori dataKategori = (DataKategori) this.f657b;
                k.c(dataKategori);
                ? obj = new Object();
                obj.f659a = dataKategori;
                obj.f660b = z9;
                b9.e(obj);
                return;
            case 1:
                e eVar = (e) this.f657b;
                eVar.g0().f1350c.k("");
                eVar.g0().f1351d.k("");
                if (z9) {
                    O o5 = eVar.f1342C0;
                    k.c(o5);
                    o5.x.setVisibility(0);
                    return;
                }
                O o9 = eVar.f1342C0;
                k.c(o9);
                o9.x.setVisibility(8);
                return;
            default:
                Chip chip = (Chip) this.f657b;
                C1879f fVar = chip.j;
                if (fVar != null) {
                    c cVar = (c) ((C1015a) fVar).f16829a;
                    if (!z9 ? cVar.e(chip, cVar.f5259b) : cVar.a(chip)) {
                        cVar.d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f13903i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z9);
                    return;
                }
                return;
        }
    }
}
