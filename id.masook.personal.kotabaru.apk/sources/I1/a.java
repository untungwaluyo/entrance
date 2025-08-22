package I1;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

public final class a implements c {

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f2423c = {"_data"};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f2424d = {"_data"};

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2425a;

    /* renamed from: b  reason: collision with root package name */
    public final ContentResolver f2426b;

    public /* synthetic */ a(ContentResolver contentResolver, int i6) {
        this.f2425a = i6;
        this.f2426b = contentResolver;
    }

    public final Cursor a(Uri uri) {
        switch (this.f2425a) {
            case 0:
                String lastPathSegment = uri.getLastPathSegment();
                return this.f2426b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f2423c, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, (String) null);
            default:
                String lastPathSegment2 = uri.getLastPathSegment();
                return this.f2426b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f2424d, "kind = 1 AND video_id = ?", new String[]{lastPathSegment2}, (String) null);
        }
    }
}
