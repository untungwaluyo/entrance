package com.microsoft.clarity.models.display;

import com.microsoft.clarity.models.observers.ScreenMetadata;

public interface IDisplayFrame {
    ScreenMetadata getScreenMetadata();

    long getTimestamp();
}
