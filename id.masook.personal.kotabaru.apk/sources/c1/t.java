package c1;

public final class t extends v {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return t.class.getName().hashCode();
    }

    public final String toString() {
        return "Retry";
    }
}
