package androidx.datastore.preferences.protobuf;

import B8.g;
import F3.f;
import I4.C0093g;
import I7.n;
import I7.o;
import I7.u;
import K4.a;
import L7.j;
import S0.b;
import a8.C0272b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.hardware.Camera;
import android.os.Build;
import android.os.Process;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.C0322v;
import b3.C0334A;
import b4.C0405a;
import b4.C0406b;
import b4.h;
import c1.K;
import com.bumptech.glide.d;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import d8.l;
import d8.m;
import f8.C0958n;
import f8.C0960p;
import f8.C0966w;
import h7.C1062c;
import io.sentry.hints.i;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringWriter;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
import k4.u0;
import kotlin.jvm.internal.k;
import l1.C1393f;
import n7.C1467a;
import o7.C1510b;
import o7.e;
import p.C1518c0;
import q7.c;
import q8.C1654t;
import q8.C1656v;
import s7.C1731i;
import u3.C1760a;
import u3.C1761b;
import v3.C1797a;

public final class i0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7452a;

    public /* synthetic */ i0(int i6) {
        this.f7452a = i6;
    }

    public static int A(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 == 1) {
            return 2;
        }
        if (i6 == 2) {
            return 3;
        }
        if (i6 == 3) {
            return 4;
        }
        if (i6 != 4) {
            return 0;
        }
        return 5;
    }

    public static final void a(Context context, CircularProgressButton circularProgressButton) {
        k.f(context, "<this>");
        if (context instanceof C0322v) {
            ((C0322v) context).h().a(circularProgressButton);
        } else if (context instanceof ContextThemeWrapper) {
            Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
            k.e(baseContext, "this.baseContext");
            a(baseContext, circularProgressButton);
        }
    }

    public static C0406b b(String str, String str2) {
        a aVar = new a(str, str2);
        C0405a b9 = C0406b.b(a.class);
        b9.f8846e = 1;
        b9.f8847f = new C0.a(aVar, 12);
        return b9.b();
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v2, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v3, types: [B8.g, java.lang.Object] */
    public static g c(int i6) {
        if (i6 == 0) {
            return new Object();
        }
        if (i6 != 1) {
            return new Object();
        }
        return new Object();
    }

    public static Drawable d(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        boolean z9;
        if (Build.VERSION.SDK_INT < 23) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (drawable == null) {
            return null;
        }
        if (colorStateList != null) {
            Drawable mutate = d.H(drawable).mutate();
            if (mode == null) {
                return mutate;
            }
            mutate.setTintMode(mode);
            return mutate;
        } else if (!z9) {
            return drawable;
        } else {
            drawable.mutate();
            return drawable;
        }
    }

    public static final boolean f(String str, String str2) {
        k.f(str, "current");
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i6 = 0;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                if (i6 < str.length()) {
                    char charAt = str.charAt(i6);
                    int i11 = i10 + 1;
                    if (i10 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt != '(') {
                        if (charAt == ')' && i9 - 1 == 0 && i10 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i9++;
                    }
                    i6++;
                    i10 = i11;
                } else if (i9 == 0) {
                    String substring = str.substring(1, str.length() - 1);
                    k.e(substring, "substring(...)");
                    return k.a(l.e0(substring).toString(), str2);
                }
            }
        }
        return false;
    }

    public static final String h(Collection collection) {
        k.f(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return m.s(n.b0(collection, ",\n", "\n", "\n", (V7.l) null, 56)) + "},";
    }

    public static C0406b i(String str, C4.g gVar) {
        C0405a b9 = C0406b.b(a.class);
        b9.f8846e = 1;
        b9.a(h.b(Context.class));
        b9.f8847f = new C0093g((Object) str, (Object) gVar, 2);
        return b9.b();
    }

    public static ColorStateList j(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !C1518c0.d(drawable)) {
            return null;
        }
        return C1518c0.c(drawable).getColorStateList();
    }

    public static final int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num;
        int i6;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Integer num2 = null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            num = Integer.valueOf(marginLayoutParams.topMargin);
        } else {
            num = null;
        }
        int i9 = 0;
        if (num != null) {
            i6 = num.intValue();
        } else {
            i6 = 0;
        }
        if (marginLayoutParams != null) {
            num2 = Integer.valueOf(marginLayoutParams.bottomMargin);
        }
        if (num2 != null) {
            i9 = num2.intValue();
        }
        return i6 + i9;
    }

    public static final YearMonth l(LocalDate localDate) {
        k.f(localDate, "<this>");
        YearMonth n5 = YearMonth.of(localDate.getYear(), localDate.getMonth());
        k.e(n5, "of(year, month)");
        return n5;
    }

    public static boolean m(Context context) {
        u0.y(context, "The application context is required.");
        if (context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0) {
            return true;
        }
        return false;
    }

    public static View n(LinearLayout linearLayout, int i6) {
        View inflate = LayoutInflater.from(linearLayout.getContext()).inflate(i6, linearLayout, false);
        k.e(inflate, "from(context).inflate(la…tRes, this, attachToRoot)");
        return inflate;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void o(android.content.Context r4) {
        /*
            android.content.SharedPreferences r0 = O2.a.f(r4)
            java.lang.String r1 = "proxy_notification_initialized"
            r2 = 0
            boolean r0 = r0.getBoolean(r1, r2)
            if (r0 == 0) goto L_0x000e
            return
        L_0x000e:
            java.lang.String r0 = "firebase_messaging_notification_delegation_enabled"
            android.content.Context r1 = r4.getApplicationContext()     // Catch:{ NameNotFoundException -> 0x0037 }
            android.content.pm.PackageManager r2 = r1.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0037 }
            if (r2 == 0) goto L_0x0037
            java.lang.String r1 = r1.getPackageName()     // Catch:{ NameNotFoundException -> 0x0037 }
            r3 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r1 = r2.getApplicationInfo(r1, r3)     // Catch:{ NameNotFoundException -> 0x0037 }
            if (r1 == 0) goto L_0x0037
            android.os.Bundle r2 = r1.metaData     // Catch:{ NameNotFoundException -> 0x0037 }
            if (r2 == 0) goto L_0x0037
            boolean r2 = r2.containsKey(r0)     // Catch:{ NameNotFoundException -> 0x0037 }
            if (r2 == 0) goto L_0x0037
            android.os.Bundle r1 = r1.metaData     // Catch:{ NameNotFoundException -> 0x0037 }
            boolean r0 = r1.getBoolean(r0)     // Catch:{ NameNotFoundException -> 0x0037 }
            goto L_0x0038
        L_0x0037:
            r0 = 1
        L_0x0038:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r1 < r2) goto L_0x004c
            f3.j r1 = new f3.j
            r1.<init>()
            I4.t r2 = new I4.t
            r2.<init>(r4, r0, r1)
            r2.run()
            goto L_0x0050
        L_0x004c:
            r4 = 0
            a.C0252a.q(r4)
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.i0.o(android.content.Context):void");
    }

    public static String p(C1656v vVar) {
        k.f(vVar, "url");
        I8.l lVar = I8.l.f2894d;
        return i.u(vVar.f22631i).c("MD5").e();
    }

    public static final GradientDrawable q(Drawable drawable) {
        GradientDrawable gradientDrawable;
        k.f(drawable, "drawable");
        if (drawable instanceof GradientDrawable) {
            return (GradientDrawable) drawable;
        }
        if (drawable instanceof ColorDrawable) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(((ColorDrawable) drawable).getColor());
            return gradientDrawable2;
        } else if (drawable instanceof InsetDrawable) {
            Drawable drawable2 = ((InsetDrawable) drawable).getDrawable();
            if (drawable2 != null) {
                if (drawable2 instanceof RippleDrawable) {
                    Drawable drawable3 = ((RippleDrawable) drawable2).getDrawable(0);
                    k.e(drawable3, "innerDrawable.getDrawable(0)");
                    gradientDrawable = q(drawable3);
                } else {
                    gradientDrawable = q(drawable2);
                }
                if (gradientDrawable != null) {
                    return gradientDrawable;
                }
            }
            throw new RuntimeException("Error reading background... Use a shape or a color in xml!");
        } else if (drawable instanceof StateListDrawable) {
            StateListDrawable stateListDrawable = (StateListDrawable) drawable;
            if (stateListDrawable.getCurrent() instanceof GradientDrawable) {
                Drawable current = stateListDrawable.getCurrent();
                k.d(current, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                return (GradientDrawable) current;
            }
            throw new RuntimeException("Error reading background... Use a shape or a color in xml!");
        } else if (drawable instanceof LayerDrawable) {
            Drawable drawable4 = ((LayerDrawable) drawable).getDrawable(0);
            k.e(drawable4, "drawable.getDrawable(0)");
            return q(drawable4);
        } else {
            throw new RuntimeException("Error reading background... Use a shape or a color in xml!");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002b, code lost:
        if (r11 == 0) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002e, code lost:
        v7.C1806a.a(16);
        r0 = java.lang.Integer.toString(r9, 16);
        kotlin.jvm.internal.k.e(r0, "toString(...)");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0047, code lost:
        throw new java.lang.NumberFormatException("Expected a digit or '-' but was 0x".concat(r0));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int r(I8.B r12) {
        /*
            java.lang.String r0 = "expected an int but was \""
            r1 = 1
            r12.n0(r1)     // Catch:{ NumberFormatException -> 0x0068 }
            r3 = 0
            r5 = r3
        L_0x000a:
            long r7 = r5 + r1
            boolean r9 = r12.L(r7)     // Catch:{ NumberFormatException -> 0x0068 }
            I8.i r10 = r12.f2851b     // Catch:{ NumberFormatException -> 0x0068 }
            if (r9 == 0) goto L_0x0048
            byte r9 = r10.t(r5)     // Catch:{ NumberFormatException -> 0x0068 }
            r11 = 48
            if (r9 < r11) goto L_0x0020
            r11 = 57
            if (r9 <= r11) goto L_0x0029
        L_0x0020:
            int r11 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r11 != 0) goto L_0x002b
            r5 = 45
            if (r9 == r5) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r5 = r7
            goto L_0x000a
        L_0x002b:
            if (r11 == 0) goto L_0x002e
            goto L_0x0048
        L_0x002e:
            java.lang.NumberFormatException r12 = new java.lang.NumberFormatException     // Catch:{ NumberFormatException -> 0x0068 }
            r0 = 16
            v7.C1806a.a(r0)     // Catch:{ NumberFormatException -> 0x0068 }
            java.lang.String r0 = java.lang.Integer.toString(r9, r0)     // Catch:{ NumberFormatException -> 0x0068 }
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.k.e(r0, r1)     // Catch:{ NumberFormatException -> 0x0068 }
            java.lang.String r1 = "Expected a digit or '-' but was 0x"
            java.lang.String r0 = r1.concat(r0)     // Catch:{ NumberFormatException -> 0x0068 }
            r12.<init>(r0)     // Catch:{ NumberFormatException -> 0x0068 }
            throw r12     // Catch:{ NumberFormatException -> 0x0068 }
        L_0x0048:
            long r1 = r10.u0()     // Catch:{ NumberFormatException -> 0x0068 }
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r12 = r12.y(r5)     // Catch:{ NumberFormatException -> 0x0068 }
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x006a
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x006a
            int r3 = r12.length()     // Catch:{ NumberFormatException -> 0x0068 }
            if (r3 > 0) goto L_0x006a
            int r12 = (int) r1     // Catch:{ NumberFormatException -> 0x0068 }
            return r12
        L_0x0068:
            r12 = move-exception
            goto L_0x0084
        L_0x006a:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ NumberFormatException -> 0x0068 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0068 }
            r4.<init>(r0)     // Catch:{ NumberFormatException -> 0x0068 }
            r4.append(r1)     // Catch:{ NumberFormatException -> 0x0068 }
            r4.append(r12)     // Catch:{ NumberFormatException -> 0x0068 }
            r12 = 34
            r4.append(r12)     // Catch:{ NumberFormatException -> 0x0068 }
            java.lang.String r12 = r4.toString()     // Catch:{ NumberFormatException -> 0x0068 }
            r3.<init>(r12)     // Catch:{ NumberFormatException -> 0x0068 }
            throw r3     // Catch:{ NumberFormatException -> 0x0068 }
        L_0x0084:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r12 = r12.getMessage()
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.i0.r(I8.B):int");
    }

    public static final String s(BufferedReader bufferedReader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = bufferedReader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = bufferedReader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        k.e(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    public static void t(ViewGroup viewGroup, float f9) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof F3.g) {
            ((F3.g) background).k(f9);
        }
    }

    public static void u(Outline outline, Path path) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            C1761b.a(outline, path);
        } else if (i6 >= 29) {
            try {
                C1760a.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            C1760a.a(outline, path);
        }
    }

    public static void v(View view, F3.g gVar) {
        C1797a aVar = gVar.f1209a.f1192b;
        if (aVar != null && aVar.f23673a) {
            float f9 = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                f9 += ViewCompat.n((View) parent);
            }
            f fVar = gVar.f1209a;
            if (fVar.f1201l != f9) {
                fVar.f1201l = f9;
                gVar.r();
            }
        }
    }

    public static void w(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof F3.g) {
            v(viewGroup, (F3.g) background);
        }
    }

    public static void x(Drawable drawable, int i6) {
        boolean z9;
        if (i6 != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (Build.VERSION.SDK_INT == 21) {
            if (z9) {
                drawable.setColorFilter(i6, PorterDuff.Mode.SRC_IN);
            } else {
                drawable.setColorFilter((ColorFilter) null);
            }
        } else if (z9) {
            drawable.setTint(i6);
        } else {
            drawable.setTintList((ColorStateList) null);
        }
    }

    /* JADX WARNING: type inference failed for: r1v7, types: [q4.b, java.lang.Object] */
    public static final void y(e eVar, q7.e eVar2) {
        Object obj;
        Object obj2;
        k.g(eVar, "receiver$0");
        eVar.f21351e.getClass();
        C0334A.h();
        ArrayList arrayList = eVar.f21347a;
        V7.l lVar = eVar.f21348b;
        k.g(arrayList, "availableCameras");
        k.g(lVar, "lensPositionSelector");
        ArrayList arrayList2 = new ArrayList(o.L(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C1510b) it.next()).f21339k.f17139b);
        }
        C1062c cVar = (C1062c) lVar.invoke(n.s0(arrayList2));
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (((C1510b) obj).f21339k.f17139b.equals(cVar)) {
                break;
            }
        }
        C1510b bVar = (C1510b) obj;
        if (bVar != null) {
            eVar.f21349c.R(bVar);
        } else {
            C0958n nVar = eVar.f21349c;
            C1467a aVar = new C1467a((RuntimeException) null, "Device has no camera for the desired lens position(s).");
            nVar.getClass();
            nVar.R(new C0960p(aVar, false));
        }
        C1510b c9 = eVar.c();
        c9.j.getClass();
        C0334A.h();
        C1062c cVar2 = c9.f21339k.f17139b;
        Iterator it3 = C1393f.x(0, Camera.getNumberOfCameras()).iterator();
        while (true) {
            C0272b bVar2 = (C0272b) it3;
            if (!bVar2.f6753c) {
                obj2 = null;
                break;
            }
            obj2 = bVar2.next();
            if (cVar2.equals(d.i(((Number) obj2).intValue()).f17139b)) {
                break;
            }
        }
        Integer num = (Integer) obj2;
        if (num != null) {
            int intValue = num.intValue();
            try {
                Camera open = Camera.open(intValue);
                k.b(open, "Camera.open(cameraId)");
                c9.f21334e = open;
                c9.f21330a.R(K.k(open));
                Camera camera = c9.f21334e;
                if (camera != null) {
                    k.g(camera, "camera");
                    ? obj3 = new Object();
                    obj3.f22364d = camera;
                    obj3.f22361a = new LinkedHashSet();
                    obj3.f22363c = c.f22372c;
                    c9.f21332c = obj3;
                    Object unused = C0966w.u(j.f3822a, new A7.a(eVar, c9, (L7.d) null));
                    c9.a(eVar2.f22376b);
                    c9.j.getClass();
                    C0334A.h();
                    Camera camera2 = c9.f21334e;
                    if (camera2 != null) {
                        b bVar3 = c9.f21338i;
                        if (bVar3 != null) {
                            Camera.Parameters parameters = camera2.getParameters();
                            k.b(parameters, "parameters");
                            Camera.Size previewSize = parameters.getPreviewSize();
                            int i6 = previewSize.width;
                            int i9 = previewSize.height;
                            C1731i iVar = new C1731i(i6, i9);
                            if (!(bVar3 instanceof q7.d)) {
                                if (bVar3 instanceof q7.b) {
                                    iVar = new C1731i(i9, i6);
                                } else {
                                    throw new RuntimeException();
                                }
                            }
                            C0334A.g("Preview resolution is: " + iVar);
                            s7.j jVar = eVar.f21353g;
                            F7.a aVar2 = eVar.f21354h;
                            aVar2.setScaleType(jVar);
                            aVar2.setPreviewResolution(iVar);
                            try {
                                c9.b(aVar2.getPreview());
                                c9.c();
                            } catch (IOException e9) {
                                C0334A.g("Can't start preview because of the exception: " + e9);
                            }
                        } else {
                            k.m("previewOrientation");
                            throw null;
                        }
                    } else {
                        k.m("camera");
                        throw null;
                    }
                } else {
                    k.m("camera");
                    throw null;
                }
            } catch (RuntimeException e10) {
                throw new C1467a(e10, "Failed to open camera with lens position: " + cVar2 + " and id: " + intValue);
            }
        } else {
            throw new C1467a((RuntimeException) null, "Device has no camera for the desired lens position(s).");
        }
    }

    public static Set z(C1654t tVar) {
        int size = tVar.size();
        TreeSet treeSet = null;
        for (int i6 = 0; i6 < size; i6++) {
            if ("Vary".equalsIgnoreCase(tVar.b(i6))) {
                String f9 = tVar.f(i6);
                if (treeSet == null) {
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    k.e(comparator, "CASE_INSENSITIVE_ORDER");
                    treeSet = new TreeSet(comparator);
                }
                for (String e0 : l.Y(f9, new char[]{','})) {
                    treeSet.add(l.e0(e0).toString());
                }
            }
        }
        if (treeSet == null) {
            return u.f2838a;
        }
        return treeSet;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0054  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String e(byte[] r18, int r19, int r20) {
        /*
            r17 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = r17
            int r8 = r7.f7452a
            switch(r8) {
                case 0: goto L_0x0037;
                default: goto L_0x0011;
            }
        L_0x0011:
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = androidx.datastore.preferences.protobuf.C0298w.f7495a
            r3.<init>(r0, r1, r2, r4)
            r5 = 65533(0xfffd, float:9.1831E-41)
            int r5 = r3.indexOf(r5)
            if (r5 >= 0) goto L_0x0022
            goto L_0x0031
        L_0x0022:
            byte[] r4 = r3.getBytes(r4)
            int r2 = r2 + r1
            byte[] r0 = java.util.Arrays.copyOfRange(r0, r1, r2)
            boolean r0 = java.util.Arrays.equals(r4, r0)
            if (r0 == 0) goto L_0x0032
        L_0x0031:
            return r3
        L_0x0032:
            androidx.datastore.preferences.protobuf.y r0 = androidx.datastore.preferences.protobuf.C0300y.a()
            throw r0
        L_0x0037:
            r8 = r1 | r2
            int r9 = r0.length
            int r9 = r9 - r1
            int r9 = r9 - r2
            r8 = r8 | r9
            if (r8 < 0) goto L_0x0144
            int r8 = r1 + r2
            char[] r2 = new char[r2]
            r9 = 0
        L_0x0044:
            if (r1 >= r8) goto L_0x0052
            byte r10 = r0[r1]
            if (r10 < 0) goto L_0x0052
            int r1 = r1 + r6
            int r11 = r9 + 1
            char r10 = (char) r10
            r2[r9] = r10
            r9 = r11
            goto L_0x0044
        L_0x0052:
            if (r1 >= r8) goto L_0x013e
            int r10 = r1 + 1
            byte r11 = r0[r1]
            if (r11 < 0) goto L_0x0070
            int r1 = r9 + 1
            char r11 = (char) r11
            r2[r9] = r11
        L_0x005f:
            if (r10 >= r8) goto L_0x006d
            byte r9 = r0[r10]
            if (r9 < 0) goto L_0x006d
            int r10 = r10 + r6
            int r11 = r1 + 1
            char r9 = (char) r9
            r2[r1] = r9
            r1 = r11
            goto L_0x005f
        L_0x006d:
            r9 = r1
            r1 = r10
            goto L_0x0052
        L_0x0070:
            r12 = -32
            if (r11 >= r12) goto L_0x009b
            if (r10 >= r8) goto L_0x0096
            int r1 = r1 + r5
            byte r10 = r0[r10]
            int r12 = r9 + 1
            r13 = -62
            if (r11 < r13) goto L_0x0091
            boolean r13 = B8.g.l(r10)
            if (r13 != 0) goto L_0x0091
            r11 = r11 & 31
            int r11 = r11 << 6
            r10 = r10 & 63
            r10 = r10 | r11
            char r10 = (char) r10
            r2[r9] = r10
            r9 = r12
            goto L_0x0052
        L_0x0091:
            androidx.datastore.preferences.protobuf.y r0 = androidx.datastore.preferences.protobuf.C0300y.a()
            throw r0
        L_0x0096:
            androidx.datastore.preferences.protobuf.y r0 = androidx.datastore.preferences.protobuf.C0300y.a()
            throw r0
        L_0x009b:
            r13 = -16
            if (r11 >= r13) goto L_0x00e0
            int r13 = r8 + -1
            if (r10 >= r13) goto L_0x00db
            int r13 = r1 + 2
            byte r10 = r0[r10]
            int r1 = r1 + r4
            byte r13 = r0[r13]
            int r14 = r9 + 1
            boolean r15 = B8.g.l(r10)
            if (r15 != 0) goto L_0x00d6
            r15 = -96
            if (r11 != r12) goto L_0x00b8
            if (r10 < r15) goto L_0x00d6
        L_0x00b8:
            r12 = -19
            if (r11 != r12) goto L_0x00be
            if (r10 >= r15) goto L_0x00d6
        L_0x00be:
            boolean r12 = B8.g.l(r13)
            if (r12 != 0) goto L_0x00d6
            r11 = r11 & 15
            int r11 = r11 << 12
            r10 = r10 & 63
            int r10 = r10 << 6
            r10 = r10 | r11
            r11 = r13 & 63
            r10 = r10 | r11
            char r10 = (char) r10
            r2[r9] = r10
            r9 = r14
            goto L_0x0052
        L_0x00d6:
            androidx.datastore.preferences.protobuf.y r0 = androidx.datastore.preferences.protobuf.C0300y.a()
            throw r0
        L_0x00db:
            androidx.datastore.preferences.protobuf.y r0 = androidx.datastore.preferences.protobuf.C0300y.a()
            throw r0
        L_0x00e0:
            int r12 = r8 + -2
            if (r10 >= r12) goto L_0x0139
            int r12 = r1 + 2
            byte r10 = r0[r10]
            int r13 = r1 + 3
            byte r12 = r0[r12]
            int r1 = r1 + 4
            byte r13 = r0[r13]
            int r14 = r9 + 1
            boolean r15 = B8.g.l(r10)
            if (r15 != 0) goto L_0x0134
            int r15 = r11 << 28
            int r16 = r10 + 112
            int r16 = r16 + r15
            int r15 = r16 >> 30
            if (r15 != 0) goto L_0x0134
            boolean r15 = B8.g.l(r12)
            if (r15 != 0) goto L_0x0134
            boolean r15 = B8.g.l(r13)
            if (r15 != 0) goto L_0x0134
            r11 = r11 & 7
            int r11 = r11 << 18
            r10 = r10 & 63
            int r10 = r10 << 12
            r10 = r10 | r11
            r11 = r12 & 63
            int r11 = r11 << 6
            r10 = r10 | r11
            r11 = r13 & 63
            r10 = r10 | r11
            int r11 = r10 >>> 10
            r12 = 55232(0xd7c0, float:7.7397E-41)
            int r11 = r11 + r12
            char r11 = (char) r11
            r2[r9] = r11
            r10 = r10 & 1023(0x3ff, float:1.434E-42)
            r11 = 56320(0xdc00, float:7.8921E-41)
            int r10 = r10 + r11
            char r10 = (char) r10
            r2[r14] = r10
            int r9 = r9 + r5
            goto L_0x0052
        L_0x0134:
            androidx.datastore.preferences.protobuf.y r0 = androidx.datastore.preferences.protobuf.C0300y.a()
            throw r0
        L_0x0139:
            androidx.datastore.preferences.protobuf.y r0 = androidx.datastore.preferences.protobuf.C0300y.a()
            throw r0
        L_0x013e:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2, r3, r9)
            return r0
        L_0x0144:
            java.lang.ArrayIndexOutOfBoundsException r8 = new java.lang.ArrayIndexOutOfBoundsException
            int r0 = r0.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r19)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r20)
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r3] = r0
            r4[r6] = r1
            r4[r5] = r2
            java.lang.String r0 = "buffer length=%d, index=%d, size=%d"
            java.lang.String r0 = java.lang.String.format(r0, r4)
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.i0.e(byte[], int, int):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003b A[LOOP:1: B:14:0x003b->B:38:0x00f6, LOOP_START, PHI: r2 r5 r10 r11 r12 
      PHI: (r2v10 int) = (r2v9 int), (r2v12 int) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r5v19 long) = (r5v18 long), (r5v20 long) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v15 java.lang.String) = (r10v14 java.lang.String), (r10v16 java.lang.String) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v2 java.lang.String) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r12v3 long) = (r12v2 long), (r12v4 long) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int g(java.lang.String r24, byte[] r25, int r26, int r27) {
        /*
            r23 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r23
            r4 = r27
            int r5 = r3.f7452a
            switch(r5) {
                case 0: goto L_0x0160;
                default: goto L_0x000f;
            }
        L_0x000f:
            long r5 = (long) r2
            long r7 = (long) r4
            long r7 = r7 + r5
            int r9 = r24.length()
            java.lang.String r10 = " at index "
            java.lang.String r11 = "Failed writing "
            if (r9 > r4) goto L_0x013e
            int r12 = r1.length
            int r12 = r12 - r4
            if (r12 < r2) goto L_0x013e
            r2 = 0
        L_0x0021:
            r12 = 1
            r4 = 128(0x80, float:1.794E-43)
            if (r2 >= r9) goto L_0x0036
            char r14 = r0.charAt(r2)
            if (r14 >= r4) goto L_0x0036
            long r12 = r12 + r5
            byte r4 = (byte) r14
            androidx.datastore.preferences.protobuf.h0.j(r1, r5, r4)
            int r2 = r2 + 1
            r5 = r12
            goto L_0x0021
        L_0x0036:
            if (r2 != r9) goto L_0x003b
        L_0x0038:
            int r0 = (int) r5
            goto L_0x013d
        L_0x003b:
            if (r2 >= r9) goto L_0x0038
            char r14 = r0.charAt(r2)
            if (r14 >= r4) goto L_0x0053
            int r15 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r15 >= 0) goto L_0x0053
            long r15 = r5 + r12
            byte r14 = (byte) r14
            androidx.datastore.preferences.protobuf.h0.j(r1, r5, r14)
            r18 = r11
            r5 = r15
            r15 = r10
            goto L_0x00f6
        L_0x0053:
            r15 = 2048(0x800, float:2.87E-42)
            r16 = 2
            if (r14 >= r15) goto L_0x0077
            long r18 = r7 - r16
            int r15 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r15 > 0) goto L_0x0077
            r15 = r10
            r18 = r11
            long r10 = r5 + r12
            int r12 = r14 >>> 6
            r12 = r12 | 960(0x3c0, float:1.345E-42)
            byte r12 = (byte) r12
            androidx.datastore.preferences.protobuf.h0.j(r1, r5, r12)
            long r5 = r5 + r16
            r12 = r14 & 63
            r12 = r12 | r4
            byte r12 = (byte) r12
            androidx.datastore.preferences.protobuf.h0.j(r1, r10, r12)
            goto L_0x00f6
        L_0x0077:
            r15 = r10
            r18 = r11
            r10 = 57343(0xdfff, float:8.0355E-41)
            r11 = 55296(0xd800, float:7.7486E-41)
            r12 = 3
            if (r14 < r11) goto L_0x0086
            if (r10 >= r14) goto L_0x00ae
        L_0x0086:
            long r19 = r7 - r12
            int r21 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r21 > 0) goto L_0x00ae
            r19 = 1
            long r10 = r5 + r19
            int r12 = r14 >>> 12
            r12 = r12 | 480(0x1e0, float:6.73E-43)
            byte r12 = (byte) r12
            androidx.datastore.preferences.protobuf.h0.j(r1, r5, r12)
            long r12 = r5 + r16
            int r16 = r14 >>> 6
            r3 = r16 & 63
            r3 = r3 | r4
            byte r3 = (byte) r3
            androidx.datastore.preferences.protobuf.h0.j(r1, r10, r3)
            r10 = 3
            long r5 = r5 + r10
            r3 = r14 & 63
            r3 = r3 | r4
            byte r3 = (byte) r3
            androidx.datastore.preferences.protobuf.h0.j(r1, r12, r3)
            goto L_0x00f6
        L_0x00ae:
            r12 = 4
            long r21 = r7 - r12
            int r3 = (r5 > r21 ? 1 : (r5 == r21 ? 0 : -1))
            if (r3 > 0) goto L_0x010a
            int r3 = r2 + 1
            if (r3 == r9) goto L_0x0102
            char r2 = r0.charAt(r3)
            boolean r10 = java.lang.Character.isSurrogatePair(r14, r2)
            if (r10 == 0) goto L_0x0101
            int r2 = java.lang.Character.toCodePoint(r14, r2)
            r10 = 1
            long r12 = r5 + r10
            int r14 = r2 >>> 18
            r14 = r14 | 240(0xf0, float:3.36E-43)
            byte r14 = (byte) r14
            androidx.datastore.preferences.protobuf.h0.j(r1, r5, r14)
            long r10 = r5 + r16
            int r14 = r2 >>> 12
            r14 = r14 & 63
            r14 = r14 | r4
            byte r14 = (byte) r14
            androidx.datastore.preferences.protobuf.h0.j(r1, r12, r14)
            r12 = 3
            long r12 = r12 + r5
            int r14 = r2 >>> 6
            r14 = r14 & 63
            r14 = r14 | r4
            byte r14 = (byte) r14
            androidx.datastore.preferences.protobuf.h0.j(r1, r10, r14)
            r10 = 4
            long r5 = r5 + r10
            r2 = r2 & 63
            r2 = r2 | r4
            byte r2 = (byte) r2
            androidx.datastore.preferences.protobuf.h0.j(r1, r12, r2)
            r2 = r3
        L_0x00f6:
            int r2 = r2 + 1
            r3 = r23
            r10 = r15
            r11 = r18
            r12 = 1
            goto L_0x003b
        L_0x0101:
            r2 = r3
        L_0x0102:
            androidx.datastore.preferences.protobuf.j0 r0 = new androidx.datastore.preferences.protobuf.j0
            int r2 = r2 + -1
            r0.<init>(r2, r9)
            throw r0
        L_0x010a:
            if (r11 > r14) goto L_0x0122
            if (r14 > r10) goto L_0x0122
            int r1 = r2 + 1
            if (r1 == r9) goto L_0x011c
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isSurrogatePair(r14, r0)
            if (r0 != 0) goto L_0x0122
        L_0x011c:
            androidx.datastore.preferences.protobuf.j0 r0 = new androidx.datastore.preferences.protobuf.j0
            r0.<init>(r2, r9)
            throw r0
        L_0x0122:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r3 = r18
            r1.<init>(r3)
            r1.append(r14)
            r7 = r15
            r1.append(r7)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x013d:
            return r0
        L_0x013e:
            r7 = r10
            r3 = r11
            java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            int r9 = r9 + -1
            char r0 = r0.charAt(r9)
            r5.append(r0)
            r5.append(r7)
            int r0 = r2 + r4
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r1.<init>(r0)
            throw r1
        L_0x0160:
            int r3 = r24.length()
            int r4 = r4 + r2
            r5 = 0
        L_0x0166:
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r3) goto L_0x017a
            int r7 = r5 + r2
            if (r7 >= r4) goto L_0x017a
            char r8 = r0.charAt(r5)
            if (r8 >= r6) goto L_0x017a
            byte r6 = (byte) r8
            r1[r7] = r6
            int r5 = r5 + 1
            goto L_0x0166
        L_0x017a:
            if (r5 != r3) goto L_0x0180
            int r0 = r2 + r3
            goto L_0x025d
        L_0x0180:
            int r2 = r2 + r5
        L_0x0181:
            if (r5 >= r3) goto L_0x025c
            char r7 = r0.charAt(r5)
            if (r7 >= r6) goto L_0x0193
            if (r2 >= r4) goto L_0x0193
            int r8 = r2 + 1
            byte r7 = (byte) r7
            r1[r2] = r7
            r2 = r8
            goto L_0x0217
        L_0x0193:
            r8 = 2048(0x800, float:2.87E-42)
            if (r7 >= r8) goto L_0x01ad
            int r8 = r4 + -2
            if (r2 > r8) goto L_0x01ad
            int r8 = r2 + 1
            int r9 = r7 >>> 6
            r9 = r9 | 960(0x3c0, float:1.345E-42)
            byte r9 = (byte) r9
            r1[r2] = r9
            int r2 = r2 + 2
            r7 = r7 & 63
            r7 = r7 | r6
            byte r7 = (byte) r7
            r1[r8] = r7
            goto L_0x0217
        L_0x01ad:
            r8 = 57343(0xdfff, float:8.0355E-41)
            r9 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r9) goto L_0x01b7
            if (r8 >= r7) goto L_0x01d7
        L_0x01b7:
            int r10 = r4 + -3
            if (r2 > r10) goto L_0x01d7
            int r8 = r2 + 1
            int r9 = r7 >>> 12
            r9 = r9 | 480(0x1e0, float:6.73E-43)
            byte r9 = (byte) r9
            r1[r2] = r9
            int r9 = r2 + 2
            int r10 = r7 >>> 6
            r10 = r10 & 63
            r10 = r10 | r6
            byte r10 = (byte) r10
            r1[r8] = r10
            int r2 = r2 + 3
            r7 = r7 & 63
            r7 = r7 | r6
            byte r7 = (byte) r7
            r1[r9] = r7
            goto L_0x0217
        L_0x01d7:
            int r10 = r4 + -4
            if (r2 > r10) goto L_0x0224
            int r8 = r5 + 1
            int r9 = r24.length()
            if (r8 == r9) goto L_0x021c
            char r5 = r0.charAt(r8)
            boolean r9 = java.lang.Character.isSurrogatePair(r7, r5)
            if (r9 == 0) goto L_0x021b
            int r5 = java.lang.Character.toCodePoint(r7, r5)
            int r7 = r2 + 1
            int r9 = r5 >>> 18
            r9 = r9 | 240(0xf0, float:3.36E-43)
            byte r9 = (byte) r9
            r1[r2] = r9
            int r9 = r2 + 2
            int r10 = r5 >>> 12
            r10 = r10 & 63
            r10 = r10 | r6
            byte r10 = (byte) r10
            r1[r7] = r10
            int r7 = r2 + 3
            int r10 = r5 >>> 6
            r10 = r10 & 63
            r10 = r10 | r6
            byte r10 = (byte) r10
            r1[r9] = r10
            int r2 = r2 + 4
            r5 = r5 & 63
            r5 = r5 | r6
            byte r5 = (byte) r5
            r1[r7] = r5
            r5 = r8
        L_0x0217:
            int r5 = r5 + 1
            goto L_0x0181
        L_0x021b:
            r5 = r8
        L_0x021c:
            androidx.datastore.preferences.protobuf.j0 r0 = new androidx.datastore.preferences.protobuf.j0
            int r5 = r5 + -1
            r0.<init>(r5, r3)
            throw r0
        L_0x0224:
            if (r9 > r7) goto L_0x0240
            if (r7 > r8) goto L_0x0240
            int r1 = r5 + 1
            int r4 = r24.length()
            if (r1 == r4) goto L_0x023a
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isSurrogatePair(r7, r0)
            if (r0 != 0) goto L_0x0240
        L_0x023a:
            androidx.datastore.preferences.protobuf.j0 r0 = new androidx.datastore.preferences.protobuf.j0
            r0.<init>(r5, r3)
            throw r0
        L_0x0240:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed writing "
            r1.<init>(r3)
            r1.append(r7)
            java.lang.String r3 = " at index "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x025c:
            r0 = r2
        L_0x025d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.i0.g(java.lang.String, byte[], int, int):int");
    }
}
