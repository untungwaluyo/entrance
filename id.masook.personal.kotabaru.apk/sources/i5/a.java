package i5;

import com.microsoft.clarity.g.U;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.models.repositories.RepositoryAsset;
import com.microsoft.clarity.n.f;
import java.util.concurrent.Semaphore;
import java.util.function.Supplier;

public final /* synthetic */ class a implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Semaphore f17441a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f17442b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SessionMetadata f17443c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ RepositoryAsset f17444d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ U f17445e;

    public /* synthetic */ a(Semaphore semaphore, f fVar, SessionMetadata sessionMetadata, RepositoryAsset repositoryAsset, U u9) {
        this.f17441a = semaphore;
        this.f17442b = fVar;
        this.f17443c = sessionMetadata;
        this.f17444d = repositoryAsset;
        this.f17445e = u9;
    }

    public final Object get() {
        return U.a(this.f17441a, this.f17442b, this.f17443c, this.f17444d, this.f17445e);
    }
}
