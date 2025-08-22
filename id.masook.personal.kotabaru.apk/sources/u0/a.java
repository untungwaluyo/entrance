package U0;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class a {

    /* renamed from: e  reason: collision with root package name */
    public static final HashMap f5517e = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5518a;

    /* renamed from: b  reason: collision with root package name */
    public final File f5519b;

    /* renamed from: c  reason: collision with root package name */
    public final Lock f5520c;

    /* renamed from: d  reason: collision with root package name */
    public FileChannel f5521d;

    public a(String str, File file, boolean z9) {
        File file2;
        Lock lock;
        this.f5518a = z9;
        if (file != null) {
            file2 = new File(file, str.concat(".lck"));
        } else {
            file2 = null;
        }
        this.f5519b = file2;
        HashMap hashMap = f5517e;
        synchronized (hashMap) {
            try {
                Object obj = hashMap.get(str);
                if (obj == null) {
                    obj = new ReentrantLock();
                    hashMap.put(str, obj);
                }
                lock = (Lock) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5520c = lock;
    }

    public final void a(boolean z9) {
        this.f5520c.lock();
        if (z9) {
            File file = this.f5519b;
            if (file != null) {
                try {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileChannel channel = new FileOutputStream(file).getChannel();
                    channel.lock();
                    this.f5521d = channel;
                } catch (IOException unused) {
                    this.f5521d = null;
                }
            } else {
                throw new IOException("No lock directory was provided.");
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f5521d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f5520c.unlock();
    }
}
