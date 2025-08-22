package F0;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f1075a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1076b;

    /* renamed from: c  reason: collision with root package name */
    public final long f1077c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1078d;

    public i(int i6, int i9, long j, long j5) {
        this.f1075a = i6;
        this.f1076b = i9;
        this.f1077c = j;
        this.f1078d = j5;
    }

    public static i a(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            i iVar = new i(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return iVar;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f1075a);
            dataOutputStream.writeInt(this.f1076b);
            dataOutputStream.writeLong(this.f1077c);
            dataOutputStream.writeLong(this.f1078d);
            dataOutputStream.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f1076b == iVar.f1076b && this.f1077c == iVar.f1077c && this.f1075a == iVar.f1075a && this.f1078d == iVar.f1078d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.f1076b), Long.valueOf(this.f1077c), Integer.valueOf(this.f1075a), Long.valueOf(this.f1078d)});
    }
}
