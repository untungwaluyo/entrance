package android.support.v4.media;

import I2.C0075g;
import V2.n;
import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.support.v4.media.session.MediaSessionCompat$Token;
import u.e;
import u.i;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6780a;

    /* renamed from: b  reason: collision with root package name */
    public final MediaBrowser f6781b;

    /* renamed from: c  reason: collision with root package name */
    public final Bundle f6782c;

    /* renamed from: d  reason: collision with root package name */
    public final a f6783d = new a(this);

    /* renamed from: e  reason: collision with root package name */
    public final e f6784e = new i(0);

    /* renamed from: f  reason: collision with root package name */
    public n f6785f;

    /* renamed from: g  reason: collision with root package name */
    public Messenger f6786g;

    /* renamed from: h  reason: collision with root package name */
    public MediaSessionCompat$Token f6787h;

    /* JADX WARNING: type inference failed for: r0v1, types: [u.i, u.e] */
    public b(Context context, ComponentName componentName, C0075g gVar) {
        this.f6780a = context;
        Bundle bundle = new Bundle();
        this.f6782c = bundle;
        bundle.putInt("extra_client_version", 1);
        gVar.f2500b = this;
        this.f6781b = new MediaBrowser(context, componentName, (f) gVar.f2499a, bundle);
    }
}
