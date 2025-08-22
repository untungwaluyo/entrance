package x6;

import H7.r;
import N7.j;
import V7.p;
import f8.C0964u;
import id.masook.masookpersonal.data.remote.responses.GetDetailCutiResponse;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ DetailCutiActivity f24171e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ GetDetailCutiResponse f24172f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(DetailCutiActivity detailCutiActivity, GetDetailCutiResponse getDetailCutiResponse, L7.d dVar) {
        super(2, dVar);
        this.f24171e = detailCutiActivity;
        this.f24172f = getDetailCutiResponse;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f24171e, this.f24172f, dVar);
    }

    /* JADX WARNING: type inference failed for: r2v8, types: [a8.c, a8.a] */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0398, code lost:
        if (java.lang.String.valueOf(r0).equals("null") == false) goto L_0x039a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            com.bumptech.glide.c.p(r21)
            id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity r2 = r0.f24171e
            android.app.Dialog r3 = r2.f17717N
            if (r3 == 0) goto L_0x0474
            r3.dismiss()
            g6.e r3 = r2.f17708E
            java.lang.String r5 = "binding"
            if (r3 == 0) goto L_0x046d
            android.widget.ScrollView r3 = r3.f16573n
            r6 = 0
            r3.setVisibility(r6)
            id.masook.masookpersonal.data.remote.responses.GetDetailCutiResponse r3 = r0.f24172f
            id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti r7 = r3.getData()
            if (r7 == 0) goto L_0x0027
            java.lang.Object r7 = r7.getFileLampiran()
            goto L_0x0028
        L_0x0027:
            r7 = 0
        L_0x0028:
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r2.f17713J = r7
            G6.b r7 = r2.Q
            if (r7 == 0) goto L_0x0466
            id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti r8 = r3.getData()
            if (r8 == 0) goto L_0x003d
            java.util.ArrayList r8 = r8.getPetugasSetujus()
            goto L_0x003e
        L_0x003d:
            r8 = 0
        L_0x003e:
            r7.k(r8)
            M5.b r7 = r2.t()
            id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti r8 = r3.getData()
            android.content.SharedPreferences r7 = r7.f4130c
            android.content.SharedPreferences$Editor r7 = r7.edit()
            S4.n r9 = new S4.n
            r9.<init>()
            java.lang.String r8 = r9.f(r8)
            java.lang.String r9 = "DetailCutiUser"
            r7.putString(r9, r8)
            r7.apply()
            y1.e r7 = U8.a.f5785a
            M5.b r8 = r2.t()
            id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti r8 = r8.b()
            java.util.Objects.toString(r8)
            java.lang.Object[] r8 = new java.lang.Object[r6]
            r7.getClass()
            y1.C1868e.j(r8)
            g6.e r7 = r2.f17708E
            if (r7 == 0) goto L_0x045f
            id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti r8 = r3.getData()
            if (r8 == 0) goto L_0x0084
            java.lang.Object r9 = r8.getLampiran()
            goto L_0x0085
        L_0x0084:
            r9 = 0
        L_0x0085:
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r10 = 47
            java.lang.String r9 = d8.l.b0(r10, r9, r9)
            java.lang.String r10 = "<u>"
            java.lang.String r11 = "</u>"
            java.lang.String r10 = A1.c.k(r10, r9, r11)
            int r11 = android.os.Build.VERSION.SDK_INT
            android.widget.TextView r12 = r7.f16580u
            r13 = 24
            if (r11 < r13) goto L_0x00a9
            android.widget.TextView r9 = r7.f16581v
            android.text.Spanned r10 = android.text.Html.fromHtml(r10, 0)
            r9.setText(r10)
            goto L_0x00ac
        L_0x00a9:
            r12.setText(r9)
        L_0x00ac:
            if (r8 == 0) goto L_0x00b3
            java.lang.String r9 = r8.getKeterangan()
            goto L_0x00b4
        L_0x00b3:
            r9 = 0
        L_0x00b4:
            android.widget.TextView r10 = r7.f16574o
            r10.setText(r9)
            if (r8 == 0) goto L_0x00c6
            id.masook.masookpersonal.data.remote.models.cuti.CutiKategori r9 = r8.getCutiKategori()
            if (r9 == 0) goto L_0x00c6
            java.lang.String r9 = r9.getNama()
            goto L_0x00c7
        L_0x00c6:
            r9 = 0
        L_0x00c7:
            r12.setText(r9)
            if (r8 == 0) goto L_0x00d7
            id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti r9 = r8.getUsers()
            if (r9 == 0) goto L_0x00d7
            java.lang.String r9 = r9.getNama()
            goto L_0x00d8
        L_0x00d7:
            r9 = 0
        L_0x00d8:
            android.widget.TextView r10 = r7.f16578s
            r10.setText(r9)
            if (r8 == 0) goto L_0x00f0
            java.lang.String r9 = r8.getTglAwal()
            if (r9 == 0) goto L_0x00f0
            java.lang.String r10 = r8.getTglAkhir()
            if (r10 == 0) goto L_0x00f0
            java.lang.String r9 = W6.a.l(r9, r10)
            goto L_0x00f1
        L_0x00f0:
            r9 = 0
        L_0x00f1:
            android.widget.TextView r10 = r7.f16575p
            r10.setText(r9)
            if (r8 == 0) goto L_0x00fd
            java.lang.String r9 = r8.getCreatedAt()
            goto L_0x00fe
        L_0x00fd:
            r9 = 0
        L_0x00fe:
            android.widget.TextView r10 = r7.f16576q
            org.joda.time.DurationFieldType r11 = org.joda.time.DurationFieldType.f21410i
            java.lang.String r14 = " jam yang lalu"
            java.lang.String r15 = " hari yang lalu"
            java.lang.String r16 = "yyyy-MM-dd HH:mm:ss"
            java.lang.String r4 = "-"
            if (r9 == 0) goto L_0x0112
            int r9 = r9.length()
            if (r9 != 0) goto L_0x0119
        L_0x0112:
            r18 = r2
            r13 = r3
            r19 = r5
            goto L_0x019c
        L_0x0119:
            org.joda.time.DateTime r9 = new org.joda.time.DateTime
            r9.<init>()
            if (r8 == 0) goto L_0x0127
            java.lang.String r17 = r8.getCreatedAt()
            r6 = r17
            goto L_0x0128
        L_0x0127:
            r6 = 0
        L_0x0128:
            Q8.a r13 = org.joda.time.format.a.a(r16)
            org.joda.time.DateTime r6 = org.joda.time.DateTime.m(r6, r13)
            org.joda.time.LocalDate r13 = new org.joda.time.LocalDate
            r18 = r2
            long r1 = r9.b()
            N8.a r0 = r9.a()
            r13.<init>(r1, r0)
            org.joda.time.LocalDate r0 = new org.joda.time.LocalDate
            long r1 = r6.b()
            r19 = r5
            N8.a r5 = r6.a()
            r0.<init>(r1, r5)
            org.joda.time.Days r0 = org.joda.time.Days.e(r13, r0)
            int r0 = r0.c()
            int r0 = java.lang.Math.abs(r0)
            org.joda.time.Hours r1 = org.joda.time.Hours.f21413a
            java.util.concurrent.atomic.AtomicReference r1 = N8.c.f4379a
            N8.a r1 = r9.a()
            if (r1 != 0) goto L_0x0168
            org.joda.time.chrono.ISOChronology r1 = org.joda.time.chrono.ISOChronology.U()
        L_0x0168:
            N8.d r1 = r11.a(r1)
            long r5 = r6.b()
            r13 = r3
            long r2 = r9.b()
            int r1 = r1.c(r5, r2)
            org.joda.time.Hours r1 = org.joda.time.Hours.d(r1)
            int r1 = r1.c()
            int r1 = java.lang.Math.abs(r1)
            if (r1 != 0) goto L_0x0189
            r2 = 1
            int r1 = r1 + r2
        L_0x0189:
            java.lang.String r2 = "diajukan "
            r3 = 24
            if (r1 <= r3) goto L_0x0194
            java.lang.String r0 = A1.c.g(r0, r2, r15)
            goto L_0x0198
        L_0x0194:
            java.lang.String r0 = A1.c.g(r1, r2, r14)
        L_0x0198:
            r10.setText(r0)
            goto L_0x019f
        L_0x019c:
            r10.setText(r4)
        L_0x019f:
            if (r8 == 0) goto L_0x01a6
            java.lang.Integer r0 = r8.getKStatus()
            goto L_0x01a7
        L_0x01a6:
            r0 = 0
        L_0x01a7:
            android.widget.ImageView r1 = r7.f16569i
            androidx.appcompat.widget.LinearLayoutCompat r2 = r7.j
            android.widget.TextView r3 = r7.f16577r
            r9 = 2131820781(0x7f1100ed, float:1.9274287E38)
            if (r0 != 0) goto L_0x01b3
            goto L_0x01f1
        L_0x01b3:
            int r6 = r0.intValue()
            r5 = 3
            if (r6 != r5) goto L_0x01f1
            android.content.Context r0 = r3.getContext()
            java.lang.String r0 = r0.getString(r9)
            r3.setText(r0)
            android.content.Context r0 = r3.getContext()
            r4 = 2131034183(0x7f050047, float:1.7678876E38)
            int r0 = K.e.c(r0, r4)
            r3.setTextColor(r0)
            android.content.Context r0 = r2.getContext()
            r3 = 2131165370(0x7f0700ba, float:1.7944955E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r3)
            r2.setBackground(r0)
            android.content.Context r0 = r1.getContext()
            r2 = 2131165521(0x7f070151, float:1.7945261E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r2)
            r1.setImageDrawable(r0)
            goto L_0x0374
        L_0x01f1:
            if (r0 != 0) goto L_0x01f4
            goto L_0x0232
        L_0x01f4:
            int r5 = r0.intValue()
            r6 = 4
            if (r5 != r6) goto L_0x0232
            android.content.Context r0 = r3.getContext()
            java.lang.String r0 = r0.getString(r9)
            r3.setText(r0)
            android.content.Context r0 = r3.getContext()
            r4 = 2131034183(0x7f050047, float:1.7678876E38)
            int r0 = K.e.c(r0, r4)
            r3.setTextColor(r0)
            android.content.Context r0 = r2.getContext()
            r3 = 2131165370(0x7f0700ba, float:1.7944955E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r3)
            r2.setBackground(r0)
            android.content.Context r0 = r1.getContext()
            r2 = 2131165521(0x7f070151, float:1.7945261E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r2)
            r1.setImageDrawable(r0)
            goto L_0x0374
        L_0x0232:
            if (r0 != 0) goto L_0x0235
            goto L_0x0276
        L_0x0235:
            int r5 = r0.intValue()
            r6 = 5
            if (r5 != r6) goto L_0x0276
            android.content.Context r0 = r3.getContext()
            r4 = 2131820779(0x7f1100eb, float:1.9274283E38)
            java.lang.String r0 = r0.getString(r4)
            r3.setText(r0)
            android.content.Context r0 = r3.getContext()
            r4 = 2131034173(0x7f05003d, float:1.7678856E38)
            int r0 = K.e.c(r0, r4)
            r3.setTextColor(r0)
            android.content.Context r0 = r2.getContext()
            r3 = 2131165355(0x7f0700ab, float:1.7944925E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r3)
            r2.setBackground(r0)
            android.content.Context r0 = r1.getContext()
            r2 = 2131165519(0x7f07014f, float:1.7945257E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r2)
            r1.setImageDrawable(r0)
            goto L_0x0374
        L_0x0276:
            if (r0 != 0) goto L_0x0279
            goto L_0x02ba
        L_0x0279:
            int r5 = r0.intValue()
            r6 = 6
            if (r5 != r6) goto L_0x02ba
            android.content.Context r0 = r3.getContext()
            r4 = 2131820780(0x7f1100ec, float:1.9274285E38)
            java.lang.String r0 = r0.getString(r4)
            r3.setText(r0)
            android.content.Context r0 = r3.getContext()
            r4 = 2131034188(0x7f05004c, float:1.7678886E38)
            int r0 = K.e.c(r0, r4)
            r3.setTextColor(r0)
            android.content.Context r0 = r2.getContext()
            r3 = 2131165397(0x7f0700d5, float:1.794501E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r3)
            r2.setBackground(r0)
            android.content.Context r0 = r1.getContext()
            r2 = 2131165522(0x7f070152, float:1.7945263E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r0, r2)
            r1.setImageDrawable(r0)
            goto L_0x0374
        L_0x02ba:
            if (r0 != 0) goto L_0x02be
            goto L_0x0374
        L_0x02be:
            int r0 = r0.intValue()
            r1 = 8
            if (r0 != r1) goto L_0x0374
            android.widget.ImageView r0 = r7.f16567g
            r0.setVisibility(r1)
            r2.setVisibility(r1)
            id.masook.masookpersonal.data.remote.models.cuti.CutiKategori r0 = r8.getCutiKategori()
            if (r0 == 0) goto L_0x02d9
            java.lang.String r0 = r0.getNama()
            goto L_0x02da
        L_0x02d9:
            r0 = 0
        L_0x02da:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Pembatalan "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r12.setText(r0)
            java.lang.String r0 = r8.getUpdatedAt()
            if (r0 == 0) goto L_0x0371
            int r0 = r0.length()
            if (r0 != 0) goto L_0x02f9
            goto L_0x0371
        L_0x02f9:
            org.joda.time.DateTime r0 = new org.joda.time.DateTime
            r0.<init>()
            java.lang.String r1 = r8.getUpdatedAt()
            Q8.a r2 = org.joda.time.format.a.a(r16)
            org.joda.time.DateTime r1 = org.joda.time.DateTime.m(r1, r2)
            org.joda.time.LocalDate r2 = new org.joda.time.LocalDate
            long r3 = r0.b()
            N8.a r5 = r0.a()
            r2.<init>(r3, r5)
            org.joda.time.LocalDate r3 = new org.joda.time.LocalDate
            long r4 = r1.b()
            N8.a r6 = r1.a()
            r3.<init>(r4, r6)
            org.joda.time.Days r2 = org.joda.time.Days.e(r2, r3)
            int r2 = r2.c()
            int r2 = java.lang.Math.abs(r2)
            org.joda.time.Hours r3 = org.joda.time.Hours.f21413a
            java.util.concurrent.atomic.AtomicReference r3 = N8.c.f4379a
            N8.a r3 = r0.a()
            if (r3 != 0) goto L_0x033e
            org.joda.time.chrono.ISOChronology r3 = org.joda.time.chrono.ISOChronology.U()
        L_0x033e:
            N8.d r3 = r11.a(r3)
            long r4 = r1.b()
            long r0 = r0.b()
            int r0 = r3.c(r4, r0)
            org.joda.time.Hours r0 = org.joda.time.Hours.d(r0)
            int r0 = r0.c()
            int r0 = java.lang.Math.abs(r0)
            if (r0 != 0) goto L_0x035e
            r1 = 1
            int r0 = r0 + r1
        L_0x035e:
            java.lang.String r1 = "dibatalkan "
            r3 = 24
            if (r0 <= r3) goto L_0x0369
            java.lang.String r0 = A1.c.g(r2, r1, r15)
            goto L_0x036d
        L_0x0369:
            java.lang.String r0 = A1.c.g(r0, r1, r14)
        L_0x036d:
            r10.setText(r0)
            goto L_0x0374
        L_0x0371:
            r10.setText(r4)
        L_0x0374:
            if (r8 == 0) goto L_0x037b
            java.lang.Object r0 = r8.getLampiran()
            goto L_0x037c
        L_0x037b:
            r0 = 0
        L_0x037c:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "null"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x039a
            if (r8 == 0) goto L_0x038f
            java.lang.Object r0 = r8.getFileLampiran()
            goto L_0x0390
        L_0x038f:
            r0 = 0
        L_0x0390:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x03a7
        L_0x039a:
            androidx.appcompat.widget.LinearLayoutCompat r0 = r7.f16570k
            r1 = 8
            r0.setVisibility(r1)
            androidx.appcompat.widget.LinearLayoutCompat r0 = r7.f16571l
            r1 = 0
            r0.setVisibility(r1)
        L_0x03a7:
            if (r8 == 0) goto L_0x03ba
            java.lang.String r0 = r8.getTglAwal()
            if (r0 == 0) goto L_0x03ba
            java.lang.String r1 = r8.getTglAkhir()
            if (r1 == 0) goto L_0x03ba
            java.lang.String r0 = W6.a.a(r0, r1)
            goto L_0x03bb
        L_0x03ba:
            r0 = 0
        L_0x03bb:
            android.widget.TextView r1 = r7.f16579t
            r1.setText(r0)
            id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti r0 = r13.getData()
            if (r0 == 0) goto L_0x0422
            java.util.ArrayList r0 = r0.getPetugasSetujus()
            if (r0 == 0) goto L_0x0422
            java.util.Iterator r0 = r0.iterator()
        L_0x03d0:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0422
            java.lang.Object r1 = r0.next()
            id.masook.masookpersonal.data.remote.models.cuti.PetugasSetujuCutiItem r1 = (id.masook.masookpersonal.data.remote.models.cuti.PetugasSetujuCutiItem) r1
            y1.e r2 = U8.a.f5785a
            id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti r3 = r1.getMStatus()
            if (r3 == 0) goto L_0x03e7
            r3.getKStatus()
        L_0x03e7:
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r2.getClass()
            y1.C1868e.j(r4)
            a8.c r2 = new a8.c
            r3 = 5
            r4 = 8
            r5 = 1
            r2.<init>(r3, r4, r5)
            id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti r1 = r1.getMStatus()
            if (r1 == 0) goto L_0x0404
            java.lang.Integer r1 = r1.getKStatus()
            goto L_0x0405
        L_0x0404:
            r1 = 0
        L_0x0405:
            if (r1 == 0) goto L_0x041c
            int r1 = r1.intValue()
            boolean r1 = r2.a(r1)
            if (r1 == 0) goto L_0x041c
            r1 = r18
            r1.f17719P = r5
            r2 = 0
            java.lang.Object[] r6 = new java.lang.Object[r2]
            y1.C1868e.j(r6)
            goto L_0x041f
        L_0x041c:
            r1 = r18
            r2 = 0
        L_0x041f:
            r18 = r1
            goto L_0x03d0
        L_0x0422:
            r1 = r18
            g6.e r0 = r1.f17708E
            if (r0 == 0) goto L_0x045a
            de.hdodenhof.circleimageview.CircleImageView r0 = r0.f16566f
            id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti r2 = r13.getData()
            if (r2 == 0) goto L_0x043b
            id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti r2 = r2.getUsers()
            if (r2 == 0) goto L_0x043b
            java.lang.String r2 = r2.getFileFoto()
            goto L_0x043c
        L_0x043b:
            r2 = 0
        L_0x043c:
            W6.e.p(r0, r2)
            id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti r0 = r13.getData()
            if (r0 == 0) goto L_0x0450
            id.masook.masookpersonal.data.remote.models.cuti.UserDataCuti r0 = r0.getUsers()
            if (r0 == 0) goto L_0x0450
            java.lang.String r4 = r0.getNama()
            goto L_0x0451
        L_0x0450:
            r4 = 0
        L_0x0451:
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r1.f17712I = r0
            H7.r r0 = H7.r.f2055a
            return r0
        L_0x045a:
            kotlin.jvm.internal.k.m(r19)
            r0 = 0
            throw r0
        L_0x045f:
            r19 = r5
            r0 = 0
            kotlin.jvm.internal.k.m(r19)
            throw r0
        L_0x0466:
            r0 = 0
            java.lang.String r1 = "petugasAdapter"
            kotlin.jvm.internal.k.m(r1)
            throw r0
        L_0x046d:
            r19 = r5
            r0 = 0
            kotlin.jvm.internal.k.m(r19)
            throw r0
        L_0x0474:
            r0 = 0
            java.lang.String r1 = "dialogLoadingGet"
            kotlin.jvm.internal.k.m(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x6.d.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        L7.d dVar = (L7.d) obj2;
        r rVar = r.f2055a;
        ((d) d(dVar, (C0964u) obj)).g(rVar);
        return rVar;
    }
}
