package q0;

import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;

public abstract class j {
    public static void a(MediaMetadataRetriever mediaMetadataRetriever, MediaDataSource mediaDataSource) {
        mediaMetadataRetriever.setDataSource(mediaDataSource);
    }
}
