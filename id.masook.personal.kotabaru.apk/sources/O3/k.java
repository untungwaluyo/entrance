package O3;

public final class k {
    /* JADX WARNING: type inference failed for: r0v4, types: [O3.k, java.lang.Object] */
    public static k a() {
        byte b9 = (byte) (((byte) 1) | 2);
        if (b9 == 3) {
            return new Object();
        }
        StringBuilder sb = new StringBuilder();
        if ((b9 & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((b9 & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        ((k) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return -722378861;
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=1, allowAssetPackDeletion=false}";
    }
}
