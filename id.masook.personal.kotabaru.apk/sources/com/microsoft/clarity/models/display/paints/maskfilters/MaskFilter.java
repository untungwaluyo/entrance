package com.microsoft.clarity.models.display.paints.maskfilters;

import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.models.display.common.Flattenable;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$MaskFilter;

public abstract class MaskFilter extends Flattenable implements IProtoModel<MutationPayload$MaskFilter> {
    public abstract MaskFilterType getType();
}
