package com.akillibudama.app;

import android.graphics.Bitmap;
import java.util.Collections;
import java.util.List;

/**
 * Honest fallback used until a validated model is packaged with the app.
 * It deliberately produces no branch candidates.
 */
public final class UnavailableBranchDetector implements BranchDetector {

    @Override
    public Status getStatus() {
        return Status.MODEL_NOT_INSTALLED;
    }

    @Override
    public List<BranchAnalysisResult> analyze(Bitmap image) {
        throw new IllegalStateException(
            "Dal tanıma modeli henüz uygulamaya eklenmedi."
        );
    }
}
