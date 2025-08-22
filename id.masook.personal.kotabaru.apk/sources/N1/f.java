package N1;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.g;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import com.google.android.gms.internal.measurement.C0540e2;
import java.io.IOException;
import java.io.InputStream;

public final class f implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Resources.Theme f4209a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources f4210b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4211c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4212d;

    /* renamed from: e  reason: collision with root package name */
    public Object f4213e;

    public f(Resources.Theme theme, Resources resources, C0148e eVar, int i6) {
        this.f4209a = theme;
        this.f4210b = resources;
        this.f4211c = eVar;
        this.f4212d = i6;
    }

    public final Class a() {
        switch (((C0148e) this.f4211c).f4207a) {
            case 0:
                return AssetFileDescriptor.class;
            case 1:
                return Drawable.class;
            default:
                return InputStream.class;
        }
    }

    public final void b() {
        Object obj = this.f4213e;
        if (obj != null) {
            try {
                switch (((C0148e) this.f4211c).f4207a) {
                    case 0:
                        ((AssetFileDescriptor) obj).close();
                        return;
                    case 1:
                        Drawable drawable = (Drawable) obj;
                        return;
                    default:
                        ((InputStream) obj).close();
                        return;
                }
            } catch (IOException unused) {
            }
        }
    }

    public final int f() {
        return 1;
    }

    public final void g(g gVar, d dVar) {
        Object obj;
        try {
            Object obj2 = this.f4211c;
            Resources.Theme theme = this.f4209a;
            Resources resources = this.f4210b;
            int i6 = this.f4212d;
            C0148e eVar = (C0148e) obj2;
            switch (eVar.f4207a) {
                case 0:
                    obj = resources.openRawResourceFd(i6);
                    break;
                case 1:
                    Context context = eVar.f4208b;
                    obj = C0540e2.q(context, context, i6, theme);
                    break;
                default:
                    obj = resources.openRawResource(i6);
                    break;
            }
            this.f4213e = obj;
            dVar.d(obj);
        } catch (Resources.NotFoundException e9) {
            dVar.c(e9);
        }
    }

    public final void cancel() {
    }
}
