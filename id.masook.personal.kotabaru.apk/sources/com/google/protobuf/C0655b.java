package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.google.protobuf.b  reason: case insensitive filesystem */
public abstract class C0655b implements F0 {
    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        addAll(iterable, (List) collection);
    }

    public static o1 newUninitializedMessageException(G0 g0) {
        return new o1();
    }

    public final String b() {
        return "Reading " + getClass().getName() + " from a ByteString threw an IOException (should never happen).";
    }

    public abstract C0655b internalMergeFrom(C0658c cVar);

    public boolean mergeDelimitedFrom(InputStream inputStream, H h5) {
        int read = inputStream.read();
        if (read == -1) {
            return false;
        }
        mergeFrom((InputStream) new C0652a(inputStream, C0700t.x(inputStream, read)), h5);
        return true;
    }

    public abstract C0655b mergeFrom(C0700t tVar, H h5);

    public abstract C0655b mergeFrom(byte[] bArr, int i6, int i9);

    public abstract C0655b mergeFrom(byte[] bArr, int i6, int i9, H h5);

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        Charset charset = C0690n0.f14517a;
        iterable.getClass();
        if (iterable instanceof C0699s0) {
            List y8 = ((C0699s0) iterable).y();
            C0699s0 s0Var = (C0699s0) list;
            int size = list.size();
            for (Object next : y8) {
                if (next == null) {
                    String str = "Element at index " + (s0Var.size() - size) + " is null.";
                    for (int size2 = s0Var.size() - 1; size2 >= size; size2--) {
                        s0Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                } else if (next instanceof C0691o) {
                    s0Var.o((C0691o) next);
                } else {
                    s0Var.add((String) next);
                }
            }
        } else if (iterable instanceof V0) {
            list.addAll((Collection) iterable);
        } else {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
            }
            int size3 = list.size();
            for (T next2 : iterable) {
                if (next2 == null) {
                    String str2 = "Element at index " + (list.size() - size3) + " is null.";
                    for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                        list.remove(size4);
                    }
                    throw new NullPointerException(str2);
                }
                list.add(next2);
            }
        }
    }

    public boolean mergeDelimitedFrom(InputStream inputStream) {
        return mergeDelimitedFrom(inputStream, H.b());
    }

    public C0655b mergeFrom(C0700t tVar) {
        return mergeFrom(tVar, H.b());
    }

    public C0655b mergeFrom(C0691o oVar) {
        try {
            C0700t i6 = oVar.i();
            mergeFrom(i6);
            i6.a(0);
            return this;
        } catch (C0694p0 e9) {
            throw e9;
        } catch (IOException e10) {
            throw new RuntimeException(b(), e10);
        }
    }

    public C0655b mergeFrom(C0691o oVar, H h5) {
        try {
            C0700t i6 = oVar.i();
            mergeFrom(i6, h5);
            i6.a(0);
            return this;
        } catch (C0694p0 e9) {
            throw e9;
        } catch (IOException e10) {
            throw new RuntimeException(b(), e10);
        }
    }

    public C0655b mergeFrom(byte[] bArr) {
        return mergeFrom(bArr, 0, bArr.length);
    }

    public C0655b mergeFrom(byte[] bArr, H h5) {
        return mergeFrom(bArr, 0, bArr.length, h5);
    }

    public C0655b mergeFrom(InputStream inputStream) {
        C0700t i6 = C0700t.i(inputStream);
        mergeFrom(i6);
        i6.a(0);
        return this;
    }

    public C0655b mergeFrom(InputStream inputStream, H h5) {
        C0700t i6 = C0700t.i(inputStream);
        mergeFrom(i6, h5);
        i6.a(0);
        return this;
    }

    public C0655b mergeFrom(G0 g0) {
        if (getDefaultInstanceForType().getClass().isInstance(g0)) {
            return internalMergeFrom((C0658c) g0);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
