package I8;

import C.f;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import kotlin.jvm.internal.k;
import z4.d;

public final class w extends v {
    public static Long t(FileTime fileTime) {
        long a3 = fileTime.toMillis();
        Long valueOf = Long.valueOf(a3);
        if (a3 != 0) {
            return valueOf;
        }
        return null;
    }

    public final f n(y yVar) {
        Path path;
        y yVar2;
        Long l5;
        Long l7;
        k.f(yVar, "path");
        Path g5 = yVar.g();
        Long l8 = null;
        try {
            BasicFileAttributes readAttributes = Files.readAttributes(g5, BasicFileAttributes.class, new LinkOption[]{LinkOption.NOFOLLOW_LINKS});
            if (readAttributes.isSymbolicLink()) {
                path = Files.readSymbolicLink(g5);
            } else {
                path = null;
            }
            boolean isRegularFile = readAttributes.isRegularFile();
            boolean isDirectory = readAttributes.isDirectory();
            if (path != null) {
                String str = y.f2924b;
                yVar2 = d.g(path.toString(), false);
            } else {
                yVar2 = null;
            }
            Long valueOf = Long.valueOf(readAttributes.size());
            FileTime creationTime = readAttributes.creationTime();
            if (creationTime != null) {
                l5 = t(creationTime);
            } else {
                l5 = null;
            }
            FileTime lastModifiedTime = readAttributes.lastModifiedTime();
            if (lastModifiedTime != null) {
                l7 = t(lastModifiedTime);
            } else {
                l7 = null;
            }
            FileTime lastAccessTime = readAttributes.lastAccessTime();
            if (lastAccessTime != null) {
                l8 = t(lastAccessTime);
            }
            return new f(isRegularFile, isDirectory, yVar2, valueOf, l5, l7, l8);
        } catch (FileSystemException | NoSuchFileException unused) {
            return null;
        }
    }

    public final void p(y yVar, y yVar2) {
        k.f(yVar, "source");
        k.f(yVar2, "target");
        try {
            Files.move(yVar.g(), yVar2.g(), new CopyOption[]{StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING});
        } catch (NoSuchFileException e9) {
            throw new FileNotFoundException(e9.getMessage());
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        }
    }

    public final String toString() {
        return "NioSystemFileSystem";
    }
}
