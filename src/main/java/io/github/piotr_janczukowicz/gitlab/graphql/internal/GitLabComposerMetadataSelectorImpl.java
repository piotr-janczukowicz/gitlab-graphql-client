package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComposerMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageComposerJsonTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComposerMetadataSelectorImpl implements GitLabComposerMetadataSelector {

    private final Cursor cursor;

    GitLabComposerMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R composerJson(
            final Function<GitLabPackageComposerJsonTypeSelector, R> selection) {
        return cursor.requiredObject(
                "composerJson", child -> selection.apply(new GitLabPackageComposerJsonTypeSelectorImpl(child)));
    }

    @Override
    public String targetSha() {
        return cursor.requiredScalar("targetSha", LeafType.STRING);
    }
}
