package F2;

import I2.D;
import I2.y;
import P2.a;
import P2.b;
import P3.d;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public abstract class m extends d implements y {

    /* renamed from: h  reason: collision with root package name */
    public final int f1163h;

    public m(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 2);
        boolean z9;
        if (bArr.length == 25) {
            z9 = true;
        } else {
            z9 = false;
        }
        D.b(z9);
        this.f1163h = Arrays.hashCode(bArr);
    }

    public static byte[] R(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e9) {
            throw new AssertionError(e9);
        }
    }

    public final boolean P(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            a c9 = c();
            parcel2.writeNoException();
            U2.a.c(parcel2, c9);
        } else if (i6 != 2) {
            return false;
        } else {
            parcel2.writeNoException();
            parcel2.writeInt(this.f1163h);
        }
        return true;
    }

    public abstract byte[] S();

    public final int b() {
        return this.f1163h;
    }

    public final a c() {
        return new b(S());
    }

    public final boolean equals(Object obj) {
        a c9;
        if (obj != null && (obj instanceof y)) {
            try {
                y yVar = (y) obj;
                if (yVar.b() == this.f1163h && (c9 = yVar.c()) != null) {
                    return Arrays.equals(S(), (byte[]) b.S(c9));
                }
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1163h;
    }
}
