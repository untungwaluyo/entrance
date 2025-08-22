package androidx.media;

import Y0.a;

public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        Object obj = audioAttributesCompat.f7651a;
        if (aVar.e(1)) {
            obj = aVar.h();
        }
        audioAttributesCompat.f7651a = (AudioAttributesImpl) obj;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        aVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f7651a;
        aVar.i(1);
        aVar.k(audioAttributesImpl);
    }
}
