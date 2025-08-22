package org.joda.time.tz;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.security.AccessController;
import java.util.Collections;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeZone;

public final class i implements f {

    /* renamed from: a  reason: collision with root package name */
    public final File f21639a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21640b;

    /* renamed from: c  reason: collision with root package name */
    public final ClassLoader f21641c;

    /* renamed from: d  reason: collision with root package name */
    public final ConcurrentHashMap f21642d;

    /* renamed from: e  reason: collision with root package name */
    public final SortedSet f21643e;

    public i(File file) {
        if (!file.exists()) {
            throw new IOException("File directory doesn't exist: " + file);
        } else if (file.isDirectory()) {
            this.f21639a = file;
            this.f21640b = null;
            this.f21641c = null;
            ConcurrentHashMap d9 = d(e("ZoneInfoMap"));
            this.f21642d = d9;
            this.f21643e = Collections.unmodifiableSortedSet(new TreeSet(d9.keySet()));
        } else {
            throw new IOException("File doesn't refer to a directory: " + file);
        }
    }

    public static ConcurrentHashMap d(InputStream inputStream) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            f(dataInputStream, concurrentHashMap);
            concurrentHashMap.put("UTC", new SoftReference(DateTimeZone.f21387a));
            return concurrentHashMap;
        } finally {
            try {
                dataInputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void f(DataInputStream dataInputStream, ConcurrentHashMap concurrentHashMap) {
        int readUnsignedShort = dataInputStream.readUnsignedShort();
        String[] strArr = new String[readUnsignedShort];
        int i6 = 0;
        for (int i9 = 0; i9 < readUnsignedShort; i9++) {
            strArr[i9] = dataInputStream.readUTF().intern();
        }
        int readUnsignedShort2 = dataInputStream.readUnsignedShort();
        while (i6 < readUnsignedShort2) {
            try {
                concurrentHashMap.put(strArr[dataInputStream.readUnsignedShort()], strArr[dataInputStream.readUnsignedShort()]);
                i6++;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IOException("Corrupt zone info map");
            }
        }
    }

    public final DateTimeZone a(String str) {
        Object obj = this.f21642d.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof SoftReference) {
            DateTimeZone dateTimeZone = (DateTimeZone) ((SoftReference) obj).get();
            if (dateTimeZone != null) {
                return dateTimeZone;
            }
            return c(str);
        } else if (str.equals(obj)) {
            return c(str);
        } else {
            return a((String) obj);
        }
    }

    public final Set b() {
        return this.f21643e;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003a A[SYNTHETIC, Splitter:B:22:0x003a] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0040 A[SYNTHETIC, Splitter:B:27:0x0040] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.joda.time.DateTimeZone c(java.lang.String r6) {
        /*
            r5 = this;
            java.util.concurrent.ConcurrentHashMap r0 = r5.f21642d
            r1 = 0
            java.io.InputStream r2 = r5.e(r6)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            boolean r3 = r2 instanceof java.io.DataInput     // Catch:{ IOException -> 0x002c }
            if (r3 == 0) goto L_0x0013
            r3 = r2
            java.io.DataInput r3 = (java.io.DataInput) r3     // Catch:{ IOException -> 0x002c }
            org.joda.time.DateTimeZone r3 = org.joda.time.tz.d.a(r3, r6)     // Catch:{ IOException -> 0x002c }
            goto L_0x001c
        L_0x0013:
            java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch:{ IOException -> 0x002c }
            r3.<init>(r2)     // Catch:{ IOException -> 0x002c }
            org.joda.time.DateTimeZone r3 = org.joda.time.tz.d.a(r3, r6)     // Catch:{ IOException -> 0x002c }
        L_0x001c:
            java.lang.ref.SoftReference r4 = new java.lang.ref.SoftReference     // Catch:{ IOException -> 0x002c }
            r4.<init>(r3)     // Catch:{ IOException -> 0x002c }
            r0.put(r6, r4)     // Catch:{ IOException -> 0x002c }
            r2.close()     // Catch:{ IOException -> 0x0027 }
        L_0x0027:
            return r3
        L_0x0028:
            r1 = r2
            goto L_0x003e
        L_0x002a:
            r6 = move-exception
            goto L_0x0028
        L_0x002c:
            r3 = move-exception
            goto L_0x0032
        L_0x002e:
            r6 = move-exception
            goto L_0x003e
        L_0x0030:
            r3 = move-exception
            r2 = r1
        L_0x0032:
            r3.printStackTrace()     // Catch:{ all -> 0x002a }
            r0.remove(r6)     // Catch:{ all -> 0x002a }
            if (r2 == 0) goto L_0x003d
            r2.close()     // Catch:{ IOException -> 0x003d }
        L_0x003d:
            return r1
        L_0x003e:
            if (r1 == 0) goto L_0x0043
            r1.close()     // Catch:{ IOException -> 0x0043 }
        L_0x0043:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.tz.i.c(java.lang.String):org.joda.time.DateTimeZone");
    }

    public final InputStream e(String str) {
        String str2;
        File file = this.f21639a;
        if (file != null) {
            return new FileInputStream(new File(file, str));
        }
        String concat = this.f21640b.concat(str);
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new h(this, concat));
        if (inputStream != null) {
            return inputStream;
        }
        StringBuilder sb = new StringBuilder(40);
        sb.append("Resource not found: \"");
        sb.append(concat);
        sb.append("\" ClassLoader: ");
        ClassLoader classLoader = this.f21641c;
        if (classLoader != null) {
            str2 = classLoader.toString();
        } else {
            str2 = "system";
        }
        sb.append(str2);
        throw new IOException(sb.toString());
    }

    public i() {
        String concat = "org/joda/time/tz/data".concat("/");
        this.f21639a = null;
        this.f21640b = concat;
        this.f21641c = i.class.getClassLoader();
        ConcurrentHashMap d9 = d(e("ZoneInfoMap"));
        this.f21642d = d9;
        this.f21643e = Collections.unmodifiableSortedSet(new TreeSet(d9.keySet()));
    }
}
