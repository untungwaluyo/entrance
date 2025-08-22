package X;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

public final class f implements g {

    /* renamed from: a  reason: collision with root package name */
    public final InputContentInfo f6276a;

    public f(Object obj) {
        this.f6276a = (InputContentInfo) obj;
    }

    public final ClipDescription b() {
        return this.f6276a.getDescription();
    }

    public final Object d() {
        return this.f6276a;
    }

    public final Uri e() {
        return this.f6276a.getContentUri();
    }

    public final void g() {
        this.f6276a.requestPermission();
    }

    public final Uri h() {
        return this.f6276a.getLinkUri();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f6276a = new InputContentInfo(uri, clipDescription, uri2);
    }
}
