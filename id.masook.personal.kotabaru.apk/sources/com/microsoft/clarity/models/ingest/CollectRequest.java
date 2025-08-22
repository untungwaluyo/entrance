package com.microsoft.clarity.models.ingest;

import V3.b;
import java.util.List;
import kotlin.jvm.internal.k;

public final class CollectRequest {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f15221a;

    /* renamed from: e  reason: collision with root package name */
    private final Envelope f15222e;

    /* renamed from: p  reason: collision with root package name */
    private final List<String> f15223p;

    public CollectRequest(Envelope envelope, List<String> list, List<String> list2) {
        k.f(envelope, "e");
        k.f(list, "a");
        k.f(list2, "p");
        this.f15222e = envelope;
        this.f15221a = list;
        this.f15223p = list2;
    }

    public final List<String> getA() {
        return this.f15221a;
    }

    public final Envelope getE() {
        return this.f15222e;
    }

    public final List<String> getP() {
        return this.f15223p;
    }

    public final String serialize() {
        StringBuilder sb = new StringBuilder("{\"e\":");
        sb.append(this.f15222e.serialize());
        sb.append(",\"a\":[");
        int i6 = 0;
        int i9 = 0;
        for (T next : this.f15221a) {
            int i10 = i9 + 1;
            if (i9 >= 0) {
                sb.append((String) next);
                if (i9 != b.s(this.f15221a)) {
                    sb.append(",");
                }
                i9 = i10;
            } else {
                b.K();
                throw null;
            }
        }
        sb.append("],\"p\":[");
        for (T next2 : this.f15223p) {
            int i11 = i6 + 1;
            if (i6 >= 0) {
                sb.append((String) next2);
                if (i6 != b.s(this.f15223p)) {
                    sb.append(",");
                }
                i6 = i11;
            } else {
                b.K();
                throw null;
            }
        }
        sb.append("]}");
        String sb2 = sb.toString();
        k.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
