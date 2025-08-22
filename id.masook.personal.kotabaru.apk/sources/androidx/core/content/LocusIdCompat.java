package androidx.core.content;

public final class LocusIdCompat {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LocusIdCompat.class != obj.getClass()) {
            return false;
        }
        LocusIdCompat locusIdCompat = (LocusIdCompat) obj;
        return true;
    }

    public int hashCode() {
        return 31;
    }

    public String toString() {
        throw null;
    }
}
