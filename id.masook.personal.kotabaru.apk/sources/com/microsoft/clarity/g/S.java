package com.microsoft.clarity.g;

import V7.a;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.models.repositories.ImageRepositoryAsset;
import com.microsoft.clarity.models.repositories.RepositoryAsset;
import com.microsoft.clarity.o.e;
import com.microsoft.clarity.q.r;
import com.microsoft.clarity.q.s;
import kotlin.jvm.internal.l;

public final class S extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RepositoryAsset f14776a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ U f14777b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SessionMetadata f14778c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public S(RepositoryAsset repositoryAsset, U u9, SessionMetadata sessionMetadata) {
        super(0);
        this.f14776a = repositoryAsset;
        this.f14777b = u9;
        this.f14778c = sessionMetadata;
    }

    public final Object invoke() {
        RepositoryAsset repositoryAsset = this.f14776a;
        if (repositoryAsset instanceof ImageRepositoryAsset) {
            ((ImageRepositoryAsset) repositoryAsset).setCompressionParameters(this.f14777b.f14787f);
        }
        if (((e) this.f14777b.f14785d).a(this.f14778c, this.f14776a)) {
            return new s();
        }
        return new r();
    }
}
