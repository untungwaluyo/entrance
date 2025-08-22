package id.masook.masookpersonal.util.security;

public final class Security {

    /* renamed from: a  reason: collision with root package name */
    public static final Security f17954a = new Object();

    /* JADX WARNING: type inference failed for: r0v0, types: [id.masook.masookpersonal.util.security.Security, java.lang.Object] */
    static {
        System.loadLibrary("native-lib");
    }

    public final native String getAllowedCertNative();

    public final native String getClientIdNative();

    public final native String getClientSecretNative();

    public final native String getFacetecLicenseKeyIdNative();

    public final native boolean isFridaDetectedNative();
}
