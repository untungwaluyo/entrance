package io.sentry.cache;

import com.facebook.stetho.common.Utf8Charset;
import io.sentry.S1;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.m2;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f18852a = Charset.forName(Utf8Charset.NAME);

    public static void a(SentryAndroidOptions sentryAndroidOptions, String str, String str2) {
        File b9 = b(sentryAndroidOptions, str);
        if (b9 == null) {
            sentryAndroidOptions.getLogger().h(S1.INFO, "Cache dir is not set, cannot delete from scope cache", new Object[0]);
            return;
        }
        File file = new File(b9, str2);
        sentryAndroidOptions.getLogger().h(S1.DEBUG, "Deleting %s from scope cache", str2);
        if (!file.delete()) {
            sentryAndroidOptions.getLogger().h(S1.INFO, "Failed to delete: %s", file.getAbsolutePath());
        }
    }

    public static File b(m2 m2Var, String str) {
        String cacheDirPath = m2Var.getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        File file = new File(cacheDirPath, str);
        file.mkdirs();
        return file;
    }

    public static Object c(m2 m2Var, String str, String str2, Class cls) {
        BufferedReader bufferedReader;
        File b9 = b(m2Var, str);
        if (b9 == null) {
            m2Var.getLogger().h(S1.INFO, "Cache dir is not set, cannot read from scope cache", new Object[0]);
            return null;
        }
        File file = new File(b9, str2);
        if (file.exists()) {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f18852a));
                Object a3 = m2Var.getSerializer().a(bufferedReader, cls);
                bufferedReader.close();
                return a3;
            } catch (Throwable th) {
                m2Var.getLogger().m(S1.ERROR, th, "Error reading entity from scope cache: %s", str2);
            }
        } else {
            m2Var.getLogger().h(S1.DEBUG, "No entry stored for %s", str2);
            return null;
        }
        throw th;
    }

    public static void d(m2 m2Var, Object obj, String str, String str2) {
        FileOutputStream fileOutputStream;
        BufferedWriter bufferedWriter;
        File b9 = b(m2Var, str);
        if (b9 == null) {
            m2Var.getLogger().h(S1.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
            return;
        }
        try {
            fileOutputStream = new FileOutputStream(new File(b9, str2));
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f18852a));
            m2Var.getSerializer().e(obj, bufferedWriter);
            bufferedWriter.close();
            fileOutputStream.close();
            return;
        } catch (Throwable th) {
            m2Var.getLogger().m(S1.ERROR, th, "Error persisting entity: %s", str2);
            return;
        }
        throw th;
        throw th;
    }
}
