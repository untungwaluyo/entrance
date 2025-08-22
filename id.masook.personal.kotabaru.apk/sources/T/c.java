package T;

import android.media.session.MediaSessionManager;
import android.text.PrecomputedText;

public abstract /* synthetic */ class c {
    public static /* synthetic */ MediaSessionManager.RemoteUserInfo e(String str, int i6, int i9) {
        return new MediaSessionManager.RemoteUserInfo(str, i6, i9);
    }

    public static /* bridge */ /* synthetic */ boolean v(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }
}
