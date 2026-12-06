package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityGuidelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSeverity;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAscpSecurityGuidelineSelectorImpl implements GitLabAscpSecurityGuidelineSelector {

    private final Cursor cursor;

    GitLabAscpSecurityGuidelineSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String businessContext() {
        return cursor.scalar("businessContext", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String legitimateUse() {
        return cursor.scalar("legitimateUse", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String operation() {
        return cursor.requiredScalar("operation", LeafType.STRING);
    }

    @Override
    public @Nullable String securityBoundary() {
        return cursor.scalar("securityBoundary", LeafType.STRING);
    }

    @Override
    public GitLabAscpSeverity severityIfViolated() {
        return cursor.requiredScalar(
                "severityIfViolated", LeafType.ofEnum(GitLabAscpSeverity::of, GitLabAscpSeverity.LOW));
    }
}
