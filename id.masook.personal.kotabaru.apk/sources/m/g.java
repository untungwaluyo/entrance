package M;

import L.e;
import L.f;
import a.C0252a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.support.v4.media.session.i;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class g extends C0252a {

    /* renamed from: c  reason: collision with root package name */
    public static Class f3886c = null;

    /* renamed from: d  reason: collision with root package name */
    public static Constructor f3887d = null;

    /* renamed from: e  reason: collision with root package name */
    public static Method f3888e = null;

    /* renamed from: f  reason: collision with root package name */
    public static Method f3889f = null;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f3890g = false;

    public static boolean F(Object obj, String str, int i6, boolean z9) {
        G();
        try {
            return ((Boolean) f3888e.invoke(obj, new Object[]{str, Integer.valueOf(i6), Boolean.valueOf(z9)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
    }

    public static void G() {
        Method method;
        Constructor<?> constructor;
        Class<?> cls;
        Method method2;
        if (!f3890g) {
            f3890g = true;
            try {
                cls = Class.forName("android.graphics.FontFamily");
                constructor = cls.getConstructor(new Class[0]);
                method = cls.getMethod("addFontWeightStyle", new Class[]{String.class, Integer.TYPE, Boolean.TYPE});
                method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(cls, 1).getClass()});
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                cls = null;
                method2 = null;
                constructor = null;
                method = null;
            }
            f3887d = constructor;
            f3886c = cls;
            f3888e = method;
            f3889f = method2;
        }
    }

    public Typeface j(Context context, e eVar, Resources resources, int i6) {
        G();
        try {
            Object newInstance = f3887d.newInstance(new Object[0]);
            f[] fVarArr = eVar.f3638a;
            int length = fVarArr.length;
            int i9 = 0;
            while (i9 < length) {
                f fVar = fVarArr[i9];
                File q5 = i.q(context);
                if (q5 == null) {
                    return null;
                }
                try {
                    if (!i.k(q5, resources, fVar.f3644f)) {
                        q5.delete();
                        return null;
                    } else if (!F(newInstance, q5.getPath(), fVar.f3640b, fVar.f3641c)) {
                        return null;
                    } else {
                        q5.delete();
                        i9++;
                    }
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    q5.delete();
                }
            }
            G();
            try {
                Object newInstance2 = Array.newInstance(f3886c, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f3889f.invoke((Object) null, new Object[]{newInstance2});
            } catch (IllegalAccessException | InvocationTargetException e9) {
                throw new RuntimeException(e9);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC, Splitter:B:18:0x004a] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.Typeface k(android.content.Context r4, S.j[] r5, int r6) {
        /*
            r3 = this;
            int r0 = r5.length
            r1 = 1
            r2 = 0
            if (r0 >= r1) goto L_0x0006
            return r2
        L_0x0006:
            S.j r5 = r3.o(r5, r6)
            android.content.ContentResolver r6 = r4.getContentResolver()
            android.net.Uri r5 = r5.f5251a     // Catch:{ IOException -> 0x0082 }
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r5 = r6.openFileDescriptor(r5, r0, r2)     // Catch:{ IOException -> 0x0082 }
            if (r5 != 0) goto L_0x001e
            if (r5 == 0) goto L_0x001d
            r5.close()     // Catch:{ IOException -> 0x0082 }
        L_0x001d:
            return r2
        L_0x001e:
            java.lang.String r6 = "/proc/self/fd/"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ ErrnoException -> 0x0046 }
            r0.<init>(r6)     // Catch:{ ErrnoException -> 0x0046 }
            int r6 = r5.getFd()     // Catch:{ ErrnoException -> 0x0046 }
            r0.append(r6)     // Catch:{ ErrnoException -> 0x0046 }
            java.lang.String r6 = r0.toString()     // Catch:{ ErrnoException -> 0x0046 }
            java.lang.String r6 = android.system.Os.readlink(r6)     // Catch:{ ErrnoException -> 0x0046 }
            android.system.StructStat r0 = android.system.Os.stat(r6)     // Catch:{ ErrnoException -> 0x0046 }
            int r0 = r0.st_mode     // Catch:{ ErrnoException -> 0x0046 }
            boolean r0 = android.system.OsConstants.S_ISREG(r0)     // Catch:{ ErrnoException -> 0x0046 }
            if (r0 == 0) goto L_0x0047
            java.io.File r0 = new java.io.File     // Catch:{ ErrnoException -> 0x0046 }
            r0.<init>(r6)     // Catch:{ ErrnoException -> 0x0046 }
            goto L_0x0048
        L_0x0046:
        L_0x0047:
            r0 = r2
        L_0x0048:
            if (r0 == 0) goto L_0x005b
            boolean r6 = r0.canRead()     // Catch:{ all -> 0x0059 }
            if (r6 != 0) goto L_0x0051
            goto L_0x005b
        L_0x0051:
            android.graphics.Typeface r4 = android.graphics.Typeface.createFromFile(r0)     // Catch:{ all -> 0x0059 }
            r5.close()     // Catch:{ IOException -> 0x0082 }
            return r4
        L_0x0059:
            r4 = move-exception
            goto L_0x0079
        L_0x005b:
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch:{ all -> 0x0059 }
            java.io.FileDescriptor r0 = r5.getFileDescriptor()     // Catch:{ all -> 0x0059 }
            r6.<init>(r0)     // Catch:{ all -> 0x0059 }
            android.graphics.Typeface r4 = r3.m(r4, r6)     // Catch:{ all -> 0x006f }
            r6.close()     // Catch:{ all -> 0x0059 }
            r5.close()     // Catch:{ IOException -> 0x0082 }
            return r4
        L_0x006f:
            r4 = move-exception
            r6.close()     // Catch:{ all -> 0x0074 }
            goto L_0x0078
        L_0x0074:
            r6 = move-exception
            r4.addSuppressed(r6)     // Catch:{ all -> 0x0059 }
        L_0x0078:
            throw r4     // Catch:{ all -> 0x0059 }
        L_0x0079:
            r5.close()     // Catch:{ all -> 0x007d }
            goto L_0x0081
        L_0x007d:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch:{ IOException -> 0x0082 }
        L_0x0081:
            throw r4     // Catch:{ IOException -> 0x0082 }
        L_0x0082:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: M.g.k(android.content.Context, S.j[], int):android.graphics.Typeface");
    }
}
