package W6;

import A1.c;
import G3.f;
import K.e;
import Q8.C0157a;
import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.i;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import d8.l;
import dagger.android.support.DaggerAppCompatActivity;
import id.masook.masookpersonal.data.remote.models.cuti.MStatusDaftarCuti;
import id.masook.personal.kotabaru.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.k;
import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;
import org.joda.time.Days;
import org.joda.time.DurationFieldType;
import org.joda.time.LocalTime;
import org.joda.time.chrono.ISOChronology;
import s0.C1690F;
import s0.C1693a;
import x5.C1842a;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6248a = {"Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember"};

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f6249b = {"Jan", "Feb", "Mar", "Apr", "Mei", "Jun", "Jul", "Agu", "Sep", "Okt", "Nov", "Des"};

    /* renamed from: c  reason: collision with root package name */
    public static String f6250c = "0";

    /* renamed from: d  reason: collision with root package name */
    public static boolean f6251d = false;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f6252e = false;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f6253f = false;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f6254g = false;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f6255h = false;

    /* renamed from: i  reason: collision with root package name */
    public static boolean f6256i = false;
    public static String j = "";

    /* renamed from: k  reason: collision with root package name */
    public static String f6257k = "";

    /* renamed from: l  reason: collision with root package name */
    public static boolean f6258l;

    public static final String a(String str, String str2) {
        String str3;
        k.f(str, "tglAwal");
        k.f(str2, "tglAkhir");
        String[] strArr = {"Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Min"};
        String[] strArr2 = {"Jan", "Feb", "Mar", "Apr", "Mei", "Jun", "Jul", "Agu", "Sep", "Okt", "Nov", "Des"};
        C0157a a3 = org.joda.time.format.a.a("yyyy-MM-dd");
        DateTime m4 = DateTime.m(str, a3);
        DateTime m9 = DateTime.m(str2, a3);
        String g5 = m4.g("MMM");
        String g9 = m9.g("MMM");
        String l5 = l(str, str2);
        if (l5.compareTo(String.valueOf(Integer.parseInt("1"))) <= 0) {
            String str4 = strArr[m4.e() - 1];
            String g10 = m4.g("dd");
            String str5 = strArr2[m4.f() - 1];
            String g11 = m4.g("yyyy");
            StringBuilder sb = new StringBuilder();
            sb.append(str4);
            sb.append(", ");
            sb.append(g10);
            sb.append(" ");
            sb.append(str5);
            str3 = c.n(sb, " ", g11);
        } else if (k.a(g5, g9)) {
            String g12 = m4.g("dd");
            String g13 = m9.g("dd");
            String str6 = strArr2[m4.f() - 1];
            String g14 = m9.g("yyyy");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(g12);
            sb2.append(" - ");
            sb2.append(g13);
            sb2.append(" ");
            sb2.append(str6);
            str3 = c.n(sb2, " ", g14);
        } else {
            str3 = m4.g("dd") + " " + strArr2[m4.f() - 1] + " - " + m9.g("dd") + " " + strArr2[m9.f() - 1] + " " + m9.g("yyyy");
        }
        return str3 + " . " + l5 + " hari";
    }

    public static final String b(String str) {
        try {
            return org.joda.time.format.a.a("dd MMMM yyyy - HH:mm").c(DateTime.m(str, org.joda.time.format.a.a("yyyy-MM-dd HH:mm:ss")));
        } catch (Exception e9) {
            e9.printStackTrace();
            return "";
        }
    }

    public static final String c(long j5) {
        try {
            String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(j5));
            return format + "T00:00:00Z";
        } catch (Exception e9) {
            e9.printStackTrace();
            return "";
        }
    }

    public static final String d(long j5) {
        try {
            String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(j5));
            k.c(format);
            return format;
        } catch (Exception e9) {
            e9.printStackTrace();
            return "";
        }
    }

    public static void e(LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2) {
        k.f(linearLayoutCompat, "linearLayout");
        k.f(linearLayoutCompat2, "before");
        linearLayoutCompat.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(200).setInterpolator(new AccelerateInterpolator()).setListener(new f((Object) linearLayoutCompat, 5));
        if (linearLayoutCompat.getVisibility() == 0 || linearLayoutCompat.getVisibility() == 4) {
            linearLayoutCompat.setVisibility(8);
            linearLayoutCompat2.setVisibility(0);
        }
    }

    public static boolean f(Context context) {
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = context.getSystemService("connectivity");
            k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            if (Build.VERSION.SDK_INT >= 23) {
                Network b9 = connectivityManager.getActiveNetwork();
                if (b9 == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(b9)) == null) {
                    return false;
                }
                if (!networkCapabilities.hasTransport(1)) {
                    if (!networkCapabilities.hasTransport(0)) {
                        if (!networkCapabilities.hasTransport(3)) {
                            return false;
                        }
                    }
                }
            } else {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    return false;
                }
                int type = activeNetworkInfo.getType();
                if (!(type == 0 || type == 1 || type == 9)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e9) {
            e9.printStackTrace();
            return false;
        }
    }

    public static void g(Context context, String str) {
        TextView textView;
        Drawable background;
        k.f(context, "context");
        k.f(str, "text");
        try {
            int c9 = e.c(context, R.color.toastErrorBgColor);
            int c10 = e.c(context, R.color.toastErrorTextColor);
            Toast makeText = Toast.makeText(context, str, 0);
            View view = makeText.getView();
            if (!(view == null || (background = view.getBackground()) == null)) {
                background.setColorFilter(c9, PorterDuff.Mode.SRC_IN);
            }
            if (view != null) {
                textView = (TextView) view.findViewById(16908299);
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setTextColor(c10);
            }
            makeText.show();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static void h(Context context, String str) {
        TextView textView;
        Drawable background;
        k.f(context, "context");
        k.f(str, "text");
        try {
            int c9 = e.c(context, R.color.toastErrorBgColor);
            int c10 = e.c(context, R.color.toastErrorTextColor);
            Toast makeText = Toast.makeText(context, str, 1);
            View view = makeText.getView();
            if (!(view == null || (background = view.getBackground()) == null)) {
                background.setColorFilter(c9, PorterDuff.Mode.SRC_IN);
            }
            if (view != null) {
                textView = (TextView) view.findViewById(16908299);
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setTextColor(c10);
            }
            makeText.show();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static void i(Context context, String str) {
        TextView textView;
        Drawable background;
        k.f(str, "text");
        try {
            int c9 = e.c(context, R.color.toastSuccessBgColor);
            int c10 = e.c(context, R.color.toastSuccessTextColor);
            Toast makeText = Toast.makeText(context, str, 1);
            View view = makeText.getView();
            if (!(view == null || (background = view.getBackground()) == null)) {
                background.setColorFilter(c9, PorterDuff.Mode.SRC_IN);
            }
            if (view != null) {
                textView = (TextView) view.findViewById(16908299);
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setTextColor(c10);
            }
            makeText.show();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static void j(Context context, String str) {
        TextView textView;
        Drawable background;
        k.f(context, "context");
        try {
            int c9 = e.c(context, R.color.toastSuccessBgColor);
            int c10 = e.c(context, R.color.toastSuccessTextColor);
            Toast makeText = Toast.makeText(context, str, 0);
            View view = makeText.getView();
            if (!(view == null || (background = view.getBackground()) == null)) {
                background.setColorFilter(c9, PorterDuff.Mode.SRC_IN);
            }
            if (view != null) {
                textView = (TextView) view.findViewById(16908299);
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setTextColor(c10);
            }
            makeText.show();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static void k(DaggerAppCompatActivity daggerAppCompatActivity, String str) {
        TextView textView;
        Drawable background;
        try {
            int c9 = e.c(daggerAppCompatActivity, R.color.toastWarningBgColor);
            int c10 = e.c(daggerAppCompatActivity, R.color.toastWarningTextColor);
            Toast makeText = Toast.makeText(daggerAppCompatActivity, str, 0);
            View view = makeText.getView();
            if (!(view == null || (background = view.getBackground()) == null)) {
                background.setColorFilter(c9, PorterDuff.Mode.SRC_IN);
            }
            if (view != null) {
                textView = (TextView) view.findViewById(16908299);
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setTextColor(c10);
            }
            makeText.show();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static final String l(String str, String str2) {
        k.f(str, "tglAwal");
        k.f(str2, "tglAkhir");
        C0157a a3 = org.joda.time.format.a.a("yyyy-MM-dd");
        DateTime m4 = DateTime.m(str, a3);
        DateTime m9 = DateTime.m(str2, a3);
        if (k.a(m4.g("dd MMM yyyy"), m9.g("dd MMM yyyy"))) {
            return "1";
        }
        Days days = Days.f21392a;
        DurationFieldType durationFieldType = DurationFieldType.f21408g;
        AtomicReference atomicReference = N8.c.f4379a;
        N8.a a7 = m4.a();
        if (a7 == null) {
            a7 = ISOChronology.U();
        }
        return String.valueOf(Math.abs(Days.d(durationFieldType.a(a7).c(m9.b(), m4.b())).c()) + 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        w.C1807a.d(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006e, code lost:
        throw r0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00cf A[Catch:{ Exception -> 0x00d5 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void m(android.content.Context r7, java.lang.String r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.k.f(r7, r0)
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r1 = 1
            r0.inJustDecodeBounds = r1
            android.graphics.BitmapFactory.decodeFile(r8, r0)
            r2 = 2
            int r3 = r0.outHeight     // Catch:{ Exception -> 0x0028 }
            int r4 = r0.outWidth     // Catch:{ Exception -> 0x0028 }
            r5 = 800(0x320, float:1.121E-42)
            if (r3 > r5) goto L_0x001b
            if (r4 <= r5) goto L_0x002c
        L_0x001b:
            int r3 = r3 / r2
            int r4 = r4 / r2
        L_0x001d:
            int r6 = r3 / r1
            if (r6 < r5) goto L_0x002c
            int r6 = r4 / r1
            if (r6 < r5) goto L_0x002c
            int r1 = r1 * 2
            goto L_0x001d
        L_0x0028:
            r3 = move-exception
            r3.printStackTrace()
        L_0x002c:
            r0.inSampleSize = r1
            r1 = 0
            r0.inJustDecodeBounds = r1
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
            r0.inPreferredConfig = r3
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 29
            r5 = 0
            if (r3 < r4) goto L_0x007d
            java.io.File r0 = new java.io.File
            r0.<init>(r8)
            android.net.Uri r8 = android.net.Uri.fromFile(r0)
            java.lang.String r0 = "fromFile(...)"
            kotlin.jvm.internal.k.e(r8, r0)
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch:{ Exception -> 0x006f }
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r7 = r7.openFileDescriptor(r8, r0)     // Catch:{ Exception -> 0x006f }
            if (r7 == 0) goto L_0x0071
            java.io.FileDescriptor r8 = r7.getFileDescriptor()     // Catch:{ all -> 0x0068 }
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeFileDescriptor(r8)     // Catch:{ all -> 0x0068 }
            java.lang.String r0 = "decodeFileDescriptor(...)"
            kotlin.jvm.internal.k.e(r8, r0)     // Catch:{ all -> 0x0068 }
            android.graphics.Bitmap r8 = n(r8)     // Catch:{ all -> 0x0068 }
            goto L_0x0072
        L_0x0068:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x006a }
        L_0x006a:
            r0 = move-exception
            w.C1807a.d(r7, r8)     // Catch:{ Exception -> 0x006f }
            throw r0     // Catch:{ Exception -> 0x006f }
        L_0x006f:
            r7 = move-exception
            goto L_0x0079
        L_0x0071:
            r8 = r5
        L_0x0072:
            w.C1807a.d(r7, r5)     // Catch:{ Exception -> 0x0077 }
            r5 = r8
            goto L_0x008f
        L_0x0077:
            r7 = move-exception
            r5 = r8
        L_0x0079:
            r7.printStackTrace()
            goto L_0x008f
        L_0x007d:
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeFile(r8, r0)     // Catch:{ Exception -> 0x008b }
            java.lang.String r8 = "decodeFile(...)"
            kotlin.jvm.internal.k.e(r7, r8)     // Catch:{ Exception -> 0x008b }
            android.graphics.Bitmap r5 = n(r7)     // Catch:{ Exception -> 0x008b }
            goto L_0x008f
        L_0x008b:
            r7 = move-exception
            r7.printStackTrace()
        L_0x008f:
            r7 = 100
        L_0x0091:
            java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream
            r8.<init>()
            if (r5 == 0) goto L_0x009d
            android.graphics.Bitmap$CompressFormat r0 = android.graphics.Bitmap.CompressFormat.JPEG
            r5.compress(r0, r7, r8)
        L_0x009d:
            byte[] r8 = r8.toByteArray()
            int r0 = r8.length
            int r7 = r7 + -5
            y1.e r3 = U8.a.f5785a
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r3.getClass()
            y1.C1868e.g(r4)
            java.lang.Object[] r3 = new java.lang.Object[r1]
            y1.C1868e.g(r3)
            if (r7 <= 0) goto L_0x00ba
            r3 = 204800(0x32000, float:2.86986E-40)
            if (r0 >= r3) goto L_0x0091
        L_0x00ba:
            if (r9 == 0) goto L_0x00ee
            boolean r0 = d8.l.N(r9)
            if (r0 == 0) goto L_0x00c3
            goto L_0x00ee
        L_0x00c3:
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00d5 }
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x00d5 }
            r3.<init>(r9)     // Catch:{ Exception -> 0x00d5 }
            r0.<init>(r3)     // Catch:{ Exception -> 0x00d5 }
            if (r5 == 0) goto L_0x00d7
            android.graphics.Bitmap$CompressFormat r9 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ Exception -> 0x00d5 }
            r5.compress(r9, r7, r0)     // Catch:{ Exception -> 0x00d5 }
            goto L_0x00d7
        L_0x00d5:
            r7 = move-exception
            goto L_0x00de
        L_0x00d7:
            r0.flush()     // Catch:{ Exception -> 0x00d5 }
            r0.close()     // Catch:{ Exception -> 0x00d5 }
            goto L_0x00ee
        L_0x00de:
            y1.e r9 = U8.a.f5785a
            r7.getLocalizedMessage()
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r9.getClass()
            y1.C1868e.j(r0)
            r7.printStackTrace()
        L_0x00ee:
            y1.e r7 = U8.a.f5785a
            java.lang.Object[] r9 = new java.lang.Object[r1]
            r7.getClass()
            y1.C1868e.g(r9)
            java.lang.String r7 = android.util.Base64.encodeToString(r8, r2)
            java.lang.String r8 = "encodeToString(...)"
            kotlin.jvm.internal.k.e(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: W6.a.m(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public static final Bitmap n(Bitmap bitmap) {
        float width = 900.0f / ((float) bitmap.getWidth());
        float height = 900.0f / ((float) bitmap.getHeight());
        if (width > height) {
            width = height;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i.A(((float) bitmap.getWidth()) * width), i.A(width * ((float) bitmap.getHeight())), true);
        k.e(createScaledBitmap, "createScaledBitmap(...)");
        return createScaledBitmap;
    }

    public static void o(View view, L5.f fVar, int i6) {
        LocalTime localTime;
        boolean z9;
        Spanned spanned;
        Spanned spanned2;
        Context context = view.getContext();
        TextView textView = (TextView) view.findViewById(R.id.tvInfoJadwal);
        LocalTime localTime2 = new LocalTime();
        LocalTime n5 = LocalTime.n(fVar.f3746e);
        String str = fVar.f3750i;
        if (str == null || str.length() == 0) {
            localTime = n5;
        } else {
            localTime = LocalTime.n(str);
        }
        if (localTime2.h(n5) || localTime2.g(localTime)) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (!z9) {
            textView.setText(context.getString(R.string.info_jadwal_text_diabaikan));
        } else {
            int i9 = Build.VERSION.SDK_INT;
            String str2 = fVar.f3746e;
            if (i9 >= 24) {
                if (i6 == 4) {
                    k.c(str2);
                    String l5 = e.l(str2);
                    k.c(str);
                    String l7 = e.l(str);
                    spanned2 = Html.fromHtml("<strong>Saat ini adalah Jam Presensi</strong>. <br />Silakan presensi mulai jam " + l5 + " - " + l7, 0);
                } else {
                    k.c(str2);
                    String l8 = e.l(str2);
                    k.c(str);
                    String l9 = e.l(str);
                    spanned2 = Html.fromHtml("<strong>Saat ini adalah Jam Masuk</strong>. <br />Silakan presensi mulai jam " + l8 + " - " + l9, 0);
                }
                textView.setText(spanned2);
            } else {
                if (i6 == 4) {
                    k.c(str2);
                    String l10 = e.l(str2);
                    k.c(str);
                    String l11 = e.l(str);
                    spanned = Html.fromHtml("<strong>Saat ini adalah Jam Presensi</strong>. <br />Silakan presensi mulai jam " + l10 + " - " + l11);
                } else {
                    k.c(str2);
                    String l12 = e.l(str2);
                    k.c(str);
                    String l13 = e.l(str);
                    spanned = Html.fromHtml("<strong>Saat ini adalah Jam Masuk</strong>. <br />Silakan presensi mulai jam " + l12 + " - " + l13);
                }
                textView.setText(spanned);
            }
        }
        view.setVisibility(0);
    }

    public static void p(LocalTime localTime, LocalTime localTime2, LocalTime localTime3, LocalTime localTime4, LocalTime localTime5, LocalTime localTime6, LocalTime localTime7, L5.f fVar, TextView textView) {
        LocalTime localTime8 = localTime;
        LocalTime localTime9 = localTime3;
        LocalTime localTime10 = localTime4;
        LocalTime localTime11 = localTime5;
        LocalTime localTime12 = localTime7;
        L5.f fVar2 = fVar;
        TextView textView2 = textView;
        Integer num = fVar2.f3740F;
        String str = fVar2.f3761u;
        String str2 = fVar2.f3759s;
        if (num == null || num.intValue() != 3) {
            Integer num2 = fVar2.f3740F;
            String str3 = fVar2.f3762v;
            if (num2 != null && num2.intValue() == 4) {
                if (localTime8.h(localTime11)) {
                    int i6 = Build.VERSION.SDK_INT;
                    String str4 = fVar2.f3760t;
                    if (i6 >= 24) {
                        textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Kembali dari Istirahat</strong> pada pukul " + str4, 0));
                        return;
                    }
                    textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Kembali dari Istirahat</strong> pada pukul " + str4));
                } else if (localTime8.g(localTime11) && localTime8.h(localTime12)) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Kembali dari Istirahat</strong>. <br />Silakan presensi kembali dari istirahat dengan batas akhir " + str3, 0));
                        return;
                    }
                    textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Kembali dari Istirahat</strong>. <br />Silakan presensi kembali dari istirahat dengan batas akhir " + str3));
                }
            } else if (num2 == null || num2.intValue() != 5) {
                boolean h5 = localTime8.h(localTime9);
                String str5 = fVar2.f3747f;
                String str6 = fVar2.f3748g;
                if (h5) {
                    if (str6 == null || str6.length() == 0) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Pulang</strong> pada pukul " + str5, 0));
                            return;
                        }
                        textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Pulang</strong> pada pukul " + str5));
                    } else if (Build.VERSION.SDK_INT >= 24) {
                        textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Istirahat</strong> pada pukul ".concat(str6), 0));
                    } else {
                        textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Istirahat</strong> pada pukul ".concat(str6)));
                    }
                } else if (localTime8.g(localTime9) && localTime8.h(localTime6)) {
                    if (str6 != null && str6.length() != 0) {
                        int i9 = Build.VERSION.SDK_INT;
                        String str7 = fVar2.f3749h;
                        if (i9 >= 24) {
                            textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Istirahat</strong>. <br />Silakan presensi istirahat dengan batas akhir " + str7, 0));
                            return;
                        }
                        textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Istirahat</strong>. <br />Silakan presensi istirahat dengan batas akhir " + str7));
                    } else if (Build.VERSION.SDK_INT >= 24) {
                        textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Pulang</strong> pada pukul " + str5, 0));
                    } else {
                        textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Pulang</strong> pada pukul " + str5));
                    }
                }
            } else if (localTime.h(localTime2)) {
                if (Build.VERSION.SDK_INT >= 24) {
                    textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Istirahat</strong> pada pukul " + str2, 0));
                    return;
                }
                textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Istirahat</strong> pada pukul " + str2));
            } else if (!localTime.g(localTime2) || !localTime8.h(localTime10)) {
                if (localTime8.g(localTime11) && localTime8.h(localTime12)) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Kembali dari Istirahat</strong>. <br />Silakan presensi kembali dari istirahat dengan batas akhir " + str3, 0));
                        return;
                    }
                    textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Kembali dari Istirahat</strong>. <br />Silakan presensi kembali dari istirahat dengan batas akhir " + str3));
                }
            } else if (Build.VERSION.SDK_INT >= 24) {
                textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Istirahat</strong>. <br />Silakan presensi istirahat dengan batas akhir " + str, 0));
            } else {
                textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Istirahat</strong>. <br />Silakan presensi istirahat dengan batas akhir " + str));
            }
        } else if (localTime.h(localTime2)) {
            if (Build.VERSION.SDK_INT >= 24) {
                textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Istirahat</strong> pada pukul " + str2, 0));
                return;
            }
            textView2.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Istirahat</strong> pada pukul " + str2));
        } else if (localTime.g(localTime2) && localTime8.h(localTime10)) {
            if (Build.VERSION.SDK_INT >= 24) {
                textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Istirahat</strong>. <br />Silakan presensi istirahat dengan batas akhir " + str, 0));
                return;
            }
            textView2.setText(Html.fromHtml("Saat ini adalah <strong>Jam Istirahat</strong>. <br />Silakan presensi istirahat dengan batas akhir " + str));
        }
    }

    public static void q(View view, L5.f fVar, int i6) {
        LocalTime localTime;
        LocalTime localTime2;
        LocalTime localTime3;
        LocalTime localTime4;
        LocalTime localTime5;
        LocalTime localTime6;
        LocalTime localTime7;
        LocalTime localTime8;
        LocalTime localTime9;
        LocalTime localTime10;
        LocalTime n5;
        LocalTime localTime11;
        LocalTime localTime12;
        LocalTime localTime13;
        LocalTime localTime14;
        LocalTime localTime15;
        LocalTime localTime16;
        LocalTime localTime17;
        Spanned spanned;
        Spanned spanned2;
        L5.f fVar2 = fVar;
        int i9 = i6;
        Context context = view.getContext();
        TextView textView = (TextView) view.findViewById(R.id.tvInfoJadwal);
        LocalTime localTime18 = new LocalTime();
        LocalTime n9 = LocalTime.n(fVar2.f3746e);
        String str = fVar2.f3747f;
        LocalTime n10 = LocalTime.n(str);
        DateTimeFieldType dateTimeFieldType = DateTimeFieldType.f21380r;
        LocalTime o5 = n9.o((n10.b(dateTimeFieldType) - n9.b(dateTimeFieldType)) / 2);
        String str2 = fVar2.f3750i;
        if (!(str2 == null || str2.length() == 0)) {
            n9 = LocalTime.n(str2);
        }
        String str3 = fVar2.j;
        if (!(str3 == null || str3.length() == 0)) {
            LocalTime.n(str3);
        }
        String str4 = fVar2.f3759s;
        if (str4 == null || l.N(str4)) {
            localTime = null;
        } else {
            localTime = LocalTime.n(str4);
        }
        String str5 = fVar2.f3738D;
        if (str5 != null && !l.N(str5)) {
            LocalTime.n(str5);
        }
        String str6 = fVar2.f3761u;
        if (str6 == null || l.N(str6)) {
            localTime2 = null;
        } else {
            localTime2 = LocalTime.n(str6);
        }
        String str7 = fVar2.f3760t;
        if (str7 == null || l.N(str7)) {
            localTime3 = null;
        } else {
            localTime3 = LocalTime.n(str7);
        }
        String str8 = fVar2.f3739E;
        if (str8 != null && !l.N(str8)) {
            LocalTime.n(str8);
        }
        String str9 = fVar2.f3762v;
        if (str9 == null || l.N(str9)) {
            localTime4 = null;
        } else {
            localTime4 = LocalTime.n(str9);
        }
        String str10 = fVar2.f3748g;
        if (str10 == null || l.N(str10)) {
            localTime5 = o5;
        } else {
            localTime5 = LocalTime.n(str10);
        }
        String str11 = fVar2.f3749h;
        if (str11 != null && !l.N(str11)) {
            o5 = LocalTime.n(str11);
        }
        if (localTime5.g(o5)) {
            localTime6 = localTime5;
        } else {
            localTime6 = o5;
        }
        String str12 = fVar2.f3755o;
        if (str12 == null || str12.length() == 0) {
            localTime7 = null;
        } else {
            localTime7 = LocalTime.n(str12);
        }
        String str13 = fVar2.f3756p;
        if (str13 == null || str13.length() == 0) {
            localTime8 = null;
        } else {
            localTime8 = LocalTime.n(str13);
        }
        String str14 = fVar2.f3757q;
        if (str14 == null || str14.length() == 0) {
            localTime9 = localTime8;
            localTime10 = null;
        } else {
            localTime10 = LocalTime.n(str14);
            localTime9 = localTime8;
        }
        String str15 = fVar2.f3758r;
        if (str15 == null || str15.length() == 0) {
            n5 = LocalTime.n(str2);
        } else {
            n5 = LocalTime.n(str15);
        }
        LocalTime localTime19 = n5;
        if (localTime18.h(n9)) {
            int i10 = Build.VERSION.SDK_INT;
            String str16 = fVar2.f3746e;
            LocalTime localTime20 = localTime7;
            if (i10 >= 24) {
                if (i9 == 4) {
                    spanned2 = Html.fromHtml("Saat ini adalah <strong>Jam Presensi</strong>. <br />Silakan presensi masuk sebelum pukul " + str16, 0);
                } else {
                    spanned2 = Html.fromHtml("Saat ini adalah <strong>Jam Masuk</strong>. <br />Silakan presensi masuk sebelum pukul " + str16, 0);
                }
                textView.setText(spanned2);
            } else {
                if (i9 == 4) {
                    spanned = Html.fromHtml("Saat ini adalah <strong>Jam Presensi</strong>. <br />Silakan presensi masuk sebelum pukul " + str16);
                } else {
                    spanned = Html.fromHtml("Saat ini adalah <strong>Jam Masuk</strong>. <br />Silakan presensi masuk sebelum pukul " + str16);
                }
                textView.setText(spanned);
            }
            localTime16 = localTime19;
            localTime17 = localTime20;
            localTime11 = localTime5;
            localTime12 = localTime;
            localTime15 = localTime10;
            LocalTime localTime21 = localTime9;
            localTime13 = localTime2;
            localTime14 = localTime21;
        } else {
            LocalTime localTime22 = localTime7;
            if (!localTime18.g(n9) || !localTime18.h(localTime10)) {
                localTime16 = localTime19;
                localTime17 = localTime22;
                localTime11 = localTime5;
                localTime12 = localTime;
                localTime15 = localTime10;
                LocalTime localTime23 = localTime9;
                localTime13 = localTime2;
                localTime14 = localTime23;
                if (!localTime18.g(localTime15) || !localTime18.h(n10)) {
                    if (localTime18.g(n10)) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            textView.setText(Html.fromHtml("Saat ini adalah <strong>Jam Pulang</strong>. <br />Silakan presensi pulang", 0));
                        } else {
                            textView.setText(Html.fromHtml("Saat ini adalah <strong>Jam Pulang</strong>. <br />Silakan presensi pulang"));
                        }
                    }
                } else if (Build.VERSION.SDK_INT >= 24) {
                    textView.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Pulang</strong> pada pukul " + str, 0));
                } else {
                    textView.setText(Html.fromHtml("Anda akan memasuki <strong>Jam Pulang</strong> pada pukul " + str));
                }
            } else {
                k.c(textView);
                LocalTime localTime24 = localTime9;
                localTime16 = localTime19;
                localTime13 = localTime2;
                localTime17 = localTime22;
                localTime14 = localTime24;
                localTime12 = localTime;
                localTime15 = localTime10;
                localTime11 = localTime5;
                p(localTime18, localTime, localTime5, localTime2, localTime3, localTime6, localTime4, fVar, textView);
            }
        }
        if (localTime17 == null || localTime14 == null || localTime15 == null) {
            if (localTime17 != null && localTime14 == null && localTime15 == null && (localTime18.h(localTime17) || localTime18.g(localTime16))) {
                textView.setText(context.getString(R.string.info_jadwal_text_diabaikan));
                p(localTime18, localTime12, localTime11, localTime13, localTime3, localTime6, localTime4, fVar, textView);
            }
        } else if ((localTime18.h(localTime17) || localTime18.g(localTime14)) && (localTime18.h(localTime15) || localTime18.g(localTime16))) {
            textView.setText(context.getString(R.string.info_jadwal_text_diabaikan));
            p(localTime18, localTime12, localTime11, localTime13, localTime3, localTime6, localTime4, fVar, textView);
        }
        if (localTime18.h(localTime16)) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public static void r(TextView textView, MStatusDaftarCuti mStatusDaftarCuti) {
        k.f(textView, "view");
        Context context = textView.getContext();
        Integer kStatus = mStatusDaftarCuti.getKStatus();
        if (kStatus != null && kStatus.intValue() == 3) {
            textView.setText(context.getString(R.string.cuti_chip_menunggu));
            textView.setTextColor(e.c(textView.getContext(), R.color.colorOrangeText));
            textView.setBackground(e.e(textView.getContext(), R.drawable.bg_orange_light_rounded_fill));
        } else if (kStatus != null && kStatus.intValue() == 4) {
            textView.setText(context.getString(R.string.cuti_chip_menunggu));
            textView.setTextColor(e.c(textView.getContext(), R.color.colorOrangeText));
            textView.setBackground(e.e(textView.getContext(), R.drawable.bg_orange_light_rounded_fill));
        } else if (kStatus != null && kStatus.intValue() == 5) {
            textView.setText(context.getString(R.string.cuti_chip_disetujui));
            textView.setTextColor(e.c(textView.getContext(), R.color.colorGreen));
            textView.setBackground(e.e(textView.getContext(), R.drawable.bg_green_light_rounded_fill));
        } else if (kStatus != null && kStatus.intValue() == 6) {
            textView.setText(context.getString(R.string.cuti_chip_ditolak));
            textView.setTextColor(e.c(textView.getContext(), R.color.colorRed));
            textView.setBackground(e.e(textView.getContext(), R.drawable.bg_red_light_rounded_fill));
        } else if (kStatus != null && kStatus.intValue() == 8) {
            textView.setText(context.getString(R.string.cuti_chip_dibatalkan));
            textView.setTextColor(e.c(textView.getContext(), R.color.colorRed));
            textView.setBackground(e.e(textView.getContext(), R.drawable.bg_red_light_rounded_fill));
        }
    }

    public static void s(Context context, C1842a aVar) {
        k.f(context, "ctx");
        try {
            ((AppCompatActivity) context).getWindow().clearFlags(16);
            C1690F n5 = ((AppCompatActivity) context).n();
            n5.getClass();
            aVar.e0(new C1693a(n5), aVar.getClass().getSimpleName());
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static void t(LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2) {
        k.f(linearLayoutCompat, "linearLayout");
        k.f(linearLayoutCompat2, "before");
        linearLayoutCompat.setVisibility(0);
        linearLayoutCompat.setAlpha(0.0f);
        linearLayoutCompat.setScaleX(0.0f);
        linearLayoutCompat.setScaleY(0.0f);
        linearLayoutCompat.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null);
        if (linearLayoutCompat.getVisibility() == 8 || linearLayoutCompat.getVisibility() == 4) {
            linearLayoutCompat.setVisibility(0);
            linearLayoutCompat2.setVisibility(8);
        }
    }

    public static final void u(Activity activity, Dialog dialog, boolean z9) {
        k.f(activity, "context");
        k.f(dialog, "dialog");
        dialog.show();
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new g(z9, dialog), 1000);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
