package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnabledSecurityScansSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabEnabledSecurityScansSelectorImpl implements GitLabEnabledSecurityScansSelector {

    private final Cursor cursor;

    GitLabEnabledSecurityScansSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean apiFuzzing() {
        return cursor.requiredScalar("apiFuzzing", LeafType.BOOLEAN);
    }

    @Override
    public boolean clusterImageScanning() {
        return cursor.requiredScalar("clusterImageScanning", LeafType.BOOLEAN);
    }

    @Override
    public boolean containerScanning() {
        return cursor.requiredScalar("containerScanning", LeafType.BOOLEAN);
    }

    @Override
    public boolean coverageFuzzing() {
        return cursor.requiredScalar("coverageFuzzing", LeafType.BOOLEAN);
    }

    @Override
    public boolean dast() {
        return cursor.requiredScalar("dast", LeafType.BOOLEAN);
    }

    @Override
    public boolean dependencyScanning() {
        return cursor.requiredScalar("dependencyScanning", LeafType.BOOLEAN);
    }

    @Override
    public boolean ready() {
        return cursor.requiredScalar("ready", LeafType.BOOLEAN);
    }

    @Override
    public boolean sarif() {
        return cursor.requiredScalar("sarif", LeafType.BOOLEAN);
    }

    @Override
    public boolean sast() {
        return cursor.requiredScalar("sast", LeafType.BOOLEAN);
    }

    @Override
    public boolean secretDetection() {
        return cursor.requiredScalar("secretDetection", LeafType.BOOLEAN);
    }
}
