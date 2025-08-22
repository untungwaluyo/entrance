package z4;

import H1.f;
import I8.l;
import I8.y;
import L1.g;
import L7.h;
import Q1.F;
import Q1.G;
import Q2.c;
import V.C0208s;
import W1.m;
import X0.z;
import Y2.b;
import android.content.Context;
import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.view.View;
import b3.C0399x;
import b3.H;
import com.google.android.gms.internal.measurement.C0526b3;
import com.google.android.gms.internal.measurement.C0546f3;
import com.google.android.gms.internal.measurement.C0551g3;
import com.google.android.gms.internal.measurement.C0556h3;
import com.google.android.gms.internal.measurement.S3;
import com.google.android.gms.internal.measurement.T3;
import com.google.android.gms.internal.measurement.U3;
import com.google.android.gms.internal.measurement.Z2;
import e2.C0863a;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.jvm.internal.k;

public class d implements f, C0863a, h, G, c, C0208s, H2.h, m, C0399x {

    /* renamed from: b  reason: collision with root package name */
    public static boolean f24681b = true;

    /* renamed from: c  reason: collision with root package name */
    public static Method f24682c = null;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f24683d = false;

    /* renamed from: e  reason: collision with root package name */
    public static Field f24684e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f24685f = false;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f24686g = true;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f24687h = true;

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ d f24688i = new d(20);
    public static final /* synthetic */ d j = new d(21);

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ d f24689k = new d(22);

    /* renamed from: l  reason: collision with root package name */
    public static final /* synthetic */ d f24690l = new d(23);

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ d f24691m = new d(24);

    /* renamed from: n  reason: collision with root package name */
    public static final /* synthetic */ d f24692n = new d(25);

    /* renamed from: o  reason: collision with root package name */
    public static final /* synthetic */ d f24693o = new d(26);

    /* renamed from: p  reason: collision with root package name */
    public static final /* synthetic */ d f24694p = new d(27);

    /* renamed from: q  reason: collision with root package name */
    public static final /* synthetic */ d f24695q = new d(28);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24696a;

    public /* synthetic */ d(int i6) {
        this.f24696a = i6;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [I8.i, java.lang.Object] */
    public static y g(String str, boolean z9) {
        k.f(str, "<this>");
        l lVar = J8.c.f3225a;
        ? obj = new Object();
        obj.L0(str);
        return J8.c.d(obj, z9);
    }

    public static y h(File file) {
        String str = y.f2924b;
        String file2 = file.toString();
        k.e(file2, "toString(...)");
        return g(file2, false);
    }

    public Object a() {
        switch (this.f24696a) {
            case 20:
                C0551g3 g3Var = (C0551g3) C0546f3.f13538b.f13539a.f5284a;
                return new Boolean(((Boolean) C0556h3.f13553b.b()).booleanValue());
            case 21:
                List list = H.f8148a;
                Z2.f13404b.get();
                Long l5 = (Long) C0526b3.f13452b.b();
                l5.getClass();
                return l5;
            case 22:
                List list2 = H.f8148a;
                T3 t32 = (T3) S3.f13342b.f13343a.f5284a;
                Boolean bool = (Boolean) U3.f13357a.b();
                bool.getClass();
                return bool;
            case 23:
                List list3 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13476o0.b()).longValue());
            case 24:
                List list4 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13488u0.b();
            case 25:
                List list5 = H.f8148a;
                Z2.f13404b.get();
                Long l7 = (Long) C0526b3.f13443T.b();
                l7.getClass();
                return l7;
            case 26:
                List list6 = H.f8148a;
                Z2.f13404b.get();
                Long l8 = (Long) C0526b3.f13436L.b();
                l8.getClass();
                return l8;
            case 27:
                List list7 = H.f8148a;
                Z2.f13404b.get();
                Long l9 = (Long) C0526b3.f13442S.b();
                l9.getClass();
                return l9;
            default:
                List list8 = H.f8148a;
                Z2.f13404b.get();
                Long l10 = (Long) C0526b3.f13459f.b();
                l10.getClass();
                return l10;
        }
    }

    public /* synthetic */ void c(b bVar) {
        bVar.getClass();
    }

    public Object create() {
        switch (this.f24696a) {
            case 6:
                return new J1.y();
            default:
                try {
                    return new L1.h(MessageDigest.getInstance("SHA-256"));
                } catch (NoSuchAlgorithmException e9) {
                    throw new RuntimeException(e9);
                }
        }
    }

    public g e(Context context, String str, Q2.b bVar) {
        g gVar = new g();
        int g5 = bVar.g(context, str);
        gVar.f3700a = g5;
        if (g5 != 0) {
            gVar.f3702c = -1;
        } else {
            int l5 = bVar.l(context, true, str);
            gVar.f3701b = l5;
            if (l5 != 0) {
                gVar.f3702c = 1;
            }
        }
        return gVar;
    }

    public float i(View view) {
        if (f24681b) {
            try {
                return X0.y.a(view);
            } catch (NoSuchMethodError unused) {
                f24681b = false;
            }
        }
        return view.getAlpha();
    }

    public void j(View view, int i6, int i9, int i10, int i11) {
        if (!f24683d) {
            Class<View> cls = View.class;
            try {
                Class cls2 = Integer.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("setFrame", new Class[]{cls2, cls2, cls2, cls2});
                f24682c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f24683d = true;
        }
        Method method = f24682c;
        if (method != null) {
            try {
                method.invoke(view, new Object[]{Integer.valueOf(i6), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11)});
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e9) {
                throw new RuntimeException(e9.getCause());
            }
        }
    }

    public void k(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new F((ByteBuffer) obj));
    }

    public void l(View view, float f9) {
        if (f24681b) {
            try {
                X0.y.b(view, f9);
                return;
            } catch (NoSuchMethodError unused) {
                f24681b = false;
            }
        }
        view.setAlpha(f9);
    }

    public void m(View view, int i6) {
        if (!f24685f) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f24684e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f24685f = true;
        }
        Field field = f24684e;
        if (field != null) {
            try {
                f24684e.setInt(view, i6 | (field.getInt(view) & -13));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void n(View view, Matrix matrix) {
        if (f24686g) {
            try {
                z.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f24686g = false;
            }
        }
    }

    public void o(MediaExtractor mediaExtractor, Object obj) {
        mediaExtractor.setDataSource(new F((ByteBuffer) obj));
    }

    public void p(View view, Matrix matrix) {
        if (f24687h) {
            try {
                z.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f24687h = false;
            }
        }
    }

    public void f(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    public void b(int i6, int i9, boolean z9, int i10) {
    }

    public void d(int i6, int i9, int i10, int i11) {
    }
}
