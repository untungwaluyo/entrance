package d7;

/* renamed from: d7.c  reason: case insensitive filesystem */
public enum C0856c {
    NEVER_STARTED("Sesi tidak pernah dimulai."),
    INTERNAL_UNSUCCESS("Sesi gagal karena masalah internal aplikasi yang tidak diketahui."),
    AUTHENTICATE_FAILED("Kami mohon maaf atas ketidaknyamanannya ini. Silakan coba presensi ulang atau Anda juga dapat gunakan Presensi Swafoto (Offline) sebagai bukti presensi Anda."),
    ENROLL_FAILED("Proses enroll wajah gagal, silakan ulangi dan coba perbaiki posisi."),
    PORTRAIT_MODE_REQUIRED("Anda harus dalam mode portrait."),
    CAMERA_ERROR("Gagal menginisiasi camera."),
    LOCKED_OUT("User dalam posisi locked out."),
    CONTEXT_SWITCH("Sesi dibatalkan karena perubahan context aplikasi."),
    USER_CANCELED("Sesi dibatalkan oleh user."),
    TIMEOUT("Sesi dibatalkan karena timeout."),
    NETWORK_ERROR("Presensi biometrik Anda belum berhasil. Silakan dicoba kembali."),
    MISSING_GUIDANCE_IMAGES("Gambar-gambar pemandu tidak tersedia."),
    COMPLETED_SUCCESSFULLY("Sesi pengambilan data telah sukses dilakukan."),
    CHECK_LATEST_FACETEC_API_RESPONSE_STRING("FaceTec API mengirim hasil gagal. Periksa variable latestFaceTecAPIString untuk detailnya.");
    

    /* renamed from: a  reason: collision with root package name */
    public final String f15755a;

    /* access modifiers changed from: public */
    C0856c(String str) {
        this.f15755a = str;
    }

    public final String toString() {
        return this.f15755a;
    }
}
