package com.akillibudama.app;

/**
 * Normalized branch candidate returned by a future on-device or remote model.
 * This is a data contract only; it does not perform image inference.
 */
public final class BranchAnalysisResult {
    public enum Label {
        KEEP,
        REVIEW,
        UNCERTAIN
    }

    public final String id;
    public final float[] normalizedPoints;
    public final Label label;
    public final float confidence;

    public BranchAnalysisResult(
            String id,
            float[] normalizedPoints,
            Label label,
            float confidence) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("id must not be empty");
        }
        if (normalizedPoints == null || normalizedPoints.length < 4
                || normalizedPoints.length % 2 != 0) {
            throw new IllegalArgumentException("points must contain coordinate pairs");
        }
        for (float coordinate : normalizedPoints) {
            if (Float.isNaN(coordinate) || Float.isInfinite(coordinate)
                    || coordinate < 0f || coordinate > 1f) {
                throw new IllegalArgumentException("coordinates must be between 0 and 1");
            }
        }
        if (label == null) {
            throw new IllegalArgumentException("label is required");
        }
        if (Float.isNaN(confidence) || Float.isInfinite(confidence)
                || confidence < 0f || confidence > 1f) {
            throw new IllegalArgumentException("confidence must be between 0 and 1");
        }
        this.id = id;
        this.normalizedPoints = normalizedPoints.clone();
        this.label = label;
        this.confidence = confidence;
    }
}
