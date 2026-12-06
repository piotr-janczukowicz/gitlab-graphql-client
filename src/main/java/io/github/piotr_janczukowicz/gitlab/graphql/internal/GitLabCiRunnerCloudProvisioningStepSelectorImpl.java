package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCloudProvisioningStepSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiRunnerCloudProvisioningStepSelectorImpl implements GitLabCiRunnerCloudProvisioningStepSelector {

    private final Cursor cursor;

    GitLabCiRunnerCloudProvisioningStepSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String instructions() {
        return cursor.scalar("instructions", LeafType.STRING);
    }

    @Override
    public @Nullable String languageIdentifier() {
        return cursor.scalar("languageIdentifier", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }
}
