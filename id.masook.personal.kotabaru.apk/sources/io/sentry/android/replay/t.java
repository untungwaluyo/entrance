package io.sentry.android.replay;

import V7.a;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import kotlin.jvm.internal.l;

public final class t extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f18768h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ u f18769i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(u uVar, int i6) {
        super(0);
        this.f18768h = i6;
        this.f18769i = uVar;
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [H7.d, java.lang.Object] */
    public final Object invoke() {
        switch (this.f18768h) {
            case 0:
                Matrix matrix = new Matrix();
                v vVar = this.f18769i.f18770a;
                matrix.preScale(vVar.f18791c, vVar.f18792d);
                return matrix;
            default:
                return new Canvas((Bitmap) this.f18769i.f18777h.getValue());
        }
    }
}
