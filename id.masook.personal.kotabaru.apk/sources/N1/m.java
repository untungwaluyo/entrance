package N1;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.g;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;

public final class m implements e {

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f4228d = {"_data"};

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4229a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4230b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4231c;

    public /* synthetic */ m(Object obj, Object obj2, int i6) {
        this.f4229a = i6;
        this.f4230b = obj;
        this.f4231c = obj2;
    }

    public final Class a() {
        switch (this.f4229a) {
            case 0:
                return File.class;
            default:
                return ((C0146c) this.f4231c).b();
        }
    }

    public final void b() {
        int i6 = this.f4229a;
    }

    public final void cancel() {
        int i6 = this.f4229a;
    }

    public final int f() {
        switch (this.f4229a) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }

    public final void g(g gVar, d dVar) {
        Object obj;
        switch (this.f4229a) {
            case 0:
                Cursor query = ((Context) this.f4230b).getContentResolver().query((Uri) this.f4231c, f4228d, (String) null, (String[]) null, (String) null);
                String str = null;
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            str = query.getString(query.getColumnIndexOrThrow("_data"));
                        }
                    } finally {
                        query.close();
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    dVar.c(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f4231c)));
                    return;
                }
                dVar.d(new File(str));
                return;
            default:
                byte[] bArr = (byte[]) this.f4230b;
                switch (((C0146c) this.f4231c).f4204a) {
                    case 0:
                        obj = ByteBuffer.wrap(bArr);
                        break;
                    default:
                        obj = new ByteArrayInputStream(bArr);
                        break;
                }
                dVar.d(obj);
                return;
        }
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void h() {
    }
}
