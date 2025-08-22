package com.facebook.stetho.dumpapp.plugins;

import android.content.Context;
import android.os.Debug;
import com.facebook.stetho.dumpapp.DumpException;
import com.facebook.stetho.dumpapp.DumpUsageException;
import com.facebook.stetho.dumpapp.DumperContext;
import com.facebook.stetho.dumpapp.DumperPlugin;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;

public class HprofDumperPlugin implements DumperPlugin {
    private static final String NAME = "hprof";
    private final Context mContext;

    public HprofDumperPlugin(Context context) {
        this.mContext = context;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x002d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void handlePipeOutput(java.io.OutputStream r5) {
        /*
            r4 = this;
            java.lang.String r0 = "Failure copying "
            android.content.Context r1 = r4.mContext
            java.lang.String r2 = "hprof-dump.hprof"
            java.io.File r1 = r1.getFileStreamPath(r2)
            r4.writeHprof(r1)     // Catch:{ all -> 0x0026 }
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ IOException -> 0x002d }
            r2.<init>(r1)     // Catch:{ IOException -> 0x002d }
            r3 = 2048(0x800, float:2.87E-42)
            byte[] r3 = new byte[r3]     // Catch:{ all -> 0x0028 }
            com.facebook.stetho.common.Util.copy(r2, r5, r3)     // Catch:{ all -> 0x0028 }
            r2.close()     // Catch:{ IOException -> 0x002d }
            boolean r5 = r1.exists()
            if (r5 == 0) goto L_0x0025
            r1.delete()
        L_0x0025:
            return
        L_0x0026:
            r5 = move-exception
            goto L_0x0044
        L_0x0028:
            r5 = move-exception
            r2.close()     // Catch:{ IOException -> 0x002d }
            throw r5     // Catch:{ IOException -> 0x002d }
        L_0x002d:
            com.facebook.stetho.dumpapp.DumpException r5 = new com.facebook.stetho.dumpapp.DumpException     // Catch:{ all -> 0x0026 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0026 }
            r2.<init>(r0)     // Catch:{ all -> 0x0026 }
            r2.append(r1)     // Catch:{ all -> 0x0026 }
            java.lang.String r0 = " to dumper output"
            r2.append(r0)     // Catch:{ all -> 0x0026 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0026 }
            r5.<init>(r0)     // Catch:{ all -> 0x0026 }
            throw r5     // Catch:{ all -> 0x0026 }
        L_0x0044:
            boolean r0 = r1.exists()
            if (r0 == 0) goto L_0x004d
            r1.delete()
        L_0x004d:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.dumpapp.plugins.HprofDumperPlugin.handlePipeOutput(java.io.OutputStream):void");
    }

    private static void truncateAndDeleteFile(File file) {
        new FileOutputStream(file).close();
        if (!file.delete()) {
            throw new IOException("Failed to delete " + file);
        }
    }

    private void usage(PrintStream printStream) {
        printStream.println("Usage: dumpapp hprof [ path ]");
        printStream.println("Dump HPROF memory usage data from the running application.");
        printStream.println();
        printStream.println("Where path can be any of:");
        printStream.println("  -           Output directly to stdout");
        printStream.println("  <path>      Full path to a writable file on the device");
        printStream.println("  <filename>  Relative filename that will be stored in the app internal storage");
        throw new DumpUsageException("Missing path");
    }

    private void writeHprof(File file) {
        try {
            truncateAndDeleteFile(file);
            Debug.dumpHprofData(file.getAbsolutePath());
        } catch (IOException e9) {
            throw new DumpException("Failure writing to " + file + ": " + e9.getMessage());
        }
    }

    public void dump(DumperContext dumperContext) {
        String str;
        PrintStream stdout = dumperContext.getStdout();
        Iterator<String> it = dumperContext.getArgsAsList().iterator();
        if (it.hasNext()) {
            str = it.next();
        } else {
            str = null;
        }
        if (str == null) {
            usage(stdout);
        } else if ("-".equals(str)) {
            handlePipeOutput(stdout);
        } else {
            File file = new File(str);
            if (!file.isAbsolute()) {
                file = this.mContext.getFileStreamPath(str);
            }
            writeHprof(file);
            stdout.println("Wrote to " + file);
        }
    }

    public String getName() {
        return NAME;
    }
}
