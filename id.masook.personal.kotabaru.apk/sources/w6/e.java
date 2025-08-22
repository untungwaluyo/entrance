package W6;

import A1.c;
import N1.h;
import Q1.z;
import Q8.C0157a;
import S7.g;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.b;
import com.bumptech.glide.m;
import d2.f;
import d8.l;
import d8.s;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import org.joda.time.DateTime;
import org.joda.time.format.a;
import q8.C1618B;
import q8.C1619C;
import q8.C1621E;
import q8.C1640f;
import u8.o;
import y1.C1868e;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static C1619C f6270a;

    public static String a(String str, String str2, boolean z9, boolean z10) {
        String str3;
        String str4 = "";
        if (str == null || l.N(str)) {
            return str4;
        }
        DateTime m4 = DateTime.m(str, a.a(str2));
        if (z10) {
            Locale locale = new Locale("id");
            C0157a a3 = a.a("E");
            Locale locale2 = a3.f4894c;
            if (locale != locale2 && !locale.equals(locale2)) {
                a3 = new C0157a(a3.f4892a, a3.f4893b, locale, a3.f4895d, a3.f4896e, a3.f4897f);
            }
            str4 = j.f(a3.c(m4), ", ");
        }
        String g5 = m4.g("dd");
        if (z9) {
            str3 = a.f6249b[m4.f() - 1];
        } else {
            str3 = a.f6248a[m4.f() - 1];
        }
        String g9 = m4.g("yyyy");
        return str4 + g5 + " " + str3 + " " + g9;
    }

    public static /* synthetic */ String b(int i6, String str, String str2) {
        boolean z9;
        if ((i6 & 4) != 0) {
            z9 = false;
        } else {
            z9 = true;
        }
        return a(str, str2, z9, false);
    }

    public static long c(String str) {
        k.f(str, "dateTimeString");
        DateTime m4 = DateTime.m(j.g(new DateTime().g("yyyy-MM-dd"), " ", str), a.a("yyyy-MM-dd HH:mm:ss"));
        return m4.n(m4.a().y().i(5, m4.b())).b();
    }

    public static Date d(String str, String str2) {
        String str3;
        if (str == null || l.N(str)) {
            return new Date();
        }
        if (str.length() > 10) {
            str3 = "yyyy-MM-dd HH:mm:ss";
        } else {
            str3 = "HH:mm:ss";
        }
        if (k.a(str2, "Asia/Makassar")) {
            DateTime m4 = DateTime.m(str, a.a(str3));
            return new Date(m4.n(m4.a().s().a(1, m4.b())).b());
        } else if (!k.a(str2, "Asia/Jayapura")) {
            return new Date(DateTime.m(str, a.a(str3)).b());
        } else {
            DateTime m9 = DateTime.m(str, a.a(str3));
            return new Date(m9.n(m9.a().s().a(2, m9.b())).b());
        }
    }

    public static String f(String str, String str2) {
        k.f(str, "dateTimeString");
        DateTime m4 = DateTime.m(str, a.a(str2));
        String g5 = m4.g("dd");
        String str3 = new String[]{"Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember"}[m4.f() - 1];
        String g9 = m4.g("yyyy");
        String str4 = new String[]{"Senin", "Selasa", "Rabu", "Kamis", "Jum'at", "Sabtu", "Minggu"}[m4.e() - 1];
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        sb.append(", ");
        sb.append(g5);
        sb.append(" ");
        sb.append(str3);
        return c.n(sb, " ", g9);
    }

    public static String g(DateTime dateTime) {
        k.f(dateTime, "dateTime");
        String g5 = dateTime.g("dd");
        String str = new String[]{"Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember"}[dateTime.f() - 1];
        String g9 = dateTime.g("yyyy");
        String str2 = new String[]{"Senin", "Selasa", "Rabu", "Kamis", "Jum'at", "Sabtu", "Minggu"}[dateTime.e() - 1];
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(", ");
        sb.append(g5);
        sb.append(" ");
        sb.append(str);
        return c.n(sb, " ", g9);
    }

    public static final void h(TextView textView, String str) {
        k.f(textView, "view");
        k.f(str, "dateTimeString");
        try {
            DateTime m4 = DateTime.m(str, a.a("yyyy-MM-dd HH:mm:ss"));
            String g5 = m4.g("dd");
            String str2 = new String[]{"Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember"}[m4.f() - 1];
            String g9 = m4.g("yyyy");
            String str3 = new String[]{"Senin", "Selasa", "Rabu", "Kamis", "Jum'at", "Sabtu", "Minggu"}[m4.e() - 1];
            textView.setText(str3 + ", " + g5 + " " + str2 + " " + g9);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static String i(String str) {
        k.f(str, "dateTimeString");
        try {
            String g5 = DateTime.m(str, a.a("yyyy-MM-dd HH:mm:ss")).g("yyyy-MM-dd HH:mm:ss");
            k.c(g5);
            String substring = g5.substring(11, 16);
            k.e(substring, "substring(...)");
            return substring;
        } catch (Exception e9) {
            e9.printStackTrace();
            return "";
        }
    }

    public static String j(DateTime dateTime) {
        k.f(dateTime, "dateTime");
        try {
            String g5 = dateTime.g("yyyy-MM-dd HH:mm:ss");
            k.c(g5);
            String substring = g5.substring(11, 16);
            k.e(substring, "substring(...)");
            return substring;
        } catch (Exception e9) {
            e9.printStackTrace();
            return "";
        }
    }

    public static final void k(TextView textView, String str) {
        k.f(textView, "view");
        k.f(str, "dateTimeString");
        try {
            String g5 = DateTime.m(str, a.a("yyyy-MM-dd HH:mm:ss")).g("yyyy-MM-dd HH:mm:ss");
            TimeZone timeZone = TimeZone.getDefault();
            boolean a3 = k.a(timeZone.getID(), "Asia/Jakarta");
            boolean a7 = k.a(timeZone.getID(), "Asia/Makassar");
            boolean a9 = k.a(timeZone.getID(), "Asia/Jayapura");
            U8.a.f5785a.getClass();
            C1868e[] eVarArr = U8.a.f5786b;
            int length = eVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                C1868e eVar = eVarArr[i6];
                i6++;
                ((ThreadLocal) eVar.f24377b).set("status zona");
            }
            C1868e.j(new Object[0]);
            if (a3) {
                k.c(g5);
                String substring = g5.substring(11, 16);
                k.e(substring, "substring(...)");
                textView.setText(substring + " WIB");
            }
            if (a7) {
                k.c(g5);
                String substring2 = g5.substring(11, 16);
                k.e(substring2, "substring(...)");
                textView.setText(substring2 + " WITA");
            }
            if (a9) {
                k.c(g5);
                String substring3 = g5.substring(11, 16);
                k.e(substring3, "substring(...)");
                textView.setText(substring3 + " WIT");
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static String l(String str) {
        k.f(str, "dateTimeString");
        try {
            String g5 = DateTime.m(str, a.a("HH:mm:ss")).g("yyyy-MM-dd HH:mm:ss");
            k.c(g5);
            String substring = g5.substring(11, 16);
            k.e(substring, "substring(...)");
            return substring;
        } catch (Exception e9) {
            e9.printStackTrace();
            return "";
        }
    }

    /* JADX WARNING: type inference failed for: r5v3, types: [Z1.e, java.lang.Object, a2.c] */
    public static Bitmap m(Context context, User user) {
        k.f(user, "user");
        String fileFoto = user.getFileFoto();
        m d9 = b.d(context);
        d9.getClass();
        Context context2 = d9.f9300b;
        com.bumptech.glide.k kVar = (com.bumptech.glide.k) ((com.bumptech.glide.k) new com.bumptech.glide.k(d9.f9299a, d9, Bitmap.class, context2).a(m.f9298k).E(fileFoto).l(R.drawable.ic_account_default_grey)).g();
        kVar.getClass();
        ? obj = new Object();
        kVar.C(obj, obj, kVar, f.f15661b);
        Object obj2 = obj.get();
        k.e(obj2, "get(...)");
        return (Bitmap) obj2;
    }

    public static final void n(ImageView imageView, String str) {
        k.f(imageView, "view");
        try {
            U8.a.f5785a.getClass();
            C1868e.g(new Object[0]);
            m d9 = b.d(imageView.getContext());
            d9.getClass();
            ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) new com.bumptech.glide.k(d9.f9299a, d9, Drawable.class, d9.f9300b).E(str).a(Z1.f.y()).e(J1.m.f3035b)).q(true)).f()).l(R.drawable.ic_account_default_grey)).D(imageView);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static final void o(ImageView imageView, String str) {
        String str2;
        k.f(imageView, "view");
        if (str != null) {
            try {
                str2 = str.substring(l.P(6, str, "."));
                k.e(str2, "substring(...)");
            } catch (Exception e9) {
                e9.printStackTrace();
                return;
            }
        } else {
            str2 = null;
        }
        if (s.w(str2, ".svg", true)) {
            Context context = imageView.getContext();
            k.e(context, "getContext(...)");
            String valueOf = String.valueOf(str);
            if (f6270a == null) {
                C1618B b9 = new C1618B();
                File cacheDir = context.getCacheDir();
                k.e(cacheDir, "getCacheDir(...)");
                b9.f22400l = new C1640f(cacheDir);
                f6270a = new C1619C(b9);
            }
            D8.a aVar = new D8.a(15);
            aVar.A(valueOf);
            C1621E e10 = new C1621E(aVar);
            C1619C c9 = f6270a;
            if (c9 != null) {
                new o(c9, e10).c(new B1.j((Object) imageView, (int) R.mipmap.ic_launcher));
                return;
            }
            return;
        }
        h hVar = new h(String.valueOf(str), new N1.l(new N1.j().f4224a));
        m d9 = b.d(imageView.getContext());
        d9.getClass();
        ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) new com.bumptech.glide.k(d9.f9299a, d9, Drawable.class, d9.f9300b).E(hVar).f()).e(J1.m.f3035b)).l(R.mipmap.ic_launcher)).D(imageView);
    }

    public static final void p(ImageView imageView, String str) {
        k.f(imageView, "view");
        try {
            U8.a.f5785a.getClass();
            C1868e.g(new Object[0]);
            m d9 = b.d(imageView.getContext());
            d9.getClass();
            ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) new com.bumptech.glide.k(d9.f9299a, d9, Drawable.class, d9.f9300b).E(str).s(new z(), true)).e(J1.m.f3035b)).q(true)).f()).l(R.drawable.ic_avatar_default)).D(imageView);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static String q(Context context, Bitmap bitmap, User user) {
        k.f(user, "user");
        File createTempFile = File.createTempFile("MasookUserAvatar", ".jpg", context.getExternalFilesDir(Environment.DIRECTORY_PICTURES));
        FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        fileOutputStream.flush();
        fileOutputStream.close();
        String absolutePath = createTempFile.getAbsolutePath();
        k.c(absolutePath);
        String str = File.separator;
        k.e(str, "separator");
        String substring = absolutePath.substring(0, l.P(6, absolutePath, str));
        k.e(substring, "substring(...)");
        String str2 = substring + "/masook_" + user.getUserId() + "_user_avatar.jpg";
        String path = createTempFile.getPath();
        k.e(path, "getPath(...)");
        a.m(context, path, str2);
        S7.e eVar = new S7.e(new g(createTempFile, S7.h.f5391b, 0));
        while (true) {
            boolean z9 = true;
            while (true) {
                if (!eVar.hasNext()) {
                    return str2;
                }
                File file = (File) eVar.next();
                if (file.delete() || !file.exists()) {
                    if (z9) {
                    }
                }
                z9 = false;
            }
        }
    }

    public static String r(DateTime dateTime) {
        String g5 = dateTime.g("dd");
        String str = new String[]{"Jan", "Feb", "Mar", "Apr", "Mei", "Jun", "Jul", "Agu", "Sep", "Okt", "Nov", "Des"}[dateTime.f() - 1];
        String g9 = dateTime.g("yyyy");
        return g5 + " " + str + " " + g9;
    }
}
