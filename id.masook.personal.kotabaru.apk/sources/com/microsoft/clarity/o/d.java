package com.microsoft.clarity.o;

import H7.r;
import com.microsoft.clarity.models.repositories.RepositoryAsset;
import java.io.OutputStream;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class d extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RepositoryAsset f15249a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(RepositoryAsset repositoryAsset) {
        super(1);
        this.f15249a = repositoryAsset;
    }

    public final Object invoke(Object obj) {
        OutputStream outputStream = (OutputStream) obj;
        k.f(outputStream, "output");
        this.f15249a.writeContentToStream(outputStream);
        return r.f2055a;
    }
}
