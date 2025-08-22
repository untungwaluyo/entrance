package com.bumptech.glide;

import A1.c;
import H7.g;
import I8.A;
import I8.B;
import I8.C0103c;
import I8.C0104d;
import I8.F;
import I8.G;
import I8.I;
import J8.e;
import K.a;
import L7.i;
import N.f;
import U.b;
import V7.p;
import a.C0252a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.hardware.Camera;
import android.os.Build;
import android.widget.PopupWindow;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.material.datepicker.C;
import d8.C0857a;
import f8.C0965v;
import g6.V;
import h7.C1060a;
import h7.C1061b;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Socket;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import k4.u0;
import kotlin.jvm.internal.k;
import p.C1552u;
import q8.C1659y;
import v7.C1806a;
import w.C1807a;
import y.C1852d;
import y.C1855g;
import y.C1856h;
import y.C1860l;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static Method f9224a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f9225b;

    /* renamed from: c  reason: collision with root package name */
    public static Method f9226c;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f9227d;

    /* renamed from: e  reason: collision with root package name */
    public static Method f9228e;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f9229f;

    /* renamed from: g  reason: collision with root package name */
    public static Field f9230g;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f9231h;

    public static boolean A(Drawable drawable, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.m(drawable, i6);
        }
        if (!f9225b) {
            Class<Drawable> cls = Drawable.class;
            try {
                Method declaredMethod = cls.getDeclaredMethod("setLayoutDirection", new Class[]{Integer.TYPE});
                f9224a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f9225b = true;
        }
        Method method = f9224a;
        if (method != null) {
            try {
                method.invoke(drawable, new Object[]{Integer.valueOf(i6)});
                return true;
            } catch (Exception unused2) {
                f9224a = null;
            }
        }
        return false;
    }

    public static void B(C1552u uVar, boolean z9) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.n(uVar, z9);
            return;
        }
        if (!f9231h) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f9230g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f9231h = true;
        }
        Field field = f9230g;
        if (field != null) {
            try {
                field.set(uVar, Boolean.valueOf(z9));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public static void C(PopupWindow popupWindow, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.o(popupWindow, i6);
            return;
        }
        if (!f9229f) {
            Class<PopupWindow> cls = PopupWindow.class;
            try {
                Method declaredMethod = cls.getDeclaredMethod("setWindowLayoutType", new Class[]{Integer.TYPE});
                f9228e = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f9229f = true;
        }
        Method method = f9228e;
        if (method != null) {
            try {
                method.invoke(popupWindow, new Object[]{Integer.valueOf(i6)});
            } catch (Exception unused2) {
            }
        }
    }

    public static final C0103c D(Socket socket) {
        e eVar = new e(socket);
        OutputStream outputStream = socket.getOutputStream();
        k.e(outputStream, "getOutputStream(...)");
        return new C0103c(eVar, new C0103c(outputStream, (I) eVar));
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [I8.I, java.lang.Object] */
    public static final C0104d E(InputStream inputStream) {
        k.f(inputStream, "<this>");
        return new C0104d(inputStream, (I) new Object());
    }

    public static final C0104d F(Socket socket) {
        e eVar = new e(socket);
        InputStream inputStream = socket.getInputStream();
        k.e(inputStream, "getInputStream(...)");
        return new C0104d(eVar, new C0104d(inputStream, (I) eVar));
    }

    public static final String G(int i6, long j) {
        if (j >= 0) {
            C1806a.a(i6);
            String l5 = Long.toString(j, i6);
            k.e(l5, "toString(...)");
            return l5;
        }
        long j5 = (long) i6;
        long j9 = ((j >>> 1) / j5) << 1;
        long j10 = j - (j9 * j5);
        if (j10 >= j5) {
            j10 -= j5;
            j9++;
        }
        C1806a.a(i6);
        String l7 = Long.toString(j9, i6);
        k.e(l7, "toString(...)");
        C1806a.a(i6);
        String l8 = Long.toString(j10, i6);
        k.e(l8, "toString(...)");
        return l7.concat(l8);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [N.f, android.graphics.drawable.Drawable] */
    public static Drawable H(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23 || (drawable instanceof N.d)) {
            return drawable;
        }
        ? drawable2 = new Drawable();
        drawable2.f4156d = drawable2.b();
        drawable2.g(drawable);
        if (f.f4152h == null) {
            try {
                f.f4152h = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception unused) {
            }
        }
        return drawable2;
    }

    public static final A a(F f9) {
        k.f(f9, "<this>");
        return new A(f9);
    }

    public static final B b(G g5) {
        k.f(g5, "<this>");
        return new B(g5);
    }

    public static final g f(C1659y yVar) {
        Charset charset = C0857a.f15772a;
        if (yVar != null) {
            Charset a3 = C1659y.a(yVar);
            if (a3 == null) {
                yVar = C0252a.v(yVar + "; charset=utf-8");
            } else {
                charset = a3;
            }
        }
        return new g(charset, yVar);
    }

    public static void g(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        if (Build.VERSION.SDK_INT >= 23) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof InsetDrawable) {
            g(((InsetDrawable) drawable).getDrawable());
        } else if (drawable instanceof N.e) {
            g(((f) ((N.e) drawable)).f4158f);
        } else if ((drawable instanceof DrawableContainer) && (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) != null) {
            int childCount = drawableContainerState.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                Drawable child = drawableContainerState.getChild(i6);
                if (child != null) {
                    g(child);
                }
            }
        }
    }

    public static boolean h(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return true;
        }
        for (File h5 : listFiles) {
            if (!h(h5)) {
                return false;
            }
        }
        return file.delete();
    }

    public static final C1060a i(int i6) {
        C1061b bVar;
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i6, cameraInfo);
        int i9 = cameraInfo.facing;
        C1061b bVar2 = C1061b.f17144d;
        if (i9 == 0) {
            bVar = C1061b.f17142b;
        } else if (i9 == 1) {
            bVar = bVar2;
        } else if (i9 == 2) {
            bVar = C1061b.f17143c;
        } else {
            throw new IllegalArgumentException(c.g(i9, "Lens position ", " is not supported."));
        }
        return new C1060a(i6, bVar, B8.g.x(cameraInfo.orientation), bVar.equals(bVar2));
    }

    public static ColorStateList j(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        ColorStateList d9;
        if (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0 || (d9 = K.e.d(context, resourceId)) == null) {
            return typedArray.getColorStateList(i6);
        }
        return d9;
    }

    public static ColorStateList k(Context context, V v9, int i6) {
        int resourceId;
        ColorStateList d9;
        TypedArray typedArray = (TypedArray) v9.f16483c;
        if (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0 || (d9 = K.e.d(context, resourceId)) == null) {
            return v9.P(i6);
        }
        return d9;
    }

    public static b l(Long l5, Long l7) {
        b bVar;
        b bVar2;
        if (l5 == null && l7 == null) {
            return new b((Object) null, (Object) null);
        }
        if (l5 == null) {
            bVar2 = new b((Object) null, m(l7.longValue()));
        } else if (l7 == null) {
            bVar2 = new b(m(l5.longValue()), (Object) null);
        } else {
            Calendar f9 = C.f();
            Calendar g5 = C.g((Calendar) null);
            g5.setTimeInMillis(l5.longValue());
            Calendar g9 = C.g((Calendar) null);
            g9.setTimeInMillis(l7.longValue());
            if (g5.get(1) != g9.get(1)) {
                bVar = new b(r(l5.longValue(), Locale.getDefault()), r(l7.longValue(), Locale.getDefault()));
            } else if (g5.get(1) == f9.get(1)) {
                bVar = new b(q(l5.longValue(), Locale.getDefault()), q(l7.longValue(), Locale.getDefault()));
            } else {
                bVar = new b(q(l5.longValue(), Locale.getDefault()), r(l7.longValue(), Locale.getDefault()));
            }
            return bVar;
        }
        return bVar2;
    }

    public static String m(long j) {
        Calendar f9 = C.f();
        Calendar g5 = C.g((Calendar) null);
        g5.setTimeInMillis(j);
        if (f9.get(1) == g5.get(1)) {
            return q(j, Locale.getDefault());
        }
        return r(j, Locale.getDefault());
    }

    public static void n(U3.b bVar) {
        boolean z9 = false;
        if (bVar.isDone()) {
            while (true) {
                try {
                    bVar.get();
                    break;
                } catch (InterruptedException unused) {
                    z9 = true;
                } catch (Throwable th) {
                    if (z9) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z9) {
                Thread.currentThread().interrupt();
                return;
            }
            return;
        }
        throw new IllegalStateException(u0.q("Future was expected to be done: %s", bVar));
    }

    public static Drawable o(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        Drawable n5;
        if (!typedArray.hasValue(i6) || (resourceId = typedArray.getResourceId(i6, 0)) == 0 || (n5 = C1807a.n(context, resourceId)) == null) {
            return typedArray.getDrawable(i6);
        }
        return n5;
    }

    public static int p(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.e(drawable);
        }
        if (!f9227d) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                f9226c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f9227d = true;
        }
        Method method = f9226c;
        if (method != null) {
            try {
                return ((Integer) method.invoke(drawable, new Object[0])).intValue();
            } catch (Exception unused2) {
                f9226c = null;
            }
        }
        return 0;
    }

    public static String q(long j, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C.c("MMMd", locale).format(new Date(j));
        }
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) C.e(2, locale);
        String pattern = simpleDateFormat.toPattern();
        int b9 = C.b(1, 0, pattern, "yY");
        if (b9 < pattern.length()) {
            String str = "EMd";
            int b10 = C.b(1, b9, pattern, str);
            if (b10 < pattern.length()) {
                str = "EMd,";
            }
            pattern = pattern.replace(pattern.substring(C.b(-1, b9, pattern, str) + 1, b10), " ").trim();
        }
        simpleDateFormat.applyPattern(pattern);
        return simpleDateFormat.format(new Date(j));
    }

    public static String r(long j, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C.c("yMMMd", locale).format(new Date(j));
        }
        return C.e(2, locale).format(new Date(j));
    }

    public static boolean s(Context context) {
        if (context.getResources().getConfiguration().fontScale >= 1.3f) {
            return true;
        }
        return false;
    }

    public static boolean t(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return K.b.i(context);
        }
        return true;
    }

    public static C1860l u(i iVar, p pVar) {
        C0965v vVar = C0965v.f16276a;
        k.f(iVar, "context");
        return A1.j(new I4.p(iVar, vVar, pVar));
    }

    public static String v(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i6 = 0; i6 < str.length(); i6++) {
            sb.append(str.charAt(i6));
            if (str2.length() > i6) {
                sb.append(str2.charAt(i6));
            }
        }
        return sb.toString();
    }

    public static byte[] y(long j, String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        File file = new File(str);
        if (!file.exists()) {
            throw new IOException(c.k("File '", file.getName(), "' doesn't exists"));
        } else if (!file.isFile()) {
            throw new IOException(c.k("Reading path ", str, " failed, because it's not a file."));
        } else if (!file.canRead()) {
            throw new IOException(c.k("Reading the item ", str, " failed, because can't read the file."));
        } else if (file.length() <= j) {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = bufferedInputStream.read(bArr);
                        if (read != -1) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            bufferedInputStream.close();
                            fileInputStream.close();
                            return byteArray;
                        }
                    }
                } catch (Throwable th) {
                    bufferedInputStream.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else {
            throw new IOException(String.format("Reading file failed, because size located at '%s' with %d bytes is bigger than the maximum allowed size of %d bytes.", new Object[]{str, Long.valueOf(file.length()), Long.valueOf(j)}));
        }
        throw th;
        throw th;
    }

    public static String z(File file) {
        if (file == null || !file.exists() || !file.isFile() || !file.canRead()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        try {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb.append(readLine);
            }
            while (true) {
                String readLine2 = bufferedReader.readLine();
                if (readLine2 != null) {
                    sb.append("\n");
                    sb.append(readLine2);
                } else {
                    bufferedReader.close();
                    return sb.toString();
                }
            }
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public abstract boolean c(C1856h hVar, C1852d dVar, C1852d dVar2);

    public abstract boolean d(C1856h hVar, Object obj, Object obj2);

    public abstract boolean e(C1856h hVar, C1855g gVar, C1855g gVar2);

    public abstract void w(C1855g gVar, C1855g gVar2);

    public abstract void x(C1855g gVar, Thread thread);
}
