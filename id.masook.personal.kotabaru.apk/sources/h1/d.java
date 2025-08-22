package H1;

import K1.f;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;

public interface d {
    ImageHeaderParser$ImageType a(ByteBuffer byteBuffer);

    int b(ByteBuffer byteBuffer, f fVar);

    ImageHeaderParser$ImageType c(InputStream inputStream);

    int d(InputStream inputStream, f fVar);
}
