package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.g;
import java.io.FileNotFoundException;
import java.io.IOException;

public abstract class b implements e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9275a;

    /* renamed from: b  reason: collision with root package name */
    public Object f9276b;

    /* renamed from: c  reason: collision with root package name */
    public final Comparable f9277c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f9278d;

    public /* synthetic */ b(int i6, Comparable comparable, Object obj) {
        this.f9275a = i6;
        this.f9278d = obj;
        this.f9277c = comparable;
    }

    public final void b() {
        switch (this.f9275a) {
            case 0:
                Object obj = this.f9276b;
                if (obj != null) {
                    try {
                        e(obj);
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                } else {
                    return;
                }
            default:
                Object obj2 = this.f9276b;
                if (obj2 != null) {
                    try {
                        e(obj2);
                        return;
                    } catch (IOException unused2) {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public final void cancel() {
        int i6 = this.f9275a;
    }

    public abstract void e(Object obj);

    public final int f() {
        switch (this.f9275a) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }

    public final void g(g gVar, d dVar) {
        switch (this.f9275a) {
            case 0:
                try {
                    Object i6 = i((AssetManager) this.f9278d, (String) this.f9277c);
                    this.f9276b = i6;
                    dVar.d(i6);
                    return;
                } catch (IOException e9) {
                    Log.isLoggable("AssetPathFetcher", 3);
                    dVar.c(e9);
                    return;
                }
            default:
                try {
                    Object h5 = h((ContentResolver) this.f9278d, (Uri) this.f9277c);
                    this.f9276b = h5;
                    dVar.d(h5);
                    return;
                } catch (FileNotFoundException e10) {
                    Log.isLoggable("LocalUriFetcher", 3);
                    dVar.c(e10);
                    return;
                }
        }
    }

    public abstract Object h(ContentResolver contentResolver, Uri uri);

    public abstract Object i(AssetManager assetManager, String str);

    private final void c() {
    }

    private final void d() {
    }
}
