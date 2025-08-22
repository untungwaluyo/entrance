package F3;

import D8.b;
import I8.l;
import J3.k;
import K1.a;
import L8.g;
import Q2.c;
import S0.d;
import T0.h;
import V2.n;
import W1.i;
import W1.m;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import b3.C0399x;
import b3.H;
import com.google.android.gms.internal.measurement.C0526b3;
import com.google.android.gms.internal.measurement.C0576l3;
import com.google.android.gms.internal.measurement.C0581m3;
import com.google.android.gms.internal.measurement.C0586n3;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.O3;
import com.google.android.gms.internal.measurement.Z2;
import com.google.android.material.tabs.TabLayout;
import d8.C0857a;
import h3.C1041a;
import java.io.PrintStream;
import java.util.List;
import java.util.logging.Level;
import r8.C1681c;
import s0.C1690F;
import y3.D;

public class e implements a, g, c, d, W1.g, m, C0399x {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ e f1182b = new e(21);

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ e f1183c = new e(22);

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ e f1184d = new e(23);

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ e f1185e = new e(24);

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ e f1186f = new e(25);

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ e f1187g = new e(26);

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ e f1188h = new e(27);

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ e f1189i = new e(28);
    public static final /* synthetic */ e j = new e(29);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1190a;

    public /* synthetic */ e(int i6) {
        this.f1190a = i6;
    }

    public static final String l(l lVar, l[] lVarArr, int i6) {
        int i9;
        boolean z9;
        byte b9;
        int i10;
        l lVar2 = lVar;
        l[] lVarArr2 = lVarArr;
        int i11 = -1;
        l lVar3 = b.f675b;
        int d9 = lVar.d();
        int i12 = 0;
        while (i12 < d9) {
            int i13 = (i12 + d9) / 2;
            while (i13 > i11 && lVar2.i(i13) != 10) {
                i13 += i11;
            }
            int i14 = i13 + 1;
            int i15 = 1;
            while (true) {
                i9 = i14 + i15;
                if (lVar2.i(i9) == 10) {
                    break;
                }
                i15++;
            }
            int i16 = i9 - i14;
            int i17 = i6;
            boolean z10 = false;
            int i18 = 0;
            int i19 = 0;
            while (true) {
                if (z10) {
                    b9 = 46;
                    z9 = false;
                } else {
                    byte i20 = lVarArr2[i17].i(i18);
                    byte[] bArr = C1681c.f22883a;
                    byte b10 = i20 & 255;
                    z9 = z10;
                    b9 = b10;
                }
                byte i21 = lVar2.i(i14 + i19);
                byte[] bArr2 = C1681c.f22883a;
                i10 = b9 - (i21 & 255);
                if (i10 != 0) {
                    break;
                }
                i19++;
                i18++;
                if (i19 == i16) {
                    break;
                } else if (lVarArr2[i17].d() != i18) {
                    z10 = z9;
                } else if (i17 == lVarArr2.length - 1) {
                    break;
                } else {
                    i17++;
                    z10 = true;
                    i18 = -1;
                }
            }
            if (i10 >= 0) {
                if (i10 <= 0) {
                    int i22 = i16 - i19;
                    int d10 = lVarArr2[i17].d() - i18;
                    int length = lVarArr2.length;
                    for (int i23 = i17 + 1; i23 < length; i23++) {
                        d10 += lVarArr2[i23].d();
                    }
                    if (d10 >= i22) {
                        if (d10 <= i22) {
                            return lVar2.o(i14, i16 + i14).n(C0857a.f15772a);
                        }
                    }
                }
                i12 = i9 + 1;
                i11 = -1;
            }
            d9 = i13;
            i11 = -1;
        }
        return null;
    }

    public static RectF m(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.f14142D || !(view instanceof k)) {
            return new RectF((float) view.getLeft(), (float) view.getTop(), (float) view.getRight(), (float) view.getBottom());
        }
        k kVar = (k) view;
        int contentWidth = kVar.getContentWidth();
        int contentHeight = kVar.getContentHeight();
        int e9 = (int) D.e(kVar.getContext(), 24);
        if (contentWidth < e9) {
            contentWidth = e9;
        }
        int right = (kVar.getRight() + kVar.getLeft()) / 2;
        int bottom = (kVar.getBottom() + kVar.getTop()) / 2;
        int i6 = contentWidth / 2;
        return new RectF((float) (right - i6), (float) (bottom - (contentHeight / 2)), (float) (i6 + right), (float) ((right / 2) + bottom));
    }

    public static final boolean s() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    public Object a() {
        switch (this.f1190a) {
            case 21:
                C0581m3 m3Var = (C0581m3) C0576l3.f13581b.f13582a.f5284a;
                return new Boolean(((Boolean) C0586n3.f13594a.b()).booleanValue());
            case 22:
                List list = H.f8148a;
                M3.f13292b.get();
                Boolean bool = (Boolean) O3.f13308c.b();
                bool.getClass();
                return bool;
            case 23:
                List list2 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13458e.b();
            case 24:
                List list3 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13468k0.b()).longValue());
            case 25:
                List list4 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13473n.b();
            case 26:
                List list5 = H.f8148a;
                Z2.f13404b.get();
                Long l5 = (Long) C0526b3.f13425A.b();
                l5.getClass();
                return l5;
            case 27:
                List list6 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13435K.b()).longValue());
            case 28:
                List list7 = H.f8148a;
                Z2.f13404b.get();
                Long l7 = (Long) C0526b3.f13441R.b();
                l7.getClass();
                return l7;
            default:
                List list8 = H.f8148a;
                Z2.f13404b.get();
                Long l8 = (Long) C0526b3.f13460f0.b();
                l8.getClass();
                return l8;
        }
    }

    public void c(Level level, String str) {
        PrintStream printStream = System.out;
        printStream.println("[" + level + "] " + str);
    }

    public void d(i iVar) {
        iVar.c();
    }

    public L1.g e(Context context, String str, Q2.b bVar) {
        L1.g gVar = new L1.g();
        gVar.f3700a = bVar.g(context, str);
        int i6 = 1;
        int l5 = bVar.l(context, true, str);
        gVar.f3701b = l5;
        int i9 = gVar.f3700a;
        if (i9 == 0) {
            i9 = 0;
            if (l5 == 0) {
                i6 = 0;
                gVar.f3702c = i6;
                return gVar;
            }
        }
        if (i9 >= l5) {
            i6 = -1;
        }
        gVar.f3702c = i6;
        return gVar;
    }

    public Bitmap f(int i6, int i9, Bitmap.Config config) {
        return Bitmap.createBitmap(i6, i9, config);
    }

    public Bitmap g(int i6, int i9, Bitmap.Config config) {
        return Bitmap.createBitmap(i6, i9, config);
    }

    public void h(Bitmap bitmap) {
        bitmap.recycle();
    }

    public S0.e j(S0.c cVar) {
        return new h((Context) cVar.f5260c, (String) cVar.f5261d, (S0.b) cVar.f5262e, cVar.f5258a, cVar.f5259b);
    }

    public float n(float f9, float f10) {
        return 1.0f;
    }

    public void o(float f9, float f10, float f11, C1.b bVar) {
        bVar.d(f9, 0.0f);
    }

    public void p(TabLayout tabLayout, View view, View view2, float f9, Drawable drawable) {
        RectF m4 = m(tabLayout, view);
        RectF m9 = m(tabLayout, view2);
        drawable.setBounds(C1041a.c(f9, (int) m4.left, (int) m9.left), drawable.getBounds().top, C1041a.c(f9, (int) m4.right, (int) m9.right), drawable.getBounds().bottom);
    }

    public void q(Level level, String str, Throwable th) {
        PrintStream printStream = System.out;
        printStream.println("[" + level + "] " + str);
        th.printStackTrace(printStream);
    }

    public e(n nVar, C1690F f9) {
        this.f1190a = 16;
    }

    public e(View view) {
        this.f1190a = 14;
    }

    public void k() {
    }

    public void b(i iVar) {
    }

    public void i(int i6) {
    }
}
