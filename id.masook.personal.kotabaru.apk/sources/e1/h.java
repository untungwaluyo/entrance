package E1;

import com.facebook.stetho.common.Utf8Charset;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f936a = Charset.forName("US-ASCII");

    static {
        Charset.forName(Utf8Charset.NAME);
    }

    public static void a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            int length = listFiles.length;
            int i6 = 0;
            while (i6 < length) {
                File file2 = listFiles[i6];
                if (file2.isDirectory()) {
                    a(file2);
                }
                if (file2.delete()) {
                    i6++;
                } else {
                    throw new IOException("failed to delete file: " + file2);
                }
            }
            return;
        }
        throw new IOException("not a readable directory: " + file);
    }
}
