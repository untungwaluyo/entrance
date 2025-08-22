package androidx.media;

import android.media.AudioAttributes;

class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a  reason: collision with root package name */
    public AudioAttributes f7652a;

    /* renamed from: b  reason: collision with root package name */
    public int f7653b = -1;

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f7652a.equals(((AudioAttributesImplApi21) obj).f7652a);
    }

    public final int hashCode() {
        return this.f7652a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f7652a;
    }
}
