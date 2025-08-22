package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.C  reason: case insensitive filesystem */
public final class C0979C extends C0978B {

    /* renamed from: C  reason: collision with root package name */
    public static final SparseIntArray f16362C;

    /* renamed from: B  reason: collision with root package name */
    public long f16363B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16362C = sparseIntArray;
        sparseIntArray.put(R.id.camera_view, 1);
        sparseIntArray.put(R.id.ivCameraPreviewOverlay, 2);
        sparseIntArray.put(R.id.tvCapture2dTitle, 3);
        sparseIntArray.put(R.id.llcInstructionContainer, 4);
        sparseIntArray.put(R.id.tvCapture2dInstruction, 5);
        sparseIntArray.put(R.id.previewFoto, 6);
        sparseIntArray.put(R.id.pbManualPresensi, 7);
        sparseIntArray.put(R.id.btnSetujuWrapper, 8);
        sparseIntArray.put(R.id.fab_setuju, 9);
        sparseIntArray.put(R.id.tvBtnSetuju, 10);
        sparseIntArray.put(R.id.clButtonsContainer, 11);
        sparseIntArray.put(R.id.fab_camera, 12);
        sparseIntArray.put(R.id.fab_back, 13);
    }

    public final void A() {
        synchronized (this) {
            this.f16363B = 1;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16363B = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16363B != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
