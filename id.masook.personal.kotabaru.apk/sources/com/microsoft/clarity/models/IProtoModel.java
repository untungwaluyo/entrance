package com.microsoft.clarity.models;

public interface IProtoModel<T> {
    T toProtobufInstance();
}
