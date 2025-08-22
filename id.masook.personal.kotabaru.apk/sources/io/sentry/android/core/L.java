package io.sentry.android.core;

import android.content.Context;
import com.facebook.stetho.common.Utf8Charset;
import io.sentry.C1245q;
import io.sentry.util.a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.concurrent.locks.ReentrantLock;
import w.C1807a;

public abstract class L {

    /* renamed from: a  reason: collision with root package name */
    public static String f18295a;

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f18296b = Charset.forName(Utf8Charset.NAME);

    /* renamed from: c  reason: collision with root package name */
    public static final a f18297c = new ReentrantLock();

    public static String a(Context context) {
        RandomAccessFile randomAccessFile;
        FileOutputStream fileOutputStream;
        C1245q a3 = f18297c.a();
        try {
            if (f18295a == null) {
                File file = new File(context.getFilesDir(), "INSTALLATION");
                boolean exists = file.exists();
                Charset charset = f18296b;
                if (!exists) {
                    fileOutputStream = new FileOutputStream(file);
                    String m4 = C1807a.m();
                    fileOutputStream.write(m4.getBytes(charset));
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    f18295a = m4;
                    a3.close();
                    return m4;
                }
                randomAccessFile = new RandomAccessFile(file, "r");
                byte[] bArr = new byte[((int) randomAccessFile.length())];
                randomAccessFile.readFully(bArr);
                String str = new String(bArr, charset);
                randomAccessFile.close();
                f18295a = str;
            }
            String str2 = f18295a;
            a3.close();
            return str2;
            throw th;
            throw th;
        } catch (Throwable th) {
            try {
                a3.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
