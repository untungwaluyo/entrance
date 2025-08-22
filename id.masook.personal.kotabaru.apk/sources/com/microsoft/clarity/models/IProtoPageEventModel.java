package com.microsoft.clarity.models;

public interface IProtoPageEventModel<T> {
    T toProtobufInstance(long j);
}
