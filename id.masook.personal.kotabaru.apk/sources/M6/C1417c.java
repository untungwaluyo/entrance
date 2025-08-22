package m6;

import B5.a;
import H7.g;
import H7.r;
import K.e;
import V3.b;
import V7.l;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import g6.C0985c;
import id.masook.masookpersonal.data.remote.responses.PostUpdatePasswordResponse;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.BuatKataSandiBaruActivity;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.SuccessBuatSandiBaruActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

/* renamed from: m6.c  reason: case insensitive filesystem */
public final /* synthetic */ class C1417c implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20570a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BuatKataSandiBaruActivity f20571b;

    public /* synthetic */ C1417c(BuatKataSandiBaruActivity buatKataSandiBaruActivity, int i6) {
        this.f20570a = i6;
        this.f20571b = buatKataSandiBaruActivity;
    }

    public final Object invoke(Object obj) {
        r rVar = r.f2055a;
        int i6 = 0;
        BuatKataSandiBaruActivity buatKataSandiBaruActivity = this.f20571b;
        switch (this.f20570a) {
            case 0:
                int i9 = BuatKataSandiBaruActivity.f17670G;
                k.f((String) obj, "it");
                C0985c cVar = buatKataSandiBaruActivity.f17672C;
                if (cVar != null) {
                    String valueOf = String.valueOf(cVar.f16544v.getText());
                    C0985c cVar2 = buatKataSandiBaruActivity.f17672C;
                    if (cVar2 != null) {
                        if (!valueOf.equals(String.valueOf(cVar2.f16543u.getText()))) {
                            C0985c cVar3 = buatKataSandiBaruActivity.f17672C;
                            if (cVar3 != null) {
                                cVar3.f16546y.setVisibility(0);
                                C0985c cVar4 = buatKataSandiBaruActivity.f17672C;
                                if (cVar4 != null) {
                                    cVar4.f16543u.setBackground(e.e(buatKataSandiBaruActivity, R.drawable.bg_error_rounded_outline));
                                    if (Build.VERSION.SDK_INT >= 23) {
                                        C0985c cVar5 = buatKataSandiBaruActivity.f17672C;
                                        if (cVar5 != null) {
                                            Drawable[] compoundDrawables = cVar5.f16543u.getCompoundDrawables();
                                            k.e(compoundDrawables, "getCompoundDrawables(...)");
                                            int length = compoundDrawables.length;
                                            while (i6 < length) {
                                                Drawable drawable = compoundDrawables[i6];
                                                if (drawable != null) {
                                                    drawable.setColorFilter(new PorterDuffColorFilter(e.c(buatKataSandiBaruActivity.getApplicationContext(), R.color.colorError), PorterDuff.Mode.SRC_IN));
                                                }
                                                i6++;
                                            }
                                        } else {
                                            k.m("binding");
                                            throw null;
                                        }
                                    }
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        } else {
                            C0985c cVar6 = buatKataSandiBaruActivity.f17672C;
                            if (cVar6 != null) {
                                cVar6.f16546y.setVisibility(8);
                                C0985c cVar7 = buatKataSandiBaruActivity.f17672C;
                                if (cVar7 != null) {
                                    cVar7.f16543u.setError((CharSequence) null);
                                    C0985c cVar8 = buatKataSandiBaruActivity.f17672C;
                                    if (cVar8 != null) {
                                        cVar8.f16543u.setBackground(e.e(buatKataSandiBaruActivity, R.drawable.bg_primary_rounded_outline));
                                        if (Build.VERSION.SDK_INT >= 23) {
                                            C0985c cVar9 = buatKataSandiBaruActivity.f17672C;
                                            if (cVar9 != null) {
                                                Drawable[] compoundDrawables2 = cVar9.f16543u.getCompoundDrawables();
                                                k.e(compoundDrawables2, "getCompoundDrawables(...)");
                                                int length2 = compoundDrawables2.length;
                                                while (i6 < length2) {
                                                    Drawable drawable2 = compoundDrawables2[i6];
                                                    if (drawable2 != null) {
                                                        drawable2.setColorFilter(new PorterDuffColorFilter(e.c(buatKataSandiBaruActivity.getApplicationContext(), R.color.colorPrimary), PorterDuff.Mode.SRC_IN));
                                                    }
                                                    i6++;
                                                }
                                            } else {
                                                k.m("binding");
                                                throw null;
                                            }
                                        }
                                    } else {
                                        k.m("binding");
                                        throw null;
                                    }
                                } else {
                                    k.m("binding");
                                    throw null;
                                }
                            } else {
                                k.m("binding");
                                throw null;
                            }
                        }
                        return rVar;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            case 1:
                String str = (String) obj;
                C0985c cVar10 = buatKataSandiBaruActivity.f17672C;
                if (cVar10 != null) {
                    cVar10.f16542t.c(new C1415a(buatKataSandiBaruActivity, 2));
                    k.c(str);
                    AlertDialog.Builder builder = new AlertDialog.Builder(buatKataSandiBaruActivity);
                    builder.setTitle("Terjadi Kesalahan");
                    builder.setMessage(str);
                    builder.setPositiveButton(17039370, new a(new l6.e(3), 0));
                    k.e(builder.show(), "show(...)");
                    return rVar;
                }
                k.m("binding");
                throw null;
            case 2:
                int i10 = BuatKataSandiBaruActivity.f17670G;
                if (!((Boolean) obj).booleanValue()) {
                    C0985c cVar11 = buatKataSandiBaruActivity.f17672C;
                    if (cVar11 != null) {
                        cVar11.f16542t.c(new C1415a(buatKataSandiBaruActivity, 0));
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                return rVar;
            default:
                int i11 = BuatKataSandiBaruActivity.f17670G;
                if (((PostUpdatePasswordResponse) obj).getStatus()) {
                    C0985c cVar12 = buatKataSandiBaruActivity.f17672C;
                    if (cVar12 != null) {
                        cVar12.f16542t.c(new C1415a(buatKataSandiBaruActivity, 3));
                        Intent f9 = b.f(buatKataSandiBaruActivity, SuccessBuatSandiBaruActivity.class, new g[0]);
                        f9.addFlags(32768);
                        f9.addFlags(268435456);
                        buatKataSandiBaruActivity.startActivity(f9);
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                return rVar;
        }
    }
}
