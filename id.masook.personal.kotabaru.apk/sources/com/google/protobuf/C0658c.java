package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.c  reason: case insensitive filesystem */
public abstract class C0658c implements G0 {
    protected int memoizedHashCode;

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        C0655b.addAll(iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(C0691o oVar) {
        if (!oVar.h()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    public final String a(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract int getSerializedSize(Z0 z0);

    public o1 newUninitializedMessageException() {
        return new o1();
    }

    public byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = C0706w.f14577d;
            C0702u uVar = new C0702u(bArr, serializedSize);
            writeTo(uVar);
            if (uVar.V0() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e9) {
            throw new RuntimeException(a("byte array"), e9);
        }
    }

    public C0691o toByteString() {
        try {
            int serializedSize = getSerializedSize();
            C0689n nVar = C0691o.f14519b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = C0706w.f14577d;
            C0702u uVar = new C0702u(bArr, serializedSize);
            writeTo(uVar);
            if (uVar.V0() == 0) {
                return new C0689n(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e9) {
            throw new RuntimeException(a("ByteString"), e9);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) {
        int serializedSize = getSerializedSize();
        int v0 = C0706w.v0(serializedSize) + serializedSize;
        if (v0 > 4096) {
            v0 = 4096;
        }
        C0704v vVar = new C0704v(outputStream, v0);
        vVar.S0(serializedSize);
        writeTo(vVar);
        if (vVar.f14572h > 0) {
            vVar.a1();
        }
    }

    public void writeTo(OutputStream outputStream) {
        int serializedSize = getSerializedSize();
        Logger logger = C0706w.f14577d;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        C0704v vVar = new C0704v(outputStream, serializedSize);
        writeTo(vVar);
        if (vVar.f14572h > 0) {
            vVar.a1();
        }
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        C0655b.addAll(iterable, list);
    }
}
