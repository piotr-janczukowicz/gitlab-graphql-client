package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactoryStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogSoftwareFactoryStageSelectorImpl implements GitLabAiCatalogSoftwareFactoryStageSelector {

    private final Cursor cursor;

    GitLabAiCatalogSoftwareFactoryStageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String catalogFlowId() {
        return cursor.scalar("catalogFlowId", LeafType.STRING);
    }

    @Override
    public boolean checkpoint() {
        return cursor.requiredScalar("checkpoint", LeafType.BOOLEAN);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String foundationalFlowReference() {
        return cursor.scalar("foundationalFlowReference", LeafType.STRING);
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public boolean manual() {
        return cursor.requiredScalar("manual", LeafType.BOOLEAN);
    }

    @Override
    public boolean markMergeRequestsReady() {
        return cursor.requiredScalar("markMergeRequestsReady", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabJson metadata() {
        return cursor.scalar("metadata", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }
}
