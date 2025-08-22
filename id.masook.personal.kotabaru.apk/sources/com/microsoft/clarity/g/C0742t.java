package com.microsoft.clarity.g;

import I7.m;
import android.content.Context;
import android.os.Environment;
import com.microsoft.clarity.q.e;
import java.io.File;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.g.t  reason: case insensitive filesystem */
public final class C0742t {
    public C0742t(Context context, e eVar) {
        String str;
        k.f(context, "context");
        k.f(eVar, "deviceUtils");
        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
        char c9 = File.separatorChar;
        String i02 = m.i0(String.valueOf(c9), 62, new String[]{"microsoft_clarity", "frame_snapshots"});
        if (path == null) {
            str = context.getCacheDir().toString();
            k.e(str, "context.cacheDir.toString()");
        } else {
            str = path;
        }
        m.i0(String.valueOf(c9), 62, new String[]{str, i02});
        String i03 = m.i0(String.valueOf(c9), 62, new String[]{"microsoft_clarity", "metadata"});
        if (path == null) {
            path = context.getCacheDir().toString();
            k.e(path, "context.cacheDir.toString()");
        }
        m.i0(String.valueOf(c9), 62, new String[]{path, i03});
    }
}
