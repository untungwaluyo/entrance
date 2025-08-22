package A0;

import android.support.v4.media.session.h;
import dalvik.system.BaseDexClassLoader;
import id.masook.masookpersonal.BaseApplication;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.StringTokenizer;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final HashSet f2a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f3b;

    static {
        String str;
        String property = System.getProperty("java.vm.version");
        boolean z9 = false;
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ".");
            String str2 = null;
            if (stringTokenizer.hasMoreTokens()) {
                str = stringTokenizer.nextToken();
            } else {
                str = null;
            }
            if (stringTokenizer.hasMoreTokens()) {
                str2 = stringTokenizer.nextToken();
            }
            if (!(str == null || str2 == null)) {
                try {
                    int parseInt = Integer.parseInt(str);
                    int parseInt2 = Integer.parseInt(str2);
                    if (parseInt > 2 || (parseInt == 2 && parseInt2 >= 1)) {
                        z9 = true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        f3b = z9;
    }

    public static void a(BaseApplication baseApplication) {
        File file = new File(baseApplication.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            file.getPath();
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                file.getPath();
                return;
            }
            for (File file2 : listFiles) {
                file2.getPath();
                file2.length();
                if (!file2.delete()) {
                    file2.getPath();
                } else {
                    file2.getPath();
                }
            }
            if (!file.delete()) {
                file.getPath();
            } else {
                file.getPath();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(17:23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|(2:43|44)|(3:47|48|49)(1:50)) */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x002c */
    /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0037 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0075 */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0027 A[Catch:{ all -> 0x005c, RuntimeException -> 0x0023, all -> 0x000d }, DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0029 A[SYNTHETIC, Splitter:B:23:0x0029] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x006f A[SYNTHETIC, Splitter:B:47:0x006f] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0071 A[Catch:{ all -> 0x005c, RuntimeException -> 0x0023, all -> 0x000d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(id.masook.masookpersonal.BaseApplication r6, java.io.File r7, java.io.File r8) {
        /*
            java.lang.String r0 = "secondary-dexes"
            java.util.HashSet r1 = f2a
            monitor-enter(r1)
            boolean r2 = r1.contains(r7)     // Catch:{ all -> 0x000d }
            if (r2 == 0) goto L_0x000f
            monitor-exit(r1)     // Catch:{ all -> 0x000d }
            return
        L_0x000d:
            r6 = move-exception
            goto L_0x0076
        L_0x000f:
            r1.add(r7)     // Catch:{ all -> 0x000d }
            java.lang.String r2 = "java.vm.version"
            java.lang.System.getProperty(r2)     // Catch:{ all -> 0x000d }
            r2 = 0
            java.lang.ClassLoader r3 = r6.getClassLoader()     // Catch:{ RuntimeException -> 0x0023 }
            boolean r4 = r3 instanceof dalvik.system.BaseDexClassLoader     // Catch:{ all -> 0x000d }
            if (r4 == 0) goto L_0x0021
            goto L_0x0025
        L_0x0021:
            r3 = r2
            goto L_0x0025
        L_0x0023:
            goto L_0x0021
        L_0x0025:
            if (r3 != 0) goto L_0x0029
            monitor-exit(r1)     // Catch:{ all -> 0x000d }
            return
        L_0x0029:
            a(r6)     // Catch:{ all -> 0x002c }
        L_0x002c:
            java.io.File r4 = new java.io.File     // Catch:{ all -> 0x000d }
            java.lang.String r5 = "code_cache"
            r4.<init>(r8, r5)     // Catch:{ all -> 0x000d }
            e(r4)     // Catch:{ IOException -> 0x0037 }
            goto L_0x0043
        L_0x0037:
            java.io.File r4 = new java.io.File     // Catch:{ all -> 0x000d }
            java.io.File r8 = r6.getFilesDir()     // Catch:{ all -> 0x000d }
            r4.<init>(r8, r5)     // Catch:{ all -> 0x000d }
            e(r4)     // Catch:{ all -> 0x000d }
        L_0x0043:
            java.io.File r8 = new java.io.File     // Catch:{ all -> 0x000d }
            r8.<init>(r4, r0)     // Catch:{ all -> 0x000d }
            e(r8)     // Catch:{ all -> 0x000d }
            A0.d r0 = new A0.d     // Catch:{ all -> 0x000d }
            r0.<init>(r7, r8)     // Catch:{ all -> 0x000d }
            r7 = 0
            java.util.ArrayList r7 = r0.c(r6, r7)     // Catch:{ all -> 0x005c }
            r4 = r3
            dalvik.system.BaseDexClassLoader r4 = (dalvik.system.BaseDexClassLoader) r4     // Catch:{ IOException -> 0x005e }
            d(r4, r8, r7)     // Catch:{ IOException -> 0x005e }
            goto L_0x0068
        L_0x005c:
            r6 = move-exception
            goto L_0x0072
        L_0x005e:
            r7 = 1
            java.util.ArrayList r6 = r0.c(r6, r7)     // Catch:{ all -> 0x005c }
            dalvik.system.BaseDexClassLoader r3 = (dalvik.system.BaseDexClassLoader) r3     // Catch:{ all -> 0x005c }
            d(r3, r8, r6)     // Catch:{ all -> 0x005c }
        L_0x0068:
            r0.close()     // Catch:{ IOException -> 0x006c }
            goto L_0x006d
        L_0x006c:
            r2 = move-exception
        L_0x006d:
            if (r2 != 0) goto L_0x0071
            monitor-exit(r1)     // Catch:{ all -> 0x000d }
            return
        L_0x0071:
            throw r2     // Catch:{ all -> 0x000d }
        L_0x0072:
            r0.close()     // Catch:{ IOException -> 0x0075 }
        L_0x0075:
            throw r6     // Catch:{ all -> 0x000d }
        L_0x0076:
            monitor-exit(r1)     // Catch:{ all -> 0x000d }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.a.b(id.masook.masookpersonal.BaseApplication, java.io.File, java.io.File):void");
    }

    public static Field c(Object obj, String str) {
        Class cls = obj.getClass();
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        StringBuilder s3 = h.s("Field ", str, " not found in ");
        s3.append(obj.getClass());
        throw new NoSuchFieldException(s3.toString());
    }

    public static void d(BaseDexClassLoader baseDexClassLoader, File file, ArrayList arrayList) {
        IOException[] iOExceptionArr;
        if (!arrayList.isEmpty()) {
            Object obj = c(baseDexClassLoader, "pathList").get(baseDexClassLoader);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(arrayList);
            Class<ArrayList> cls = ArrayList.class;
            Class[] clsArr = {cls, File.class, cls};
            Class cls2 = obj.getClass();
            while (cls2 != null) {
                try {
                    Method declaredMethod = cls2.getDeclaredMethod("makeDexElements", clsArr);
                    if (!declaredMethod.isAccessible()) {
                        declaredMethod.setAccessible(true);
                    }
                    Object[] objArr = (Object[]) declaredMethod.invoke(obj, new Object[]{arrayList3, file, arrayList2});
                    Field c9 = c(obj, "dexElements");
                    Object[] objArr2 = (Object[]) c9.get(obj);
                    Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
                    System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
                    System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
                    c9.set(obj, objArr3);
                    if (arrayList2.size() > 0) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            IOException iOException = (IOException) it.next();
                        }
                        Field c10 = c(obj, "dexElementsSuppressedExceptions");
                        IOException[] iOExceptionArr2 = (IOException[]) c10.get(obj);
                        if (iOExceptionArr2 == null) {
                            iOExceptionArr = (IOException[]) arrayList2.toArray(new IOException[arrayList2.size()]);
                        } else {
                            IOException[] iOExceptionArr3 = new IOException[(arrayList2.size() + iOExceptionArr2.length)];
                            arrayList2.toArray(iOExceptionArr3);
                            System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList2.size(), iOExceptionArr2.length);
                            iOExceptionArr = iOExceptionArr3;
                        }
                        c10.set(obj, iOExceptionArr);
                        IOException iOException2 = new IOException("I/O exception during makeDexElement");
                        iOException2.initCause((Throwable) arrayList2.get(0));
                        throw iOException2;
                    }
                    return;
                } catch (NoSuchMethodException unused) {
                    cls2 = cls2.getSuperclass();
                }
            }
            throw new NoSuchMethodException("Method makeDexElements with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
        }
    }

    public static void e(File file) {
        file.mkdir();
        if (!file.isDirectory()) {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                file.getPath();
            } else {
                file.getPath();
                parentFile.isDirectory();
                parentFile.isFile();
                parentFile.exists();
                parentFile.canRead();
                parentFile.canWrite();
            }
            throw new IOException("Failed to create directory " + file.getPath());
        }
    }
}
