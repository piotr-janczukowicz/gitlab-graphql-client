package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreToolCallPresetSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabPolicyStoreToolCallPresetSelectorImpl implements GitLabPolicyStoreToolCallPresetSelector {

    private final Cursor cursor;

    GitLabPolicyStoreToolCallPresetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String action() {
        return cursor.requiredScalar("action", LeafType.STRING);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String target() {
        return cursor.requiredScalar("target", LeafType.STRING);
    }

    @Override
    public GitLabJson value() {
        return cursor.requiredScalar("value", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }
}
