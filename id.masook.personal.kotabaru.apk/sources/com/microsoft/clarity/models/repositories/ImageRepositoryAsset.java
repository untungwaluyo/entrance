package com.microsoft.clarity.models.repositories;

import H7.d;
import H7.j;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.microsoft.clarity.models.AssetType;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.models.display.common.ImageSize;
import java.io.OutputStream;
import kotlin.jvm.internal.k;

public final class ImageRepositoryAsset extends RepositoryAsset {
    private Bitmap.CompressFormat compressionFormat;
    private Integer compressionQuality;
    private final d content$delegate;
    private final d size$delegate = new j(new ImageRepositoryAsset$size$2(this));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImageRepositoryAsset(String str, String str2) {
        super(AssetType.Image, str, str2);
        k.f(str, "id");
        k.f(str2, "repositoryPath");
        this.content$delegate = new j(new ImageRepositoryAsset$content$2(str2));
    }

    public final byte[] getContent() {
        return (byte[]) this.content$delegate.getValue();
    }

    public final ImageSize getSize() {
        return (ImageSize) this.size$delegate.getValue();
    }

    public final void setCompressionParameters(DynamicConfig dynamicConfig) {
        Bitmap.CompressFormat compressFormat;
        int i6;
        if (dynamicConfig == null || (compressFormat = dynamicConfig.getImageCompressionFormat()) == null) {
            compressFormat = Bitmap.CompressFormat.PNG;
        }
        this.compressionFormat = compressFormat;
        if (dynamicConfig != null) {
            i6 = dynamicConfig.getImageCompressionQuality();
        } else {
            i6 = 100;
        }
        this.compressionQuality = Integer.valueOf(i6);
    }

    public final void writeCompressedContentToStream(OutputStream outputStream) {
        k.f(outputStream, "output");
        if (this.compressionFormat == null || this.compressionQuality == null) {
            throw new IllegalStateException("You should provide the compression parameters before calling this function.");
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 2;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(getContent(), 0, getContent().length, options);
        Bitmap.CompressFormat compressFormat = this.compressionFormat;
        k.c(compressFormat);
        Integer num = this.compressionQuality;
        k.c(num);
        decodeByteArray.compress(compressFormat, num.intValue(), outputStream);
        decodeByteArray.recycle();
    }

    public void writeContentToStream(OutputStream outputStream) {
        k.f(outputStream, "output");
        if (this.compressionFormat == null || this.compressionQuality == null) {
            super.writeContentToStream(outputStream);
        } else {
            writeCompressedContentToStream(outputStream);
        }
    }
}
