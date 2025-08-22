package b3;

import android.os.Bundle;
import java.util.Objects;

public final class L0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f8260a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f8261b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f8262c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Bundle f8263d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f8264e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f8265f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f8266g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ R0 f8267h;

    public L0(R0 r02, String str, String str2, long j, Bundle bundle, boolean z9, boolean z10, boolean z11) {
        this.f8260a = str;
        this.f8261b = str2;
        this.f8262c = j;
        this.f8263d = bundle;
        this.f8264e = z9;
        this.f8265f = z10;
        this.f8266g = z11;
        Objects.requireNonNull(r02);
        this.f8267h = r02;
    }

    public final void run() {
        this.f8267h.v(this.f8260a, this.f8261b, this.f8262c, this.f8263d, this.f8264e, this.f8265f, this.f8266g);
    }
}
