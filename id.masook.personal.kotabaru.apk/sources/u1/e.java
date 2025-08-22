package U1;

import Z1.c;
import Z1.g;
import a2.C0261c;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import d2.m;

public final class e implements C0261c {

    /* renamed from: a  reason: collision with root package name */
    public final int f5541a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5542b;

    /* renamed from: c  reason: collision with root package name */
    public c f5543c;

    /* renamed from: d  reason: collision with root package name */
    public final Handler f5544d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5545e;

    /* renamed from: f  reason: collision with root package name */
    public final long f5546f;

    /* renamed from: g  reason: collision with root package name */
    public Bitmap f5547g;

    public e(Handler handler, int i6, long j) {
        if (m.i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            this.f5541a = Integer.MIN_VALUE;
            this.f5542b = Integer.MIN_VALUE;
            this.f5544d = handler;
            this.f5545e = i6;
            this.f5546f = j;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
    }

    public final c f() {
        return this.f5543c;
    }

    public final void h(g gVar) {
        gVar.m(this.f5541a, this.f5542b);
    }

    public final void i(c cVar) {
        this.f5543c = cVar;
    }

    public final void l(Drawable drawable) {
        this.f5547g = null;
    }

    public final void m(Object obj) {
        this.f5547g = (Bitmap) obj;
        Handler handler = this.f5544d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f5546f);
    }

    public final void a() {
    }

    public final void c() {
    }

    public final void d() {
    }

    public final void g(Drawable drawable) {
    }

    public final void j(g gVar) {
    }

    public final void k(Drawable drawable) {
    }
}
