package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApprovalSettingsOverrideSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyApprovalSettingsOverrideSelectorImpl implements GitLabPolicyApprovalSettingsOverrideSelector {

    private final Cursor cursor;

    GitLabPolicyApprovalSettingsOverrideSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String editPath() {
        return cursor.scalar("editPath", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public GitLabJson settings() {
        return cursor.requiredScalar("settings", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }
}
