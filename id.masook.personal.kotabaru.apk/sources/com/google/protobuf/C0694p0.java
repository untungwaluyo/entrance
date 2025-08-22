package com.google.protobuf;

import java.io.IOException;

/* renamed from: com.google.protobuf.p0  reason: case insensitive filesystem */
public class C0694p0 extends IOException {

    /* renamed from: a  reason: collision with root package name */
    public boolean f14522a;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.p0, java.io.IOException] */
    public static C0694p0 a() {
        return new IOException("Protocol message contained an invalid tag (zero).");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.p0, java.io.IOException] */
    public static C0694p0 b() {
        return new IOException("Protocol message had invalid UTF-8.");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.io.IOException, com.google.protobuf.o0] */
    public static C0692o0 c() {
        return new IOException("Protocol message tag had invalid wire type.");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.p0, java.io.IOException] */
    public static C0694p0 d() {
        return new IOException("CodedInputStream encountered a malformed varint.");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.p0, java.io.IOException] */
    public static C0694p0 e() {
        return new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.p0, java.io.IOException] */
    public static C0694p0 f() {
        return new IOException("Failed to parse the message.");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.p0, java.io.IOException] */
    public static C0694p0 g() {
        return new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
