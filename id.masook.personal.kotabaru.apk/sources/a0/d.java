package A0;

import A1.c;
import B8.g;
import android.content.SharedPreferences;
import id.masook.masookpersonal.BaseApplication;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import kotlin.jvm.internal.j;

public final class d implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final File f5a;

    /* renamed from: b  reason: collision with root package name */
    public final long f6b;

    /* renamed from: c  reason: collision with root package name */
    public final File f7c;

    /* renamed from: d  reason: collision with root package name */
    public final RandomAccessFile f8d;

    /* renamed from: e  reason: collision with root package name */
    public final FileChannel f9e;

    /* renamed from: f  reason: collision with root package name */
    public final FileLock f10f;

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0038, code lost:
        r3 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0036, code lost:
        r3 = e;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x0046 */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0038 A[Catch:{ IOException -> 0x003a, RuntimeException -> 0x0038, Error -> 0x0036 }, ExcHandler: RuntimeException (e java.lang.RuntimeException), Splitter:B:1:0x0023] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0036 A[Catch:{ IOException -> 0x003a, RuntimeException -> 0x0038, Error -> 0x0036 }, ExcHandler: Error (e java.lang.Error), Splitter:B:1:0x0023] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d(java.io.File r3, java.io.File r4) {
        /*
            r2 = this;
            r2.<init>()
            r3.getPath()
            r4.getPath()
            r2.f5a = r3
            r2.f7c = r4
            long r0 = b(r3)
            r2.f6b = r0
            java.io.File r3 = new java.io.File
            java.lang.String r0 = "MultiDex.lock"
            r3.<init>(r4, r0)
            java.io.RandomAccessFile r4 = new java.io.RandomAccessFile
            java.lang.String r0 = "rw"
            r4.<init>(r3, r0)
            r2.f8d = r4
            java.nio.channels.FileChannel r4 = r4.getChannel()     // Catch:{ IOException -> 0x003a, RuntimeException -> 0x0038, Error -> 0x0036 }
            r2.f9e = r4     // Catch:{ IOException -> 0x003a, RuntimeException -> 0x0038, Error -> 0x0036 }
            r3.getPath()     // Catch:{ IOException -> 0x0040, RuntimeException -> 0x003e, Error -> 0x003c }
            java.nio.channels.FileLock r4 = r4.lock()     // Catch:{ IOException -> 0x0040, RuntimeException -> 0x003e, Error -> 0x003c }
            r2.f10f = r4     // Catch:{ IOException -> 0x0040, RuntimeException -> 0x003e, Error -> 0x003c }
            r3.getPath()     // Catch:{ IOException -> 0x003a, RuntimeException -> 0x0038, Error -> 0x0036 }
            return
        L_0x0036:
            r3 = move-exception
            goto L_0x0047
        L_0x0038:
            r3 = move-exception
            goto L_0x0047
        L_0x003a:
            r3 = move-exception
            goto L_0x0047
        L_0x003c:
            r3 = move-exception
            goto L_0x0041
        L_0x003e:
            r3 = move-exception
            goto L_0x0041
        L_0x0040:
            r3 = move-exception
        L_0x0041:
            java.nio.channels.FileChannel r4 = r2.f9e     // Catch:{ IOException -> 0x003a, RuntimeException -> 0x0038, Error -> 0x0036 }
            r4.close()     // Catch:{ IOException -> 0x0046, RuntimeException -> 0x0038, Error -> 0x0036 }
        L_0x0046:
            throw r3     // Catch:{ IOException -> 0x003a, RuntimeException -> 0x0038, Error -> 0x0036 }
        L_0x0047:
            java.io.RandomAccessFile r4 = r2.f8d
            r4.close()     // Catch:{ IOException -> 0x004c }
        L_0x004c:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.d.<init>(java.io.File, java.io.File):void");
    }

    public static void a(ZipFile zipFile, ZipEntry zipEntry, c cVar, String str) {
        ZipOutputStream zipOutputStream;
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile(c.j("tmp-", str), ".zip", cVar.getParentFile());
        createTempFile.getPath();
        try {
            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            ZipEntry zipEntry2 = new ZipEntry("classes.dex");
            zipEntry2.setTime(zipEntry.getTime());
            zipOutputStream.putNextEntry(zipEntry2);
            byte[] bArr = new byte[16384];
            for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                zipOutputStream.write(bArr, 0, read);
            }
            zipOutputStream.closeEntry();
            zipOutputStream.close();
            if (createTempFile.setReadOnly()) {
                cVar.getPath();
                if (createTempFile.renameTo(cVar)) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                    createTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + cVar.getAbsolutePath() + "\"");
            }
            throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + cVar.getAbsolutePath() + "\")");
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
            createTempFile.delete();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public static long b(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            e f9 = g.f(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j = f9.f12b;
            randomAccessFile.seek(f9.f11a);
            byte[] bArr = new byte[16384];
            int read = randomAccessFile.read(bArr, 0, (int) Math.min(16384, j));
            while (true) {
                if (read == -1) {
                    break;
                }
                crc32.update(bArr, 0, read);
                j -= (long) read;
                if (j == 0) {
                    break;
                }
                read = randomAccessFile.read(bArr, 0, (int) Math.min(16384, j));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            if (value == -1) {
                return value - 1;
            }
            return value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public static void n(BaseApplication baseApplication, long j, long j5, ArrayList arrayList) {
        SharedPreferences.Editor edit = baseApplication.getSharedPreferences("multidex.version", 4).edit();
        edit.putLong("timestamp", j);
        edit.putLong("crc", j5);
        edit.putInt("dex.number", arrayList.size() + 1);
        Iterator it = arrayList.iterator();
        int i6 = 2;
        while (it.hasNext()) {
            c cVar = (c) it.next();
            edit.putLong(j.e(i6, "dex.crc."), cVar.f4a);
            edit.putLong("dex.time." + i6, cVar.lastModified());
            i6++;
        }
        edit.commit();
    }

    public final ArrayList c(BaseApplication baseApplication, boolean z9) {
        ArrayList arrayList;
        ArrayList e9;
        File file = this.f5a;
        file.getPath();
        if (this.f10f.isValid()) {
            if (!z9) {
                SharedPreferences sharedPreferences = baseApplication.getSharedPreferences("multidex.version", 4);
                long j = sharedPreferences.getLong("timestamp", -1);
                long lastModified = file.lastModified();
                if (lastModified == -1) {
                    lastModified--;
                }
                if (j == lastModified && sharedPreferences.getLong("crc", -1) == this.f6b) {
                    try {
                        arrayList = d(baseApplication);
                    } catch (IOException unused) {
                        e9 = e();
                        long lastModified2 = file.lastModified();
                        if (lastModified2 == -1) {
                            lastModified2--;
                        }
                        n(baseApplication, lastModified2, this.f6b, e9);
                    }
                    arrayList.size();
                    return arrayList;
                }
            }
            e9 = e();
            long lastModified3 = file.lastModified();
            if (lastModified3 == -1) {
                lastModified3--;
            }
            n(baseApplication, lastModified3, this.f6b, e9);
            arrayList = e9;
            arrayList.size();
            return arrayList;
        }
        throw new IllegalStateException("MultiDexExtractor was closed");
    }

    public final void close() {
        this.f10f.release();
        this.f9e.close();
        this.f8d.close();
    }

    public final ArrayList d(BaseApplication baseApplication) {
        String str = this.f5a.getName() + ".classes";
        SharedPreferences sharedPreferences = baseApplication.getSharedPreferences("multidex.version", 4);
        int i6 = sharedPreferences.getInt("dex.number", 1);
        ArrayList arrayList = new ArrayList(i6 - 1);
        int i9 = 2;
        while (i9 <= i6) {
            c cVar = new c(this.f7c, str + i9 + ".zip");
            if (cVar.isFile()) {
                cVar.f4a = b(cVar);
                long j = sharedPreferences.getLong("dex.crc." + i9, -1);
                long j5 = sharedPreferences.getLong("dex.time." + i9, -1);
                long lastModified = cVar.lastModified();
                if (j5 == lastModified && j == cVar.f4a) {
                    arrayList.add(cVar);
                    i9++;
                } else {
                    throw new IOException("Invalid extracted dex: " + cVar + " (key \"\"), expected modification time: " + j5 + ", modification time: " + lastModified + ", expected crc: " + j + ", file crc: " + cVar.f4a);
                }
            } else {
                throw new IOException("Missing extracted secondary dex file '" + cVar.getPath() + "'");
            }
        }
        return arrayList;
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [java.io.FileFilter, java.lang.Object] */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:23|24) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r10.getAbsolutePath();
        r11 = false;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x00a1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList e() {
        /*
            r13 = this;
            java.lang.String r0 = ".dex"
            java.lang.String r1 = "classes"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.io.File r3 = r13.f5a
            java.lang.String r4 = r3.getName()
            r2.append(r4)
            java.lang.String r4 = ".classes"
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            A0.b r4 = new A0.b
            r4.<init>()
            java.io.File r5 = r13.f7c
            java.io.File[] r4 = r5.listFiles(r4)
            r6 = 0
            if (r4 != 0) goto L_0x002d
            r5.getPath()
            goto L_0x0049
        L_0x002d:
            int r7 = r4.length
            r8 = 0
        L_0x002f:
            if (r8 >= r7) goto L_0x0049
            r9 = r4[r8]
            r9.getPath()
            r9.length()
            boolean r10 = r9.delete()
            if (r10 != 0) goto L_0x0043
            r9.getPath()
            goto L_0x0046
        L_0x0043:
            r9.getPath()
        L_0x0046:
            int r8 = r8 + 1
            goto L_0x002f
        L_0x0049:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.zip.ZipFile r7 = new java.util.zip.ZipFile
            r7.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x009f }
            r3.<init>()     // Catch:{ all -> 0x009f }
            r3.append(r1)     // Catch:{ all -> 0x009f }
            r8 = 2
            r3.append(r8)     // Catch:{ all -> 0x009f }
            r3.append(r0)     // Catch:{ all -> 0x009f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x009f }
            java.util.zip.ZipEntry r3 = r7.getEntry(r3)     // Catch:{ all -> 0x009f }
        L_0x006a:
            if (r3 == 0) goto L_0x00fd
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x009f }
            r9.<init>()     // Catch:{ all -> 0x009f }
            r9.append(r2)     // Catch:{ all -> 0x009f }
            r9.append(r8)     // Catch:{ all -> 0x009f }
            java.lang.String r10 = ".zip"
            r9.append(r10)     // Catch:{ all -> 0x009f }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x009f }
            A0.c r10 = new A0.c     // Catch:{ all -> 0x009f }
            r10.<init>(r5, r9)     // Catch:{ all -> 0x009f }
            r4.add(r10)     // Catch:{ all -> 0x009f }
            r10.toString()     // Catch:{ all -> 0x009f }
            r9 = 0
            r11 = 0
        L_0x008d:
            r12 = 3
            if (r9 >= r12) goto L_0x00ba
            if (r11 != 0) goto L_0x00ba
            int r9 = r9 + 1
            a(r7, r3, r10, r2)     // Catch:{ all -> 0x009f }
            long r11 = b(r10)     // Catch:{ IOException -> 0x00a1 }
            r10.f4a = r11     // Catch:{ IOException -> 0x00a1 }
            r11 = 1
            goto L_0x00a5
        L_0x009f:
            r0 = move-exception
            goto L_0x0101
        L_0x00a1:
            r10.getAbsolutePath()     // Catch:{ all -> 0x009f }
            r11 = 0
        L_0x00a5:
            r10.getAbsolutePath()     // Catch:{ all -> 0x009f }
            r10.length()     // Catch:{ all -> 0x009f }
            if (r11 != 0) goto L_0x008d
            r10.delete()     // Catch:{ all -> 0x009f }
            boolean r12 = r10.exists()     // Catch:{ all -> 0x009f }
            if (r12 == 0) goto L_0x008d
            r10.getPath()     // Catch:{ all -> 0x009f }
            goto L_0x008d
        L_0x00ba:
            if (r11 == 0) goto L_0x00d5
            int r8 = r8 + 1
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x009f }
            r3.<init>()     // Catch:{ all -> 0x009f }
            r3.append(r1)     // Catch:{ all -> 0x009f }
            r3.append(r8)     // Catch:{ all -> 0x009f }
            r3.append(r0)     // Catch:{ all -> 0x009f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x009f }
            java.util.zip.ZipEntry r3 = r7.getEntry(r3)     // Catch:{ all -> 0x009f }
            goto L_0x006a
        L_0x00d5:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x009f }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x009f }
            r1.<init>()     // Catch:{ all -> 0x009f }
            java.lang.String r2 = "Could not create zip file "
            r1.append(r2)     // Catch:{ all -> 0x009f }
            java.lang.String r2 = r10.getAbsolutePath()     // Catch:{ all -> 0x009f }
            r1.append(r2)     // Catch:{ all -> 0x009f }
            java.lang.String r2 = " for secondary dex ("
            r1.append(r2)     // Catch:{ all -> 0x009f }
            r1.append(r8)     // Catch:{ all -> 0x009f }
            java.lang.String r2 = ")"
            r1.append(r2)     // Catch:{ all -> 0x009f }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x009f }
            r0.<init>(r1)     // Catch:{ all -> 0x009f }
            throw r0     // Catch:{ all -> 0x009f }
        L_0x00fd:
            r7.close()     // Catch:{ IOException -> 0x0100 }
        L_0x0100:
            return r4
        L_0x0101:
            r7.close()     // Catch:{ IOException -> 0x0104 }
        L_0x0104:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: A0.d.e():java.util.ArrayList");
    }
}
