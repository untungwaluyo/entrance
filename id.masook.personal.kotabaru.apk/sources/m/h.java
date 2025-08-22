package M;

import S.j;
import a.C0252a;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import u.i;

public final class h extends C0252a {

    /* renamed from: c  reason: collision with root package name */
    public static final Class f3891c;

    /* renamed from: d  reason: collision with root package name */
    public static final Constructor f3892d;

    /* renamed from: e  reason: collision with root package name */
    public static final Method f3893e;

    /* renamed from: f  reason: collision with root package name */
    public static final Method f3894f;

    static {
        Method method;
        Constructor<?> constructor;
        Class<?> cls;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class cls2 = Integer.TYPE;
            method = cls.getMethod("addFontWeightStyle", new Class[]{ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE});
            method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(cls, 1).getClass()});
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method2 = null;
            constructor = null;
            method = null;
        }
        f3892d = constructor;
        f3891c = cls;
        f3893e = method;
        f3894f = method2;
    }

    public static boolean F(Object obj, ByteBuffer byteBuffer, int i6, int i9, boolean z9) {
        try {
            return ((Boolean) f3893e.invoke(obj, new Object[]{byteBuffer, Integer.valueOf(i6), null, Integer.valueOf(i9), Boolean.valueOf(z9)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface G(Object obj) {
        try {
            Object newInstance = Array.newInstance(f3891c, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f3894f.invoke((Object) null, new Object[]{newInstance});
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x005d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Typeface j(android.content.Context r17, L.e r18, android.content.res.Resources r19, int r20) {
        /*
            r16 = this;
            r1 = 0
            r0 = 0
            java.lang.reflect.Constructor r2 = f3892d     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x000b }
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x000b }
            java.lang.Object r2 = r2.newInstance(r3)     // Catch:{ IllegalAccessException | InstantiationException | InvocationTargetException -> 0x000b }
            goto L_0x000d
        L_0x000b:
            r2 = r1
        L_0x000d:
            if (r2 != 0) goto L_0x0010
            return r1
        L_0x0010:
            r3 = r18
            L.f[] r3 = r3.f3638a
            int r4 = r3.length
            r5 = 0
        L_0x0016:
            if (r5 >= r4) goto L_0x0073
            r6 = r3[r5]
            int r0 = r6.f3644f
            java.io.File r7 = android.support.v4.media.session.i.q(r17)
            if (r7 != 0) goto L_0x0026
            r8 = r19
        L_0x0024:
            r0 = r1
            goto L_0x005b
        L_0x0026:
            r8 = r19
            boolean r0 = android.support.v4.media.session.i.k(r7, r8, r0)     // Catch:{ all -> 0x006e }
            if (r0 != 0) goto L_0x0032
            r7.delete()
            goto L_0x0024
        L_0x0032:
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0057 }
            r9.<init>(r7)     // Catch:{ IOException -> 0x0057 }
            java.nio.channels.FileChannel r10 = r9.getChannel()     // Catch:{ all -> 0x004b }
            long r14 = r10.size()     // Catch:{ all -> 0x004b }
            java.nio.channels.FileChannel$MapMode r11 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch:{ all -> 0x004b }
            r12 = 0
            java.nio.MappedByteBuffer r0 = r10.map(r11, r12, r14)     // Catch:{ all -> 0x004b }
            r9.close()     // Catch:{ IOException -> 0x0057 }
            goto L_0x0058
        L_0x004b:
            r0 = move-exception
            r10 = r0
            r9.close()     // Catch:{ all -> 0x0051 }
            goto L_0x0056
        L_0x0051:
            r0 = move-exception
            r9 = r0
            r10.addSuppressed(r9)     // Catch:{ IOException -> 0x0057 }
        L_0x0056:
            throw r10     // Catch:{ IOException -> 0x0057 }
        L_0x0057:
            r0 = r1
        L_0x0058:
            r7.delete()
        L_0x005b:
            if (r0 != 0) goto L_0x005e
            return r1
        L_0x005e:
            int r7 = r6.f3640b
            boolean r9 = r6.f3641c
            int r6 = r6.f3643e
            boolean r0 = F(r2, r0, r6, r7, r9)
            if (r0 != 0) goto L_0x006b
            return r1
        L_0x006b:
            int r5 = r5 + 1
            goto L_0x0016
        L_0x006e:
            r0 = move-exception
            r7.delete()
            throw r0
        L_0x0073:
            android.graphics.Typeface r0 = G(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: M.h.j(android.content.Context, L.e, android.content.res.Resources, int):android.graphics.Typeface");
    }

    public final Typeface k(Context context, j[] jVarArr, int i6) {
        Object obj;
        try {
            obj = f3892d.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        i iVar = new i(0);
        for (j jVar : jVarArr) {
            Uri uri = jVar.f5251a;
            ByteBuffer byteBuffer = (ByteBuffer) iVar.get(uri);
            if (byteBuffer == null) {
                byteBuffer = android.support.v4.media.session.i.v(context, uri);
                iVar.put(uri, byteBuffer);
            }
            if (byteBuffer == null) {
                return null;
            }
            if (!F(obj, byteBuffer, jVar.f5252b, jVar.f5253c, jVar.f5254d)) {
                return null;
            }
        }
        Typeface G9 = G(obj);
        if (G9 == null) {
            return null;
        }
        return Typeface.create(G9, i6);
    }
}
