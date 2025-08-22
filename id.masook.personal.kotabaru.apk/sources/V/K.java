package V;

import android.view.ContentInfo;
import android.view.View;

public abstract class K {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C0196f b(View view, C0196f fVar) {
        ContentInfo d9 = fVar.d();
        ContentInfo performReceiveContent = view.performReceiveContent(d9);
        if (performReceiveContent == null) {
            return null;
        }
        if (performReceiveContent == d9) {
            return fVar;
        }
        return C0196f.e(performReceiveContent);
    }
}
