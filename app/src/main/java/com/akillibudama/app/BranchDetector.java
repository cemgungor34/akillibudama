package com.akillibudama.app;

import android.graphics.Bitmap;
import java.util.List;

/**
 * Contract for a future on-device branch detector.
 *
 * Implementations must return normalized image coordinates and must not
 * convert uncertain predictions into pruning instructions.
 */
public interface BranchDetector {
    enum Status {
        READY,
        MODEL_NOT_INSTALLED,
        MODEL_LOAD_ERROR
    }

    Status getStatus();

    /**
     * Analyzes one camera frame.
     *
     * @throws IllegalStateException when the detector is not ready
     * @throws Exception for implementation-specific inference failures
     */
    List<BranchAnalysisResult> analyze(Bitmap image) throws Exception;
}
