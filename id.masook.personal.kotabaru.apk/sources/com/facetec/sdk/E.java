package com.facetec.sdk;

import android.hardware.Camera;
import android.util.Size;
import com.facetec.sdk.C0515z;
import java.util.Comparator;

public final /* synthetic */ class E implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9335a;

    public /* synthetic */ E(int i6) {
        this.f9335a = i6;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.f9335a) {
            case 0:
                return ae.d((Size) obj, (Size) obj2);
            case 1:
                return Integer.compare(((Size) obj).getWidth() * ((Size) obj).getHeight(), ((Size) obj2).getWidth() * ((Size) obj2).getHeight());
            case 2:
                return ak.b((Camera.Size) obj, (Camera.Size) obj2);
            case 3:
                return ak.a((Camera.Size) obj, (Camera.Size) obj2);
            case 4:
                return ak.e((Camera.Size) obj, (Camera.Size) obj2);
            case 5:
                return bo.b((al) obj, (al) obj2);
            default:
                return C0515z.d((C0515z.c) obj, (C0515z.c) obj2);
        }
    }
}
