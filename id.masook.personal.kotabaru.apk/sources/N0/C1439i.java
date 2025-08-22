package n0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.C0306e;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.DefaultLifecycleObserver;
import b3.F;

/* renamed from: n0.i  reason: case insensitive filesystem */
public final class C1439i implements DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0324x f20750a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer f20751b;

    public C1439i(EmojiCompatInitializer emojiCompatInitializer, C0324x xVar) {
        this.f20751b = emojiCompatInitializer;
        this.f20750a = xVar;
    }

    public final /* synthetic */ void onCreate(C0322v vVar) {
        C0306e.a(this, vVar);
    }

    public final /* synthetic */ void onDestroy(C0322v vVar) {
        C0306e.b(this, vVar);
    }

    public final /* synthetic */ void onPause(C0322v vVar) {
        C0306e.c(this, vVar);
    }

    public final void onResume(C0322v vVar) {
        Handler handler;
        this.f20751b.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            handler = C1432b.a(Looper.getMainLooper());
        } else {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.postDelayed(new F(1), 500);
        this.f20750a.f(this);
    }

    public final /* synthetic */ void onStart(C0322v vVar) {
        C0306e.e(this, vVar);
    }

    public final /* synthetic */ void onStop(C0322v vVar) {
        C0306e.f(this, vVar);
    }
}
