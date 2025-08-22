package V;

import B1.i;
import L8.h;
import android.content.ClipData;
import android.view.ContentInfo;
import java.util.Objects;

/* renamed from: V.f  reason: case insensitive filesystem */
public final class C0196f {

    /* renamed from: a  reason: collision with root package name */
    public final C0195e f5839a;

    public C0196f(C0195e eVar) {
        this.f5839a = eVar;
    }

    public static C0196f e(ContentInfo contentInfo) {
        return new C0196f(new h(contentInfo));
    }

    public ClipData a() {
        return this.f5839a.c();
    }

    public int b() {
        return this.f5839a.k();
    }

    public int c() {
        return this.f5839a.r();
    }

    public ContentInfo d() {
        ContentInfo l5 = this.f5839a.l();
        Objects.requireNonNull(l5);
        return i.m(l5);
    }

    public String toString() {
        return this.f5839a.toString();
    }
}
