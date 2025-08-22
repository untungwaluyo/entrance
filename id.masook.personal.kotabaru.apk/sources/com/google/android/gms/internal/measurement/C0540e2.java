package com.google.android.gms.internal.measurement;

import A1.c;
import H7.g;
import I0.L;
import I0.X;
import I7.t;
import I7.w;
import J2.b;
import K.e;
import L.l;
import L7.d;
import L7.f;
import L7.i;
import V.P;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.h;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import c1.G;
import d1.q;
import io.sentry.Q1;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import k8.C1377d;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import s7.C1725c;
import v7.C1806a;
import w.C1807a;

/* renamed from: com.google.android.gms.internal.measurement.e2  reason: case insensitive filesystem */
public abstract class C0540e2 implements P {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f13517a = true;

    /* renamed from: b  reason: collision with root package name */
    public static Field f13518b;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f13519c;

    /* renamed from: d  reason: collision with root package name */
    public static Class f13520d;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f13521e;

    /* renamed from: f  reason: collision with root package name */
    public static Field f13522f;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f13523g;

    /* renamed from: h  reason: collision with root package name */
    public static Field f13524h;

    /* renamed from: i  reason: collision with root package name */
    public static boolean f13525i;

    public static boolean A(Parcel parcel, int i6) {
        K(parcel, i6, 4);
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    public static IBinder B(Parcel parcel, int i6) {
        int E9 = E(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (E9 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + E9);
        return readStrongBinder;
    }

    public static int C(Parcel parcel, int i6) {
        K(parcel, i6, 4);
        return parcel.readInt();
    }

    public static long D(Parcel parcel, int i6) {
        K(parcel, i6, 8);
        return parcel.readLong();
    }

    public static int E(Parcel parcel, int i6) {
        if ((i6 & -65536) != -65536) {
            return (char) (i6 >> 16);
        }
        return parcel.readInt();
    }

    public static void F(Parcel parcel, int i6) {
        parcel.setDataPosition(parcel.dataPosition() + E(parcel, i6));
    }

    public static int G(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(16973825, new int[]{i6});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int H(Parcel parcel) {
        int readInt = parcel.readInt();
        int E9 = E(parcel, readInt);
        char c9 = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c9 == 20293) {
            int i6 = E9 + dataPosition;
            if (i6 >= dataPosition && i6 <= parcel.dataSize()) {
                return i6;
            }
            throw new b(h.m(dataPosition, i6, "Size read is invalid start=", " end="), parcel);
        }
        throw new b("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
    }

    public static void I(Parcel parcel, int i6, int i9) {
        if (i6 != i9) {
            String hexString = Integer.toHexString(i6);
            StringBuilder sb = new StringBuilder("Expected size ");
            sb.append(i9);
            sb.append(" got ");
            sb.append(i6);
            sb.append(" (0x");
            throw new b(c.n(sb, hexString, ")"), parcel);
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0085 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.measurement.C0520a2 J() {
        /*
            r0 = 1
            r1 = 0
            java.lang.Class<com.google.android.gms.internal.measurement.e2> r2 = com.google.android.gms.internal.measurement.C0540e2.class
            java.lang.ClassLoader r3 = r2.getClassLoader()
            java.lang.Class<com.google.android.gms.internal.measurement.a2> r4 = com.google.android.gms.internal.measurement.C0520a2.class
            boolean r5 = r4.equals(r4)
            if (r5 != 0) goto L_0x004e
            java.lang.Package r5 = r4.getPackage()
            java.lang.Package r2 = r2.getPackage()
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x0028
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r4.getName()
            r0.<init>(r1)
            throw r0
        L_0x0028:
            java.lang.Package r2 = r4.getPackage()
            java.lang.String r2 = r2.getName()
            java.lang.String r5 = r4.getSimpleName()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r2 = ".BlazeGenerated"
            r6.append(r2)
            r6.append(r5)
            java.lang.String r2 = "Loader"
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            goto L_0x0050
        L_0x004e:
            java.lang.String r2 = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader"
        L_0x0050:
            r5 = 0
            java.lang.Class r2 = java.lang.Class.forName(r2, r0, r3)     // Catch:{ ClassNotFoundException -> 0x0085 }
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r3)     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            java.lang.Object r2 = r2.newInstance(r3)     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            android.support.v4.media.session.h.w(r2)     // Catch:{ NoSuchMethodException -> 0x006b, InstantiationException -> 0x0069, IllegalAccessException -> 0x0067, InvocationTargetException -> 0x0065 }
            throw r5
        L_0x0065:
            r2 = move-exception
            goto L_0x006d
        L_0x0067:
            r2 = move-exception
            goto L_0x0073
        L_0x0069:
            r2 = move-exception
            goto L_0x0079
        L_0x006b:
            r2 = move-exception
            goto L_0x007f
        L_0x006d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r3.<init>(r2)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r3     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x0073:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r3.<init>(r2)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r3     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x0079:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r3.<init>(r2)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r3     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x007f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x0085 }
            r3.<init>(r2)     // Catch:{ ClassNotFoundException -> 0x0085 }
            throw r3     // Catch:{ ClassNotFoundException -> 0x0085 }
        L_0x0085:
            com.google.android.gms.internal.measurement.e2[] r2 = new com.google.android.gms.internal.measurement.C0540e2[r1]     // Catch:{ all -> 0x010c }
            java.util.List r2 = java.util.Arrays.asList(r2)     // Catch:{ all -> 0x010c }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x010c }
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x0094:
            boolean r6 = r2.hasNext()
            if (r6 != 0) goto L_0x00dd
            int r2 = r3.size()
            if (r2 != r0) goto L_0x00a7
            java.lang.Object r0 = r3.get(r1)
            com.google.android.gms.internal.measurement.a2 r0 = (com.google.android.gms.internal.measurement.C0520a2) r0
            return r0
        L_0x00a7:
            int r2 = r3.size()
            if (r2 != 0) goto L_0x00ae
            return r5
        L_0x00ae:
            java.lang.String r2 = "combine"
            java.lang.Class[] r6 = new java.lang.Class[r0]     // Catch:{ NoSuchMethodException -> 0x00c9, IllegalAccessException -> 0x00c7, InvocationTargetException -> 0x00c5 }
            java.lang.Class<java.util.Collection> r7 = java.util.Collection.class
            r6[r1] = r7     // Catch:{ NoSuchMethodException -> 0x00c9, IllegalAccessException -> 0x00c7, InvocationTargetException -> 0x00c5 }
            java.lang.reflect.Method r2 = r4.getMethod(r2, r6)     // Catch:{ NoSuchMethodException -> 0x00c9, IllegalAccessException -> 0x00c7, InvocationTargetException -> 0x00c5 }
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ NoSuchMethodException -> 0x00c9, IllegalAccessException -> 0x00c7, InvocationTargetException -> 0x00c5 }
            r0[r1] = r3     // Catch:{ NoSuchMethodException -> 0x00c9, IllegalAccessException -> 0x00c7, InvocationTargetException -> 0x00c5 }
            java.lang.Object r0 = r2.invoke(r5, r0)     // Catch:{ NoSuchMethodException -> 0x00c9, IllegalAccessException -> 0x00c7, InvocationTargetException -> 0x00c5 }
            com.google.android.gms.internal.measurement.a2 r0 = (com.google.android.gms.internal.measurement.C0520a2) r0     // Catch:{ NoSuchMethodException -> 0x00c9, IllegalAccessException -> 0x00c7, InvocationTargetException -> 0x00c5 }
            return r0
        L_0x00c5:
            r0 = move-exception
            goto L_0x00cb
        L_0x00c7:
            r0 = move-exception
            goto L_0x00d1
        L_0x00c9:
            r0 = move-exception
            goto L_0x00d7
        L_0x00cb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x00d1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x00d7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L_0x00dd:
            java.lang.Object r6 = r2.next()     // Catch:{ ServiceConfigurationError -> 0x00ec }
            if (r6 != 0) goto L_0x00e4
            throw r5
        L_0x00e4:
            java.lang.ClassCastException r6 = new java.lang.ClassCastException     // Catch:{ ServiceConfigurationError -> 0x00ec }
            r6.<init>()     // Catch:{ ServiceConfigurationError -> 0x00ec }
            throw r6     // Catch:{ ServiceConfigurationError -> 0x00ec }
        L_0x00ea:
            r12 = r6
            goto L_0x00ee
        L_0x00ec:
            r6 = move-exception
            goto L_0x00ea
        L_0x00ee:
            java.lang.Class<com.google.android.gms.internal.measurement.Z1> r6 = com.google.android.gms.internal.measurement.Z1.class
            java.lang.String r6 = r6.getName()
            java.util.logging.Logger r7 = java.util.logging.Logger.getLogger(r6)
            java.util.logging.Level r8 = java.util.logging.Level.SEVERE
            java.lang.String r6 = r4.getSimpleName()
            java.lang.String r9 = "Unable to load "
            java.lang.String r11 = r9.concat(r6)
            java.lang.String r9 = "com.google.protobuf.GeneratedExtensionRegistryLoader"
            java.lang.String r10 = "load"
            r7.logp(r8, r9, r10, r11, r12)
            goto L_0x0094
        L_0x010c:
            r0 = move-exception
            java.util.ServiceConfigurationError r1 = new java.util.ServiceConfigurationError
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0540e2.J():com.google.android.gms.internal.measurement.a2");
    }

    public static void K(Parcel parcel, int i6, int i9) {
        int E9 = E(parcel, i6);
        if (E9 != i9) {
            String hexString = Integer.toHexString(E9);
            StringBuilder sb = new StringBuilder("Expected size ");
            sb.append(i9);
            sb.append(" got ");
            sb.append(E9);
            sb.append(" (0x");
            throw new b(c.n(sb, hexString, ")"), parcel);
        }
    }

    public static void d(String str) {
        Q1 c9 = Q1.c();
        c9.getClass();
        c9.f18144a.add(str);
    }

    public static Bundle f(Parcel parcel, int i6) {
        int E9 = E(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (E9 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + E9);
        return readBundle;
    }

    public static Parcelable g(Parcel parcel, int i6, Parcelable.Creator creator) {
        int E9 = E(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (E9 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + E9);
        return parcelable;
    }

    public static String i(Parcel parcel, int i6) {
        int E9 = E(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (E9 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + E9);
        return readString;
    }

    public static Object[] j(Parcel parcel, int i6, Parcelable.Creator creator) {
        int E9 = E(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (E9 == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + E9);
        return createTypedArray;
    }

    public static ArrayList k(Parcel parcel, int i6, Parcelable.Creator creator) {
        int E9 = E(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (E9 == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + E9);
        return createTypedArrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0050, code lost:
        android.support.v4.media.session.i.i(r1, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0053, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void l(R0.a r4) {
        /*
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.k.f(r4, r0)
            J7.c r0 = V3.b.g()
            java.lang.String r1 = "SELECT name FROM sqlite_master WHERE type = 'trigger'"
            R0.c r1 = r4.C(r1)
        L_0x000f:
            boolean r2 = r1.e0()     // Catch:{ all -> 0x001e }
            r3 = 0
            if (r2 == 0) goto L_0x0020
            java.lang.String r2 = r1.m(r3)     // Catch:{ all -> 0x001e }
            r0.add(r2)     // Catch:{ all -> 0x001e }
            goto L_0x000f
        L_0x001e:
            r4 = move-exception
            goto L_0x004e
        L_0x0020:
            r2 = 0
            android.support.v4.media.session.i.i(r1, r2)
            J7.c r0 = V3.b.c(r0)
            java.util.ListIterator r0 = r0.listIterator(r3)
        L_0x002c:
            r1 = r0
            J7.a r1 = (J7.a) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x004d
            java.lang.Object r1 = r1.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "room_fts_content_sync_"
            boolean r2 = d8.s.A(r1, r2, r3)
            if (r2 == 0) goto L_0x002c
            java.lang.String r2 = "DROP TRIGGER IF EXISTS "
            java.lang.String r1 = r2.concat(r1)
            com.google.android.gms.internal.measurement.A1.h(r4, r1)
            goto L_0x002c
        L_0x004d:
            return
        L_0x004e:
            throw r4     // Catch:{ all -> 0x004f }
        L_0x004f:
            r0 = move-exception
            android.support.v4.media.session.i.i(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0540e2.l(R0.a):void");
    }

    public static void m(Parcel parcel, int i6) {
        if (parcel.dataPosition() != i6) {
            throw new b(j.e(i6, "Overread allowed size end="), parcel);
        }
    }

    public static View n(View view, int i6) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View findViewById = viewGroup.getChildAt(i9).findViewById(i6);
            if (findViewById != null) {
                return findViewById;
            }
        }
        return null;
    }

    public static void o(Object obj) {
        LongSparseArray longSparseArray;
        if (!f13521e) {
            try {
                f13520d = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException unused) {
            }
            f13521e = true;
        }
        Class cls = f13520d;
        if (cls != null) {
            if (!f13523g) {
                try {
                    Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                    f13522f = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused2) {
                }
                f13523g = true;
            }
            Field field = f13522f;
            if (field != null) {
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException unused3) {
                    longSparseArray = null;
                }
                if (longSparseArray != null) {
                    longSparseArray.clear();
                }
            }
        }
    }

    public static final i p(L l5, boolean z9, N7.c cVar) {
        if (!l5.n()) {
            return ((C1377d) l5.i()).f20275a;
        }
        X x = (X) cVar.getContext().u(X.f2248c);
        if (x != null) {
            f fVar = x.f2249a;
            C1377d dVar = l5.f2199a;
            if (dVar != null) {
                i o5 = dVar.f20275a.o(fVar);
                if (o5 != null) {
                    return o5;
                }
            } else {
                k.m("coroutineScope");
                throw null;
            }
        }
        if (z9) {
            i iVar = l5.f2200b;
            if (iVar != null) {
                return iVar;
            }
            k.m("transactionContext");
            throw null;
        }
        C1377d dVar2 = l5.f2199a;
        if (dVar2 != null) {
            return dVar2.f20275a;
        }
        k.m("coroutineScope");
        throw null;
    }

    public static Drawable q(Context context, Context context2, int i6, Resources.Theme theme) {
        try {
            if (f13517a) {
                return s(context2, i6, theme);
            }
        } catch (NoClassDefFoundError unused) {
            f13517a = false;
        } catch (IllegalStateException e9) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return e.e(context2, i6);
            }
            throw e9;
        } catch (Resources.NotFoundException unused2) {
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = l.f3655a;
        return resources.getDrawable(i6, theme);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [n.c, android.content.ContextWrapper] */
    public static Drawable s(Context context, int i6, Resources.Theme theme) {
        if (theme != null) {
            ? contextWrapper = new ContextWrapper(context);
            contextWrapper.f20677b = theme;
            contextWrapper.a(theme.getResources().getConfiguration());
            context = contextWrapper;
        }
        return C1807a.n(context, i6);
    }

    public static final void t(Context context) {
        Map map;
        File file;
        k.f(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        k.e(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 23 && databasePath.exists()) {
            G b9 = G.b();
            String[] strArr = q.f15629a;
            b9.getClass();
            if (i6 >= 23) {
                File databasePath2 = context.getDatabasePath("androidx.work.workdb");
                k.e(databasePath2, "context.getDatabasePath(WORK_DATABASE_NAME)");
                if (i6 < 23) {
                    file = context.getDatabasePath("androidx.work.workdb");
                    k.e(file, "context.getDatabasePath(WORK_DATABASE_NAME)");
                } else {
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    k.e(noBackupFilesDir, "context.noBackupFilesDir");
                    file = new File(noBackupFilesDir, "androidx.work.workdb");
                }
                String[] strArr2 = q.f15629a;
                int H8 = w.H(strArr2.length);
                if (H8 < 16) {
                    H8 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(H8);
                for (String str : strArr2) {
                    linkedHashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
                }
                g gVar = new g(databasePath2, file);
                if (linkedHashMap.isEmpty()) {
                    map = w.I(gVar);
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                    linkedHashMap2.put(databasePath2, file);
                    map = linkedHashMap2;
                }
            } else {
                map = t.f2837a;
            }
            for (Map.Entry entry : map.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        G b10 = G.b();
                        String[] strArr3 = q.f15629a;
                        file3.toString();
                        b10.getClass();
                    }
                    if (file2.renameTo(file3)) {
                        file2.toString();
                        file3.toString();
                    } else {
                        file2.toString();
                        file3.toString();
                    }
                    G b11 = G.b();
                    String[] strArr4 = q.f15629a;
                    b11.getClass();
                }
            }
        }
    }

    public static LinkedHashMap u(int i6) {
        int i9;
        if (i6 < 3) {
            i9 = i6 + 1;
        } else if (i6 < 1073741824) {
            i9 = (int) ((((float) i6) / 0.75f) + 1.0f);
        } else {
            i9 = Integer.MAX_VALUE;
        }
        return new LinkedHashMap(i9);
    }

    public static final D7.c v() {
        return new D7.c(C1725c.f23236d, 1);
    }

    public static void w(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
    }

    public static final Object x(L l5, boolean z9, boolean z10, V7.l lVar) {
        k.f(l5, "db");
        l5.a();
        l5.b();
        return C1806a.l(new O0.c(l5, (d) null, lVar, z10, z9));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: N7.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: O0.k} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: N7.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: O0.k} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object y(I0.L r16, L7.d r17, V7.l r18, boolean r19, boolean r20) {
        /*
            r6 = r16
            r0 = r17
            r7 = r19
            r4 = r20
            boolean r1 = r0 instanceof O0.k
            if (r1 == 0) goto L_0x001c
            r1 = r0
            O0.k r1 = (O0.k) r1
            int r2 = r1.f4426i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r3
            if (r5 == 0) goto L_0x001c
            int r2 = r2 - r3
            r1.f4426i = r2
        L_0x001a:
            r8 = r1
            goto L_0x0022
        L_0x001c:
            O0.k r1 = new O0.k
            r1.<init>(r0)
            goto L_0x001a
        L_0x0022:
            java.lang.Object r0 = r8.f4425h
            M7.a r9 = M7.a.f4149a
            int r1 = r8.f4426i
            r2 = 3
            r3 = 2
            r10 = 1
            if (r1 == 0) goto L_0x0050
            if (r1 == r10) goto L_0x004c
            if (r1 == r3) goto L_0x003c
            if (r1 != r2) goto L_0x0034
            goto L_0x004c
        L_0x0034:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003c:
            boolean r1 = r8.f4424g
            boolean r3 = r8.f4423f
            V7.l r4 = r8.f4422e
            I0.L r5 = r8.f4421d
            com.bumptech.glide.c.p(r0)
            r15 = r1
            r14 = r3
            r13 = r4
            r11 = r5
            goto L_0x0097
        L_0x004c:
            com.bumptech.glide.c.p(r0)
            goto L_0x007d
        L_0x0050:
            com.bumptech.glide.c.p(r0)
            boolean r0 = r16.n()
            if (r0 == 0) goto L_0x007f
            boolean r0 = r16.r()
            if (r0 == 0) goto L_0x007f
            boolean r0 = r16.o()
            if (r0 == 0) goto L_0x007f
            O0.m r11 = new O0.m
            r2 = 0
            r0 = r11
            r1 = r16
            r3 = r18
            r4 = r20
            r5 = r19
            r0.<init>(r1, r2, r3, r4, r5)
            r8.f4426i = r10
            java.lang.Object r0 = r6.u(r7, r11, r8)
            if (r0 != r9) goto L_0x007d
            goto L_0x00ad
        L_0x007d:
            r9 = r0
            goto L_0x00ad
        L_0x007f:
            r8.f4421d = r6
            r0 = r18
            r8.f4422e = r0
            r8.f4423f = r7
            r8.f4424g = r4
            r8.f4426i = r3
            L7.i r1 = p(r6, r4, r8)
            if (r1 != r9) goto L_0x0092
            goto L_0x00ad
        L_0x0092:
            r13 = r0
            r0 = r1
            r15 = r4
            r11 = r6
            r14 = r7
        L_0x0097:
            L7.i r0 = (L7.i) r0
            O0.j r1 = new O0.j
            r12 = 0
            r10 = r1
            r10.<init>(r11, r12, r13, r14, r15)
            r3 = 0
            r8.f4421d = r3
            r8.f4422e = r3
            r8.f4426i = r2
            java.lang.Object r0 = f8.C0966w.z(r0, r1, r8)
            if (r0 != r9) goto L_0x007d
        L_0x00ad:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0540e2.y(I0.L, L7.d, V7.l, boolean, boolean):java.lang.Object");
    }

    public static final Cursor z(L l5, S0.g gVar, boolean z9) {
        int i6;
        k.f(l5, "db");
        k.f(gVar, "sqLiteQuery");
        l5.a();
        l5.b();
        Cursor o02 = l5.k().i0().o0(gVar);
        if (!z9 || !(o02 instanceof AbstractWindowedCursor)) {
            return o02;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) o02;
        int count = abstractWindowedCursor.getCount();
        if (abstractWindowedCursor.hasWindow()) {
            i6 = abstractWindowedCursor.getWindow().getNumRows();
        } else {
            i6 = count;
        }
        if (Build.VERSION.SDK_INT >= 23 && i6 >= count) {
            return o02;
        }
        k.f(o02, "c");
        try {
            MatrixCursor matrixCursor = new MatrixCursor(o02.getColumnNames(), o02.getCount());
            while (o02.moveToNext()) {
                Object[] objArr = new Object[o02.getColumnCount()];
                int columnCount = o02.getColumnCount();
                for (int i9 = 0; i9 < columnCount; i9++) {
                    int type = o02.getType(i9);
                    if (type == 0) {
                        objArr[i9] = null;
                    } else if (type == 1) {
                        objArr[i9] = Long.valueOf(o02.getLong(i9));
                    } else if (type == 2) {
                        objArr[i9] = Double.valueOf(o02.getDouble(i9));
                    } else if (type == 3) {
                        objArr[i9] = o02.getString(i9);
                    } else if (type == 4) {
                        objArr[i9] = o02.getBlob(i9);
                    } else {
                        throw new IllegalStateException();
                    }
                }
                matrixCursor.addRow(objArr);
            }
            C1807a.d(o02, (Throwable) null);
            return matrixCursor;
        } catch (Throwable th) {
            C1807a.d(o02, th);
            throw th;
        }
    }

    public abstract void e(R0.c cVar, Object obj);

    public abstract String h();

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0020, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0021, code lost:
        android.support.v4.media.session.i.i(r0, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0024, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void r(R0.a r2, java.lang.Object r3) {
        /*
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.k.f(r2, r0)
            if (r3 != 0) goto L_0x0008
            return
        L_0x0008:
            java.lang.String r0 = r1.h()
            R0.c r0 = r2.C(r0)
            r1.e(r0, r3)     // Catch:{ all -> 0x001e }
            r0.e0()     // Catch:{ all -> 0x001e }
            r3 = 0
            android.support.v4.media.session.i.i(r0, r3)
            l1.C1393f.j(r2)
            return
        L_0x001e:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0020 }
        L_0x0020:
            r3 = move-exception
            android.support.v4.media.session.i.i(r0, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0540e2.r(R0.a, java.lang.Object):void");
    }

    public void b() {
    }

    public void c() {
    }
}
