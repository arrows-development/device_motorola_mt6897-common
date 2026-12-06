/*
 * SPDX-FileCopyrightText: The 2by2 Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.motorola.perf;

import android.os.Bundle;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Stub of the Motorola framework class referenced by moto-core_services.
 *
 * The "moto_perf" system service does not exist here, so
 * MotoPerfManagerWrapper always holds a null instance and skips every call.
 * The class only has to resolve so that the wrapper can be constructed.
 */
public final class MotoPerfManager {
    private MotoPerfManager() {}

    public void perfHintStart(int hint, int duration, Bundle extras) {}

    public void perfHintEnd(int hint) {}

    public List getAppOptAbilities() {
        return Collections.emptyList();
    }

    public Bundle getAppOptState(String packageName, String key) {
        return null;
    }

    public boolean setAppOptState(String packageName, String key, Bundle state) {
        return false;
    }

    public Map getCheckinData(int type) {
        return Collections.emptyMap();
    }
}
