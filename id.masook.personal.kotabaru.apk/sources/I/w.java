package I;

import android.media.AudioAttributes;

public abstract class w {
    public static AudioAttributes a(AudioAttributes.Builder builder) {
        return builder.build();
    }

    public static AudioAttributes.Builder b() {
        return new AudioAttributes.Builder();
    }

    public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i6) {
        return builder.setContentType(i6);
    }

    public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i6) {
        return builder.setUsage(i6);
    }
}
