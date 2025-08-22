package androidx.startup;

import B8.g;
import V0.a;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Trace;

public class InitializationProvider extends ContentProvider {
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    public final String getType(Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    public final boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            throw new RuntimeException("Context cannot be null");
        } else if (context.getApplicationContext() == null) {
            return true;
        } else {
            a c9 = a.c(context);
            Class<?> cls = getClass();
            Context context2 = c9.f5896c;
            try {
                Trace.beginSection(g.y("Startup"));
                c9.a(context2.getPackageManager().getProviderInfo(new ComponentName(context2, cls), 128).metaData);
                Trace.endSection();
                return true;
            } catch (PackageManager.NameNotFoundException e9) {
                throw new RuntimeException(e9);
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }
}
