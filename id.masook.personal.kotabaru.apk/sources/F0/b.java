package F0;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f1045a;

    /* renamed from: b  reason: collision with root package name */
    public final d f1046b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f1047c;

    /* renamed from: d  reason: collision with root package name */
    public final File f1048d;

    /* renamed from: e  reason: collision with root package name */
    public final String f1049e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1050f = false;

    /* renamed from: g  reason: collision with root package name */
    public c[] f1051g;

    /* renamed from: h  reason: collision with root package name */
    public byte[] f1052h;

    public b(AssetManager assetManager, Executor executor, d dVar, String str, File file) {
        this.f1045a = executor;
        this.f1046b = dVar;
        this.f1049e = str;
        this.f1048d = file;
        int i6 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i6 >= 24) {
            if (i6 < 31) {
                switch (i6) {
                    case 24:
                    case 25:
                        bArr = e.f1069h;
                        break;
                    case 26:
                        bArr = e.f1068g;
                        break;
                    case 27:
                        bArr = e.f1067f;
                        break;
                    case 28:
                    case 29:
                    case 30:
                        bArr = e.f1066e;
                        break;
                }
            } else {
                bArr = e.f1065d;
            }
        }
        this.f1047c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e9) {
            String message = e9.getMessage();
            if (message != null) {
                message.contains("compressed");
            }
            return null;
        }
    }

    public final void b(int i6, Serializable serializable) {
        this.f1045a.execute(new a(i6, 0, this, serializable));
    }
}
