package B1;

import android.graphics.RenderNode;
import android.view.WindowInsets;

public abstract /* synthetic */ class h {
    public static /* synthetic */ RenderNode c() {
        return new RenderNode("OffscreenLayer.main");
    }

    public static /* synthetic */ WindowInsets.Builder f() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ WindowInsets.Builder g(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }

    public static /* synthetic */ RenderNode w() {
        return new RenderNode("OffscreenLayer.shadow");
    }
}
