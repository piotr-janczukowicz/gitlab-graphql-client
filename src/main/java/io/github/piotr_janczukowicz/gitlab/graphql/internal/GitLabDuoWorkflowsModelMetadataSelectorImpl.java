package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsModelHosting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsModelMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowsModelMetadataSelectorImpl implements GitLabDuoWorkflowsModelMetadataSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowsModelMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabDuoWorkflowsModelHosting hosting() {
        return cursor.scalar(
                "hosting", LeafType.ofEnum(GitLabDuoWorkflowsModelHosting::of, GitLabDuoWorkflowsModelHosting.GITLAB));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isDefault() {
        return cursor.requiredScalar("isDefault", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String provider() {
        return cursor.scalar("provider", LeafType.STRING);
    }
}
