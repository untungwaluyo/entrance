package F2;

import I2.D;
import M2.b;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

public final /* synthetic */ class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f1158a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f1159b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n f1160c;

    public /* synthetic */ k(boolean z9, String str, n nVar) {
        this.f1158a = z9;
        this.f1159b = str;
        this.f1160c = nVar;
    }

    public final Object call() {
        String str;
        MessageDigest messageDigest;
        n nVar = this.f1160c;
        boolean z9 = this.f1158a;
        String str2 = this.f1159b;
        if (z9 || !p.b(str2, nVar, true, false).f1177a) {
            str = "not allowed";
        } else {
            str = "debug cert rejected";
        }
        int i6 = 0;
        while (true) {
            if (i6 >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    break;
                }
                i6++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        D.g(messageDigest);
        byte[] digest = messageDigest.digest(nVar.f1164i);
        int length = digest.length;
        char[] cArr = new char[(length + length)];
        int i9 = 0;
        for (byte b9 : digest) {
            char[] cArr2 = b.f3914b;
            cArr[i9] = cArr2[(b9 & 255) >>> 4];
            cArr[i9 + 1] = cArr2[b9 & 15];
            i9 += 2;
        }
        return str + ": pkg=" + str2 + ", sha256=" + new String(cArr) + ", atk=" + z9 + ", ver=12451000.false";
    }
}
