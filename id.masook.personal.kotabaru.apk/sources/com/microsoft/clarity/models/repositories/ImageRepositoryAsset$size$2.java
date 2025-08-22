package com.microsoft.clarity.models.repositories;

import V7.a;
import com.microsoft.clarity.models.display.common.ImageSize;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class ImageRepositoryAsset$size$2 extends l implements a {
    final /* synthetic */ ImageRepositoryAsset this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImageRepositoryAsset$size$2(ImageRepositoryAsset imageRepositoryAsset) {
        super(0);
        this.this$0 = imageRepositoryAsset;
    }

    public final ImageSize invoke() {
        byte[] content = this.this$0.getContent();
        k.f(content, "imageBytes");
        return new ImageSize(com.microsoft.clarity.q.a.a(content, 16), com.microsoft.clarity.q.a.a(content, 20), (e) null);
    }
}
