package com.microsoft.clarity.models.display.images;

import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Sampling;

public abstract class Sampling implements IProtoModel<MutationPayload$Sampling> {
    public abstract SamplingType getType();
}
