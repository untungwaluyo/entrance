package F0;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.facebook.stetho.websocket.CloseCodes;
import java.util.Random;

public final /* synthetic */ class f implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileInstallerInitializer f1071a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f1072b;

    public /* synthetic */ f(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f1071a = profileInstallerInitializer;
        this.f1072b = context;
    }

    public final void doFrame(long j) {
        Handler handler;
        this.f1071a.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            handler = Handler.createAsync(Looper.getMainLooper());
        } else {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.postDelayed(new g(this.f1072b, 0), (long) (new Random().nextInt(Math.max(CloseCodes.NORMAL_CLOSURE, 1)) + 5000));
    }
}
