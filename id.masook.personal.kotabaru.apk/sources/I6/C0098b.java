package I6;

import A6.b;
import H0.H;
import H0.o0;
import I4.w;
import V2.n;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

/* renamed from: I6.b  reason: case insensitive filesystem */
public final class C0098b extends H {

    /* renamed from: g  reason: collision with root package name */
    public static final b f2706g = new b(4);

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2707e;

    /* renamed from: f  reason: collision with root package name */
    public final M5.b f2708f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0098b(M5.b bVar, int i6) {
        super(f2706g);
        this.f2707e = i6;
        switch (i6) {
            case 1:
                super(new b(5));
                this.f2708f = bVar;
                return;
            default:
                this.f2708f = bVar;
                return;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00b5 A[SYNTHETIC, Splitter:B:25:0x00b5] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x013f A[Catch:{ Exception -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(H0.o0 r8, int r9) {
        /*
            r7 = this;
            int r0 = r7.f2707e
            switch(r0) {
                case 0: goto L_0x0208;
                default: goto L_0x0005;
            }
        L_0x0005:
            I6.g r8 = (I6.g) r8
            java.lang.String r0 = "Lokasi:"
            java.lang.String r1 = "Presensi: <b>"
            I4.w r8 = r8.f2721u
            java.lang.Object r9 = r7.j(r9)
            id.masook.masookpersonal.data.remote.responses.PresensisItem r9 = (id.masook.masookpersonal.data.remote.responses.PresensisItem) r9
            org.joda.time.DateTime r2 = new org.joda.time.DateTime     // Catch:{ Exception -> 0x0030 }
            java.lang.String r3 = r9.getWaktuScan()     // Catch:{ Exception -> 0x0030 }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x0030 }
            M5.b r4 = r7.f2708f     // Catch:{ Exception -> 0x0030 }
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()     // Catch:{ Exception -> 0x0030 }
            if (r4 == 0) goto L_0x0033
            id.masook.masookpersonal.data.remote.models.Konfigurasi r4 = r4.getKonfigurasi()     // Catch:{ Exception -> 0x0030 }
            if (r4 == 0) goto L_0x0033
            java.lang.String r4 = r4.getTimezone()     // Catch:{ Exception -> 0x0030 }
            goto L_0x0034
        L_0x0030:
            r8 = move-exception
            goto L_0x0204
        L_0x0033:
            r4 = 0
        L_0x0034:
            java.util.Date r3 = W6.e.d(r3, r4)     // Catch:{ Exception -> 0x0030 }
            r2.<init>((java.lang.Object) r3)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r3 = "yyyy-MM-dd HH:mm:ss"
            java.lang.String r2 = r2.g(r3)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.k.e(r2, r3)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r2 = W6.e.i(r2)     // Catch:{ Exception -> 0x0030 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0030 }
            r3.<init>(r1)     // Catch:{ Exception -> 0x0030 }
            r3.append(r2)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r1 = "<font color=\"#b9b9b9\"> WIB</font></b>"
            r3.append(r1)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r1 = r3.toString()     // Catch:{ Exception -> 0x0030 }
            android.text.Spanned r1 = android.text.Html.fromHtml(r1, 0)     // Catch:{ Exception -> 0x0030 }
            java.lang.Object r2 = r8.f2686e     // Catch:{ Exception -> 0x0030 }
            android.widget.TextView r2 = (android.widget.TextView) r2     // Catch:{ Exception -> 0x0030 }
            java.lang.Object r3 = r8.f2684c
            androidx.appcompat.widget.AppCompatTextView r3 = (androidx.appcompat.widget.AppCompatTextView) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0030 }
            r4.<init>(r0)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r0 = r9.getNamaLokasi()     // Catch:{ Exception -> 0x0030 }
            if (r0 == 0) goto L_0x007e
            boolean r0 = d8.l.N(r0)     // Catch:{ Exception -> 0x0030 }
            if (r0 == 0) goto L_0x0079
            goto L_0x007e
        L_0x0079:
            java.lang.String r0 = r9.getNamaLokasi()     // Catch:{ Exception -> 0x0030 }
            goto L_0x009a
        L_0x007e:
            java.lang.String r0 = r9.getLatitude()     // Catch:{ Exception -> 0x0030 }
            java.lang.String r5 = r9.getLongitude()     // Catch:{ Exception -> 0x0030 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0030 }
            r6.<init>()     // Catch:{ Exception -> 0x0030 }
            r6.append(r0)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r0 = " - "
            r6.append(r0)     // Catch:{ Exception -> 0x0030 }
            r6.append(r5)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r0 = r6.toString()     // Catch:{ Exception -> 0x0030 }
        L_0x009a:
            r4.append(r0)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x0030 }
            r2.setText(r0)     // Catch:{ Exception -> 0x0030 }
            java.lang.Object r0 = r8.f2683b     // Catch:{ Exception -> 0x0030 }
            android.widget.TextView r0 = (android.widget.TextView) r0     // Catch:{ Exception -> 0x0030 }
            r0.setText(r1)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r0 = r9.getKode()     // Catch:{ Exception -> 0x0030 }
            java.lang.Object r8 = r8.f2685d
            androidx.appcompat.widget.AppCompatTextView r8 = (androidx.appcompat.widget.AppCompatTextView) r8
            if (r0 == 0) goto L_0x011f
            int r1 = r0.hashCode()     // Catch:{ Exception -> 0x0030 }
            r2 = -1314275444(0xffffffffb1a9bf8c, float:-4.9403237E-9)
            if (r1 == r2) goto L_0x0102
            r2 = 117618(0x1cb72, float:1.64818E-40)
            if (r1 == r2) goto L_0x00e5
            r2 = 117625(0x1cb79, float:1.64828E-40)
            if (r1 == r2) goto L_0x00c9
            goto L_0x011f
        L_0x00c9:
            java.lang.String r1 = "wfh"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0030 }
            if (r0 == 0) goto L_0x011f
            java.lang.String r0 = "WFH"
            r8.setText(r0)     // Catch:{ Exception -> 0x0030 }
            android.content.Context r0 = r8.getContext()     // Catch:{ Exception -> 0x0030 }
            r1 = 2131165416(0x7f0700e8, float:1.7945048E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r1)     // Catch:{ Exception -> 0x0030 }
            r8.setBackground(r0)     // Catch:{ Exception -> 0x0030 }
            goto L_0x0132
        L_0x00e5:
            java.lang.String r1 = "wfa"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0030 }
            if (r0 != 0) goto L_0x00ee
            goto L_0x011f
        L_0x00ee:
            java.lang.String r0 = "WFA"
            r8.setText(r0)     // Catch:{ Exception -> 0x0030 }
            android.content.Context r0 = r8.getContext()     // Catch:{ Exception -> 0x0030 }
            r1 = 2131165415(0x7f0700e7, float:1.7945046E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r1)     // Catch:{ Exception -> 0x0030 }
            r8.setBackground(r0)     // Catch:{ Exception -> 0x0030 }
            goto L_0x0132
        L_0x0102:
            java.lang.String r1 = "dinas-luar"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0030 }
            if (r0 != 0) goto L_0x010b
            goto L_0x011f
        L_0x010b:
            java.lang.String r0 = "Dinas Luar"
            r8.setText(r0)     // Catch:{ Exception -> 0x0030 }
            android.content.Context r0 = r8.getContext()     // Catch:{ Exception -> 0x0030 }
            r1 = 2131165345(0x7f0700a1, float:1.7944904E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r1)     // Catch:{ Exception -> 0x0030 }
            r8.setBackground(r0)     // Catch:{ Exception -> 0x0030 }
            goto L_0x0132
        L_0x011f:
            java.lang.String r0 = "WFO"
            r8.setText(r0)     // Catch:{ Exception -> 0x0030 }
            android.content.Context r0 = r8.getContext()     // Catch:{ Exception -> 0x0030 }
            r1 = 2131165417(0x7f0700e9, float:1.794505E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r1)     // Catch:{ Exception -> 0x0030 }
            r8.setBackground(r0)     // Catch:{ Exception -> 0x0030 }
        L_0x0132:
            java.lang.String r8 = r9.getLabel()     // Catch:{ Exception -> 0x0030 }
            r3.setText(r8)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r8 = r9.getLabel()     // Catch:{ Exception -> 0x0030 }
            if (r8 == 0) goto L_0x0207
            int r9 = r8.hashCode()     // Catch:{ Exception -> 0x0030 }
            r0 = 2131034188(0x7f05004c, float:1.7678886E38)
            r1 = 2131165397(0x7f0700d5, float:1.794501E38)
            switch(r9) {
                case -1549884371: goto L_0x01de;
                case -1439925292: goto L_0x01b8;
                case -690938860: goto L_0x0198;
                case -291055938: goto L_0x0176;
                case 857334304: goto L_0x014e;
                default: goto L_0x014c;
            }     // Catch:{ Exception -> 0x0030 }
        L_0x014c:
            goto L_0x0207
        L_0x014e:
            java.lang.String r9 = "Di Luar Jadwal"
            boolean r8 = r8.equals(r9)     // Catch:{ Exception -> 0x0030 }
            if (r8 != 0) goto L_0x0158
            goto L_0x0207
        L_0x0158:
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            r9 = 2131165370(0x7f0700ba, float:1.7944955E38)
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r9)     // Catch:{ Exception -> 0x0030 }
            r3.setBackground(r8)     // Catch:{ Exception -> 0x0030 }
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            r9 = 2131034195(0x7f050053, float:1.76789E38)
            int r8 = K.e.c(r8, r9)     // Catch:{ Exception -> 0x0030 }
            r3.setTextColor(r8)     // Catch:{ Exception -> 0x0030 }
            goto L_0x0207
        L_0x0176:
            java.lang.String r9 = "Terlambat"
            boolean r8 = r8.equals(r9)     // Catch:{ Exception -> 0x0030 }
            if (r8 != 0) goto L_0x0180
            goto L_0x0207
        L_0x0180:
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r1)     // Catch:{ Exception -> 0x0030 }
            r3.setBackground(r8)     // Catch:{ Exception -> 0x0030 }
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            int r8 = K.e.c(r8, r0)     // Catch:{ Exception -> 0x0030 }
            r3.setTextColor(r8)     // Catch:{ Exception -> 0x0030 }
            goto L_0x0207
        L_0x0198:
            java.lang.String r9 = "Pulang Cepat"
            boolean r8 = r8.equals(r9)     // Catch:{ Exception -> 0x0030 }
            if (r8 != 0) goto L_0x01a1
            goto L_0x0207
        L_0x01a1:
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r1)     // Catch:{ Exception -> 0x0030 }
            r3.setBackground(r8)     // Catch:{ Exception -> 0x0030 }
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            int r8 = K.e.c(r8, r0)     // Catch:{ Exception -> 0x0030 }
            r3.setTextColor(r8)     // Catch:{ Exception -> 0x0030 }
            goto L_0x0207
        L_0x01b8:
            java.lang.String r9 = "Tepat Waktu"
            boolean r8 = r8.equals(r9)     // Catch:{ Exception -> 0x0030 }
            if (r8 != 0) goto L_0x01c1
            goto L_0x0207
        L_0x01c1:
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            r9 = 2131165355(0x7f0700ab, float:1.7944925E38)
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r9)     // Catch:{ Exception -> 0x0030 }
            r3.setBackground(r8)     // Catch:{ Exception -> 0x0030 }
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            r9 = 2131034173(0x7f05003d, float:1.7678856E38)
            int r8 = K.e.c(r8, r9)     // Catch:{ Exception -> 0x0030 }
            r3.setTextColor(r8)     // Catch:{ Exception -> 0x0030 }
            goto L_0x0207
        L_0x01de:
            java.lang.String r9 = "Istirahat"
            boolean r8 = r8.equals(r9)     // Catch:{ Exception -> 0x0030 }
            if (r8 != 0) goto L_0x01e7
            goto L_0x0207
        L_0x01e7:
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            r9 = 2131165334(0x7f070096, float:1.7944882E38)
            android.graphics.drawable.Drawable r8 = K.e.e(r8, r9)     // Catch:{ Exception -> 0x0030 }
            r3.setBackground(r8)     // Catch:{ Exception -> 0x0030 }
            android.content.Context r8 = r3.getContext()     // Catch:{ Exception -> 0x0030 }
            r9 = 2131034168(0x7f050038, float:1.7678846E38)
            int r8 = K.e.c(r8, r9)     // Catch:{ Exception -> 0x0030 }
            r3.setTextColor(r8)     // Catch:{ Exception -> 0x0030 }
            goto L_0x0207
        L_0x0204:
            r8.printStackTrace()
        L_0x0207:
            return
        L_0x0208:
            I6.a r8 = (I6.C0097a) r8
            java.lang.Object r9 = r7.j(r9)
            id.masook.masookpersonal.data.remote.responses.AktivitasModel r9 = (id.masook.masookpersonal.data.remote.responses.AktivitasModel) r9
            V2.n r8 = r8.f2705u
            java.lang.Object r0 = r8.f5931c
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = r9.getAktivitas()
            if (r1 == 0) goto L_0x021d
            goto L_0x021f
        L_0x021d:
            java.lang.String r1 = "-"
        L_0x021f:
            r0.setText(r1)
            org.joda.time.DateTime r0 = new org.joda.time.DateTime
            java.lang.String r1 = r9.getTanggal()
            java.lang.String r9 = r9.getWaktu()
            java.lang.String r2 = " "
            java.lang.String r9 = kotlin.jvm.internal.j.g(r1, r2, r9)
            M5.b r1 = r7.f2708f
            id.masook.masookpersonal.data.remote.models.User r1 = r1.i()
            if (r1 == 0) goto L_0x0245
            id.masook.masookpersonal.data.remote.models.Konfigurasi r1 = r1.getKonfigurasi()
            if (r1 == 0) goto L_0x0245
            java.lang.String r1 = r1.getTimezone()
            goto L_0x0246
        L_0x0245:
            r1 = 0
        L_0x0246:
            java.util.Date r9 = W6.e.d(r9, r1)
            r0.<init>((java.lang.Object) r9)
            java.lang.String r9 = "yyyy-MM-dd HH:mm:ss"
            java.lang.String r9 = r0.g(r9)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.k.e(r9, r0)
            java.lang.String r9 = W6.e.i(r9)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<b>"
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = "<font color=\"#b9b9b9\"> WIB</font></b>"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            android.text.Spanned r9 = android.text.Html.fromHtml(r9, 0)
            java.lang.Object r8 = r8.f5930b
            android.widget.TextView r8 = (android.widget.TextView) r8
            r8.setText(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I6.C0098b.e(H0.o0, int):void");
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [I6.a, H0.o0] */
    /* JADX WARNING: type inference failed for: r11v11, types: [I6.g, H0.o0] */
    public final o0 g(ViewGroup viewGroup, int i6) {
        switch (this.f2707e) {
            case 0:
                k.f(viewGroup, "parent");
                LayoutInflater.from(viewGroup.getContext());
                k.f(viewGroup.getContext(), "<set-?>");
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_list_aktivitas, viewGroup, false);
                ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                int i9 = R.id.tvDateRiwayatCuti;
                TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDateRiwayatCuti);
                if (textView != null) {
                    i9 = R.id.tvDescAktivitas;
                    TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvDescAktivitas);
                    if (textView2 != null) {
                        n nVar = new n((ViewGroup) constraintLayout, (View) textView, (View) textView2, 21);
                        ? o0Var = new o0(constraintLayout);
                        o0Var.f2705u = nVar;
                        return o0Var;
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i9)));
            default:
                k.f(viewGroup, "parent");
                View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_content_history, viewGroup, false);
                int i10 = R.id.tvJamPresensiHistory;
                TextView textView3 = (TextView) C0540e2.n(inflate2, R.id.tvJamPresensiHistory);
                if (textView3 != null) {
                    i10 = R.id.tvLabelHistory;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) C0540e2.n(inflate2, R.id.tvLabelHistory);
                    if (appCompatTextView != null) {
                        i10 = R.id.tvLabelKategoriAbsen;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) C0540e2.n(inflate2, R.id.tvLabelKategoriAbsen);
                        if (appCompatTextView2 != null) {
                            i10 = R.id.tvLokasiPresensiHistory;
                            TextView textView4 = (TextView) C0540e2.n(inflate2, R.id.tvLokasiPresensiHistory);
                            if (textView4 != null) {
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) inflate2;
                                w wVar = new w(constraintLayout2, textView3, appCompatTextView, appCompatTextView2, textView4, 23);
                                ? o0Var2 = new o0(constraintLayout2);
                                o0Var2.f2721u = wVar;
                                return o0Var2;
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate2.getResources().getResourceName(i10)));
        }
    }
}
