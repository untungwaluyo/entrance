package I8;

import C.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import kotlin.jvm.internal.k;

public class v extends o {
    public final void b(y yVar) {
        k.f(yVar, "dir");
        if (!yVar.f().mkdir()) {
            f n5 = n(yVar);
            if (n5 == null || !n5.f470c) {
                throw new IOException("failed to create directory: " + yVar);
            }
        }
    }

    public final void c(y yVar) {
        k.f(yVar, "path");
        if (!Thread.interrupted()) {
            File f9 = yVar.f();
            if (!f9.delete() && f9.exists()) {
                throw new IOException("failed to delete " + yVar);
            }
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    public f n(y yVar) {
        k.f(yVar, "path");
        File f9 = yVar.f();
        boolean isFile = f9.isFile();
        boolean isDirectory = f9.isDirectory();
        long lastModified = f9.lastModified();
        long length = f9.length();
        if (!isFile && !isDirectory && lastModified == 0 && length == 0 && !f9.exists()) {
            return null;
        }
        return new f(isFile, isDirectory, (y) null, Long.valueOf(length), (Long) null, Long.valueOf(lastModified), (Long) null);
    }

    public final u o(y yVar) {
        return new u(false, new RandomAccessFile(yVar.f(), "r"));
    }

    public void p(y yVar, y yVar2) {
        k.f(yVar, "source");
        k.f(yVar2, "target");
        if (!yVar.f().renameTo(yVar2.f())) {
            throw new IOException("failed to move " + yVar + " to " + yVar2);
        }
    }

    public final G r(y yVar) {
        k.f(yVar, "file");
        return new C0104d((InputStream) new FileInputStream(yVar.f()), (I) I.f2865d);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
