package androidx.media;

import Y0.a;
import Y0.b;
import android.media.AudioAttributes;

public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(a aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f7652a = (AudioAttributes) aVar.g(audioAttributesImplApi21.f7652a, 1);
        audioAttributesImplApi21.f7653b = aVar.f(audioAttributesImplApi21.f7653b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, a aVar) {
        aVar.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.f7652a;
        aVar.i(1);
        ((b) aVar).f6440e.writeParcelable(audioAttributes, 0);
        aVar.j(audioAttributesImplApi21.f7653b, 2);
    }
}
