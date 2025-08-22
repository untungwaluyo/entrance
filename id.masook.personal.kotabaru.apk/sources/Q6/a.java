package Q6;

import H7.g;
import H7.r;
import L5.f;
import V3.b;
import V7.l;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.support.v4.media.session.i;
import com.google.android.gms.internal.measurement.A1;
import g6.C0998n;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import id.masook.personal.kotabaru.R;
import java.io.File;
import java.util.List;
import k4.u0;
import kotlin.jvm.internal.k;
import q0.h;
import y7.C1889a;

public final /* synthetic */ class a implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4867a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ManualAbsensiActivity f4868b;

    public /* synthetic */ a(ManualAbsensiActivity manualAbsensiActivity, int i6) {
        this.f4867a = i6;
        this.f4868b = manualAbsensiActivity;
    }

    public final Object invoke(Object obj) {
        Bitmap bitmap;
        int i6;
        Object obj2;
        Konfigurasi konfigurasi;
        Class<MainActivity> cls = MainActivity.class;
        r rVar = r.f2055a;
        ManualAbsensiActivity manualAbsensiActivity = this.f4868b;
        switch (this.f4867a) {
            case 0:
                manualAbsensiActivity.f17914R = (f) obj;
                return rVar;
            case 1:
                C1889a aVar = (C1889a) obj;
                if (aVar != null) {
                    int i9 = ManualAbsensiActivity.f17898U;
                    bitmap = aVar.f24542a;
                } else {
                    bitmap = null;
                }
                manualAbsensiActivity.f17906I = bitmap;
                try {
                    File file = manualAbsensiActivity.f17908K;
                    if (file != null) {
                        int d9 = new h(file.getAbsolutePath()).d();
                        if (d9 == 3) {
                            i6 = 180;
                        } else if (d9 == 6) {
                            i6 = 90;
                        } else if (d9 != 8) {
                            i6 = 0;
                        } else {
                            i6 = 270;
                        }
                        Matrix matrix = new Matrix();
                        if (d9 != 0) {
                            matrix.preRotate((float) i6);
                        }
                        Bitmap bitmap2 = manualAbsensiActivity.f17906I;
                        k.c(bitmap2);
                        Bitmap bitmap3 = manualAbsensiActivity.f17906I;
                        k.c(bitmap3);
                        int width = bitmap3.getWidth();
                        Bitmap bitmap4 = manualAbsensiActivity.f17906I;
                        k.c(bitmap4);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap2, 0, 0, width, bitmap4.getHeight(), matrix, true);
                        k.e(createBitmap, "createBitmap(...)");
                        manualAbsensiActivity.f17906I = createBitmap;
                        Bitmap bitmap5 = manualAbsensiActivity.f17906I;
                        if (bitmap5 != null) {
                            float width2 = 900.0f / ((float) bitmap5.getWidth());
                            float height = 900.0f / ((float) bitmap5.getHeight());
                            if (width2 > height) {
                                width2 = height;
                            }
                            Bitmap.createScaledBitmap(bitmap5, i.A(((float) bitmap5.getWidth()) * width2), i.A(width2 * ((float) bitmap5.getHeight())), true);
                        }
                        C0998n nVar = manualAbsensiActivity.f17900C;
                        if (nVar != null) {
                            nVar.f16663D.setImageBitmap(manualAbsensiActivity.f17906I);
                            C0998n nVar2 = manualAbsensiActivity.f17900C;
                            if (nVar2 != null) {
                                nVar2.f16663D.setVisibility(0);
                                C0998n nVar3 = manualAbsensiActivity.f17900C;
                                if (nVar3 != null) {
                                    nVar3.f16667u.setVisibility(4);
                                    C0998n nVar4 = manualAbsensiActivity.f17900C;
                                    if (nVar4 != null) {
                                        nVar4.f16661B.setVisibility(4);
                                        C0998n nVar5 = manualAbsensiActivity.f17900C;
                                        if (nVar5 != null) {
                                            nVar5.f16670y.setVisibility(4);
                                            C0998n nVar6 = manualAbsensiActivity.f17900C;
                                            if (nVar6 != null) {
                                                nVar6.x.setVisibility(4);
                                                C0998n nVar7 = manualAbsensiActivity.f17900C;
                                                if (nVar7 != null) {
                                                    nVar7.f16671z.setVisibility(4);
                                                    C0998n nVar8 = manualAbsensiActivity.f17900C;
                                                    if (nVar8 != null) {
                                                        nVar8.f16669w.setVisibility(0);
                                                        C0998n nVar9 = manualAbsensiActivity.f17900C;
                                                        if (nVar9 != null) {
                                                            nVar9.f16668v.setVisibility(8);
                                                            C0998n nVar10 = manualAbsensiActivity.f17900C;
                                                            if (nVar10 != null) {
                                                                nVar10.f16666t.setOnClickListener(new c(manualAbsensiActivity, 0));
                                                                return rVar;
                                                            }
                                                            k.m("binding");
                                                            throw null;
                                                        }
                                                        k.m("binding");
                                                        throw null;
                                                    }
                                                    k.m("binding");
                                                    throw null;
                                                }
                                                k.m("binding");
                                                throw null;
                                            }
                                            k.m("binding");
                                            throw null;
                                        }
                                        k.m("binding");
                                        throw null;
                                    }
                                    k.m("binding");
                                    throw null;
                                }
                                k.m("binding");
                                throw null;
                            }
                            k.m("binding");
                            throw null;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("dest");
                    throw null;
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
            case 2:
                int i10 = ManualAbsensiActivity.f17898U;
                k.f((DialogInterface) obj, "it");
                Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                intent.addFlags(32768);
                intent.addFlags(268435456);
                manualAbsensiActivity.startActivity(intent);
                manualAbsensiActivity.finish();
                return rVar;
            case 3:
                int i11 = ManualAbsensiActivity.f17898U;
                k.f((DialogInterface) obj, "it");
                Intent f9 = b.f(manualAbsensiActivity, cls, new g[0]);
                f9.addFlags(32768);
                f9.addFlags(268435456);
                manualAbsensiActivity.startActivity(f9);
                return rVar;
            case 4:
                manualAbsensiActivity.f17915S = (List) obj;
                return rVar;
            default:
                Long l5 = (Long) obj;
                int i12 = ManualAbsensiActivity.f17898U;
                if (l5 != null) {
                    manualAbsensiActivity.r().n("1");
                    User i13 = manualAbsensiActivity.r().i();
                    if (i13 == null || (konfigurasi = i13.getKonfigurasi()) == null || !konfigurasi.isActivity()) {
                        Context applicationContext = manualAbsensiActivity.getApplicationContext();
                        k.e(applicationContext, "getApplicationContext(...)");
                        String string = manualAbsensiActivity.getString(R.string.data_presensi_saved);
                        k.e(string, "getString(...)");
                        W6.a.j(applicationContext, string);
                        g k2 = u0.k(manualAbsensiActivity, manualAbsensiActivity.f17914R, manualAbsensiActivity.f17915S, 0);
                        if (!manualAbsensiActivity.f17912O || !((Boolean) k2.f2047a).booleanValue() || (obj2 = k2.f2048b) == null) {
                            Intent f10 = b.f(manualAbsensiActivity, cls, new g[]{new g("internetAvailability", Boolean.valueOf(manualAbsensiActivity.f17912O)), new g("openPage", "uploadPage")});
                            f10.addFlags(32768);
                            f10.addFlags(268435456);
                            manualAbsensiActivity.startActivity(f10);
                        } else {
                            manualAbsensiActivity.r().u((L5.g) obj2);
                            manualAbsensiActivity.startActivity(new Intent(manualAbsensiActivity, WebviewActivity.class));
                        }
                    } else {
                        Context applicationContext2 = manualAbsensiActivity.getApplicationContext();
                        k.e(applicationContext2, "getApplicationContext(...)");
                        String string2 = manualAbsensiActivity.getString(R.string.data_presensi_saved);
                        k.e(string2, "getString(...)");
                        W6.a.j(applicationContext2, string2);
                        W6.a.s(manualAbsensiActivity, A1.s(manualAbsensiActivity.getIntent().getStringExtra("lokasiId"), "0", l5.toString(), "1", (String) null));
                    }
                } else {
                    Context applicationContext3 = manualAbsensiActivity.getApplicationContext();
                    k.e(applicationContext3, "getApplicationContext(...)");
                    String string3 = manualAbsensiActivity.getString(R.string.unexpectedErrorMessage);
                    k.e(string3, "getString(...)");
                    W6.a.g(applicationContext3, string3);
                }
                C0998n nVar11 = manualAbsensiActivity.f17900C;
                if (nVar11 != null) {
                    nVar11.f16662C.setVisibility(8);
                    manualAbsensiActivity.getWindow().clearFlags(16);
                    manualAbsensiActivity.f17913P = false;
                    File file2 = manualAbsensiActivity.f17908K;
                    if (file2 != null) {
                        file2.delete();
                        return rVar;
                    }
                    k.m("dest");
                    throw null;
                }
                k.m("binding");
                throw null;
        }
    }
}
