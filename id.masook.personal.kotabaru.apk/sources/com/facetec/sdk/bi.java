package com.facetec.sdk;

import android.content.Context;
import android.support.v4.media.session.h;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

final class bi {

    /* renamed from: a  reason: collision with root package name */
    public static int f10097a;

    /* renamed from: b  reason: collision with root package name */
    public static int f10098b;

    private static void b(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (IOException e9) {
            throw e9;
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    private static byte[] c(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return c(fileInputStream);
        } finally {
            fileInputStream.close();
        }
    }

    public static byte[] d(File file, byte[] bArr) {
        return new af(bArr).a(c(file));
    }

    public static byte[] e(Context context, String str) {
        FileInputStream openFileInput = context.openFileInput(str);
        try {
            byte[] c9 = c(openFileInput);
            if (openFileInput != null) {
                openFileInput.close();
            }
            return c9;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    private static byte[] c(FileInputStream fileInputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[((int) fileInputStream.getChannel().size())];
        while (fileInputStream.available() > 0) {
            byteArrayOutputStream.write(bArr, 0, fileInputStream.read(bArr));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static void e(Context context, String str, byte[] bArr, byte[] bArr2) {
        c(context, str, new af(bArr).d(bArr2));
    }

    public static void b(File file, byte[] bArr, byte[] bArr2) {
        b(file, new af(bArr).d(bArr2));
    }

    public static void c(Context context, String str, byte[] bArr) {
        FileOutputStream openFileOutput = context.openFileOutput(str, 0);
        openFileOutput.write(bArr);
        openFileOutput.close();
    }

    public static int c() {
        int i6 = f10097a;
        int i9 = i6 % 8852062;
        f10097a = i6 + 1;
        if (i9 != 0) {
            return f10098b;
        }
        int i10 = h.i(1537041803);
        f10098b = i10;
        return i10;
    }
}
