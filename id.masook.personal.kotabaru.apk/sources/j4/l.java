package j4;

import com.facebook.stetho.common.Utf8Charset;
import h4.g;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Objects;

public final class l implements C1293c {

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f19698c = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final File f19699a;

    /* renamed from: b  reason: collision with root package name */
    public k f19700b;

    public l(File file) {
        this.f19699a = file;
    }

    public final void b() {
        g.b(this.f19700b);
        this.f19700b = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String c() {
        /*
            r6 = this;
            java.io.File r0 = r6.f19699a
            boolean r1 = r0.exists()
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L_0x000c
        L_0x000a:
            r4 = r2
            goto L_0x003b
        L_0x000c:
            j4.k r1 = r6.f19700b
            if (r1 != 0) goto L_0x001b
            j4.k r1 = new j4.k     // Catch:{ IOException -> 0x0018 }
            r1.<init>(r0)     // Catch:{ IOException -> 0x0018 }
            r6.f19700b = r1     // Catch:{ IOException -> 0x0018 }
            goto L_0x001b
        L_0x0018:
            java.util.Objects.toString(r0)
        L_0x001b:
            j4.k r0 = r6.f19700b
            if (r0 != 0) goto L_0x0020
            goto L_0x000a
        L_0x0020:
            int[] r1 = new int[]{r3}
            int r0 = r0.y()
            byte[] r0 = new byte[r0]
            j4.k r4 = r6.f19700b     // Catch:{ IOException -> 0x0034 }
            j4.e r5 = new j4.e     // Catch:{ IOException -> 0x0034 }
            r5.<init>(r0, r1)     // Catch:{ IOException -> 0x0034 }
            r4.o(r5)     // Catch:{ IOException -> 0x0034 }
        L_0x0034:
            B1.j r4 = new B1.j
            r1 = r1[r3]
            r4.<init>((java.lang.Object) r0, (int) r1)
        L_0x003b:
            if (r4 != 0) goto L_0x003f
            r1 = r2
            goto L_0x004a
        L_0x003f:
            int r0 = r4.f359a
            byte[] r1 = new byte[r0]
            java.lang.Object r4 = r4.f360b
            byte[] r4 = (byte[]) r4
            java.lang.System.arraycopy(r4, r3, r1, r3, r0)
        L_0x004a:
            if (r1 == 0) goto L_0x0053
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r0 = f19698c
            r2.<init>(r1, r0)
        L_0x0053:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: j4.l.c():java.lang.String");
    }

    public final void d(long j, String str) {
        File file = this.f19699a;
        if (this.f19700b == null) {
            try {
                this.f19700b = new k(file);
            } catch (IOException unused) {
                Objects.toString(file);
            }
        }
        if (this.f19700b != null) {
            if (str == null) {
                str = "null";
            }
            try {
                if (str.length() > 16384) {
                    str = "..." + str.substring(str.length() - 16384);
                }
                this.f19700b.b(String.format(Locale.US, "%d %s%n", new Object[]{Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")}).getBytes(f19698c));
                while (!this.f19700b.p() && this.f19700b.y() > 65536) {
                    this.f19700b.u();
                }
            } catch (IOException unused2) {
            }
        }
    }
}
