package q0;

import android.system.Os;
import java.io.FileDescriptor;

public abstract class i {
    public static void a(FileDescriptor fileDescriptor) {
        Os.close(fileDescriptor);
    }

    public static FileDescriptor b(FileDescriptor fileDescriptor) {
        return Os.dup(fileDescriptor);
    }

    public static long c(FileDescriptor fileDescriptor, long j, int i6) {
        return Os.lseek(fileDescriptor, j, i6);
    }
}
