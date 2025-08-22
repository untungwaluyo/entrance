package U6;

import A6.b;
import H0.H;
import H0.o0;
import L5.a;
import L5.j;
import W6.e;
import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import d0.C0829c;
import d0.g;
import g6.A0;
import g6.B0;
import g6.C0;
import g6.D0;
import id.masook.masookpersonal.data.remote.models.AktivitasPresensiManual;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.util.List;
import kotlin.jvm.internal.k;
import org.joda.time.base.BaseDateTime;

public final class c extends H {

    /* renamed from: h  reason: collision with root package name */
    public static final b f5722h = new b(9);

    /* renamed from: i  reason: collision with root package name */
    public static final b f5723i = new b(10);

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5724e;

    /* renamed from: f  reason: collision with root package name */
    public final M5.b f5725f;

    /* renamed from: g  reason: collision with root package name */
    public Context f5726g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(M5.b bVar, int i6) {
        super(f5722h);
        this.f5724e = i6;
        switch (i6) {
            case 1:
                super(f5723i);
                this.f5725f = bVar;
                return;
            default:
                this.f5725f = bVar;
                return;
        }
    }

    private final void l(o0 o0Var, int i6) {
        Konfigurasi konfigurasi;
        Spanned spanned;
        b bVar = (b) o0Var;
        try {
            B0 b02 = (B0) bVar.f5720u;
            b02.f16346B = (AktivitasPresensiManual) j(i6);
            synchronized (b02) {
                b02.f16361C |= 4;
            }
            b02.o();
            b02.D();
            List<a> aktivitas = ((AktivitasPresensiManual) j(i6)).getAktivitas();
            if (aktivitas.isEmpty()) {
                bVar.f5720u.f16345A.setVisibility(8);
            } else {
                bVar.f5720u.f16345A.setVisibility(0);
            }
            for (a aVar : aktivitas) {
                String str = aVar.f3710c;
                LinearLayout linearLayout = bVar.f5720u.f16348u;
                k.e(linearLayout, "llAktivitas");
                Context context = this.f5726g;
                if (context != null) {
                    TextView textView = new TextView(context);
                    textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                    linearLayout.addView(textView);
                    String str2 = "<i>\"" + str + "\"</i>";
                    if (Build.VERSION.SDK_INT >= 24) {
                        spanned = K.b.c(str2);
                    } else {
                        spanned = Html.fromHtml(str2);
                    }
                    textView.setText(spanned);
                } else {
                    k.m("context");
                    throw null;
                }
            }
            User i9 = this.f5725f.i();
            if (i9 == null || (konfigurasi = i9.getKonfigurasi()) == null || !konfigurasi.isActivity()) {
                bVar.f5721v.setVisibility(8);
                return;
            }
            bVar.f5721v.setVisibility(0);
            bVar.f5721v.setOnClickListener(new a(this, i6, 0));
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void e(o0 o0Var, int i6) {
        String str;
        Double d9;
        Konfigurasi konfigurasi;
        switch (this.f5724e) {
            case 0:
                l(o0Var, i6);
                return;
            default:
                h hVar = (h) o0Var;
                j jVar = (j) j(i6);
                D0 d02 = (D0) hVar.f5751u;
                d02.x = jVar;
                synchronized (d02) {
                    d02.f16372y |= 1;
                }
                d02.o();
                d02.D();
                String valueOf = String.valueOf(jVar.f3795c);
                User i9 = this.f5725f.i();
                if (i9 == null || (konfigurasi = i9.getKonfigurasi()) == null) {
                    str = null;
                } else {
                    str = konfigurasi.getTimezone();
                }
                String g5 = new BaseDateTime((Object) e.d(valueOf, str)).g("yyyy-MM-dd HH:mm:ss");
                k.e(g5, "toString(...)");
                hVar.f5751u.f16365u.setText(e.i(g5));
                Double d10 = jVar.f3797e;
                if (d10 == null || d10.doubleValue() != 0.0d || (d9 = jVar.f3798f) == null || d9.doubleValue() != 0.0d) {
                    hVar.f5751u.f16364t.setText(jVar.f3797e + ", " + jVar.f3798f);
                } else {
                    TextView textView = hVar.f5751u.f16364t;
                    Context context = this.f5726g;
                    if (context != null) {
                        textView.setText(context.getResources().getString(R.string.info_unknown_loc));
                    } else {
                        k.m("context");
                        throw null;
                    }
                }
                String str2 = jVar.f3796d;
                if (str2 != null) {
                    int hashCode = str2.hashCode();
                    if (hashCode != -1314275444) {
                        if (hashCode != 117625) {
                            if (hashCode == 117632 && str2.equals("wfo")) {
                                hVar.f5751u.f16366v.setText("WFO");
                                TextView textView2 = hVar.f5751u.f16366v;
                                Context context2 = this.f5726g;
                                if (context2 != null) {
                                    textView2.setBackground(K.e.e(context2, R.drawable.bg_wfo_rounded_fill));
                                    return;
                                } else {
                                    k.m("context");
                                    throw null;
                                }
                            } else {
                                return;
                            }
                        } else if (str2.equals("wfh")) {
                            hVar.f5751u.f16366v.setText("WFH");
                            TextView textView3 = hVar.f5751u.f16366v;
                            Context context3 = this.f5726g;
                            if (context3 != null) {
                                textView3.setBackground(K.e.e(context3, R.drawable.bg_wfh_rounded_fill));
                                return;
                            } else {
                                k.m("context");
                                throw null;
                            }
                        } else {
                            return;
                        }
                    } else if (str2.equals("dinas-luar")) {
                        hVar.f5751u.f16366v.setText("Dinas Luar");
                        TextView textView4 = hVar.f5751u.f16366v;
                        Context context4 = this.f5726g;
                        if (context4 != null) {
                            textView4.setBackground(K.e.e(context4, R.drawable.bg_dl_rounded_fill));
                            return;
                        } else {
                            k.m("context");
                            throw null;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    /* JADX WARNING: type inference failed for: r4v7, types: [U6.b, H0.o0] */
    /* JADX WARNING: type inference failed for: r4v13, types: [H0.o0, U6.h] */
    public final o0 g(ViewGroup viewGroup, int i6) {
        switch (this.f5724e) {
            case 0:
                k.f(viewGroup, "parent");
                Context context = viewGroup.getContext();
                k.f(context, "<set-?>");
                this.f5726g = context;
                LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
                if (from != null) {
                    g b9 = C0829c.b(from, R.layout.item_upload_presensi_manual, viewGroup, false);
                    k.e(b9, "inflate(...)");
                    A0 a02 = (A0) b9;
                    ? o0Var = new o0(a02.f15545i);
                    o0Var.f5720u = a02;
                    AppCompatButton appCompatButton = a02.f16347t;
                    k.e(appCompatButton, "fabTambahAktivitas");
                    o0Var.f5721v = appCompatButton;
                    return o0Var;
                }
                k.m("layoutInflater");
                throw null;
            default:
                k.f(viewGroup, "parent");
                Context context2 = viewGroup.getContext();
                k.f(context2, "<set-?>");
                this.f5726g = context2;
                LayoutInflater from2 = LayoutInflater.from(viewGroup.getContext());
                if (from2 != null) {
                    g b10 = C0829c.b(from2, R.layout.item_upload_presensi_non_biometrik, viewGroup, false);
                    k.e(b10, "inflate(...)");
                    C0 c02 = (C0) b10;
                    ? o0Var2 = new o0(c02.f15545i);
                    o0Var2.f5751u = c02;
                    return o0Var2;
                }
                k.m("layoutInflater");
                throw null;
        }
    }
}
