package androidx.media;

import Y0.a;

public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f7654a = aVar.f(audioAttributesImplBase.f7654a, 1);
        audioAttributesImplBase.f7655b = aVar.f(audioAttributesImplBase.f7655b, 2);
        audioAttributesImplBase.f7656c = aVar.f(audioAttributesImplBase.f7656c, 3);
        audioAttributesImplBase.f7657d = aVar.f(audioAttributesImplBase.f7657d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.getClass();
        aVar.j(audioAttributesImplBase.f7654a, 1);
        aVar.j(audioAttributesImplBase.f7655b, 2);
        aVar.j(audioAttributesImplBase.f7656c, 3);
        aVar.j(audioAttributesImplBase.f7657d, 4);
    }
}
