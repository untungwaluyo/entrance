package com.facebook.stetho.common;

import java.io.FileInputStream;

public class ProcessUtil {
    private static final int CMDLINE_BUFFER_SIZE = 64;
    private static String sProcessName;
    private static boolean sProcessNameRead;

    /* JADX WARNING: Can't wrap try/catch for region: R(6:2|3|(3:5|6|7)|9|10|11) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0013 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized java.lang.String getProcessName() {
        /*
            java.lang.Class<com.facebook.stetho.common.ProcessUtil> r0 = com.facebook.stetho.common.ProcessUtil.class
            monitor-enter(r0)
            boolean r1 = sProcessNameRead     // Catch:{ all -> 0x0011 }
            if (r1 != 0) goto L_0x0013
            r1 = 1
            sProcessNameRead = r1     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = readProcessName()     // Catch:{ IOException -> 0x0013 }
            sProcessName = r1     // Catch:{ IOException -> 0x0013 }
            goto L_0x0013
        L_0x0011:
            r1 = move-exception
            goto L_0x0017
        L_0x0013:
            java.lang.String r1 = sProcessName     // Catch:{ all -> 0x0011 }
            monitor-exit(r0)
            return r1
        L_0x0017:
            monitor-exit(r0)     // Catch:{ all -> 0x0011 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.common.ProcessUtil.getProcessName():java.lang.String");
    }

    private static int indexOf(byte[] bArr, int i6, int i9, byte b9) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == b9) {
                return i10;
            }
        }
        return -1;
    }

    private static String readProcessName() {
        byte[] bArr = new byte[CMDLINE_BUFFER_SIZE];
        FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline");
        boolean z9 = false;
        try {
            int read = fileInputStream.read(bArr);
            try {
                int indexOf = indexOf(bArr, 0, read, (byte) 0);
                if (indexOf > 0) {
                    read = indexOf;
                }
                String str = new String(bArr, 0, read);
                Util.close(fileInputStream, false);
                return str;
            } catch (Throwable th) {
                th = th;
                z9 = true;
                Util.close(fileInputStream, true ^ z9);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            Util.close(fileInputStream, true ^ z9);
            throw th;
        }
    }
}
