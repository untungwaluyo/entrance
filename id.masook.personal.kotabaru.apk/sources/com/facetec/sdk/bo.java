package com.facetec.sdk;

import android.hardware.Camera;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class bo {

    /* renamed from: b  reason: collision with root package name */
    private static final float[] f10191b = {1.7f, 1.6f, 1.5f, 1.4f, 1.3f};

    /* access modifiers changed from: private */
    public static /* synthetic */ int b(al alVar, al alVar2) {
        return (alVar2.f9706b * alVar2.f9707c) - (alVar.f9706b * alVar.f9707c);
    }

    public static al c(Size[] sizeArr) {
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            arrayList.add(new al(size.getWidth(), size.getHeight()));
        }
        return e(arrayList);
    }

    private static al e(List<al> list) {
        List<al> list2 = list;
        ArrayList arrayList = new ArrayList();
        Collections.sort(list2, new E(5));
        double random = Math.random();
        int i6 = 3;
        for (float f9 : f10191b) {
            for (al next : list) {
                float f10 = (float) next.f9706b;
                float f11 = (float) next.f9707c;
                float f12 = f10 / f11;
                if (f12 >= f9 && f12 <= 1.9f) {
                    if (random < 0.7d) {
                        i6 = 1;
                        if (f10 >= 640.0f) {
                            if (f10 > 3840.0f) {
                            }
                        }
                    } else if (random >= 0.85d) {
                    }
                    arrayList.add(next);
                }
            }
            if (arrayList.size() > 0) {
                break;
            }
        }
        cp.G(i6);
        if (!arrayList.isEmpty()) {
            return (al) arrayList.get(0);
        }
        return list2.get(0);
    }

    public static al a(Camera camera) {
        List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        for (Camera.Size next : supportedPreviewSizes) {
            arrayList.add(new al(next.width, next.height));
        }
        return e(arrayList);
    }
}
