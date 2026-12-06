package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdArtifactSourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdVersionSetEntrySelectorImpl implements GitLabCdVersionSetEntrySelector {

    private final Cursor cursor;

    GitLabCdVersionSetEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifactSource(
            final Function<GitLabCdArtifactSourceSelector, R> selection) {
        return cursor.object("artifactSource", child -> selection.apply(new GitLabCdArtifactSourceSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R service(final Function<GitLabCdServiceSelector, R> selection) {
        return cursor.object("service", child -> selection.apply(new GitLabCdServiceSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(final Function<GitLabCdVersionSelector, R> selection) {
        return cursor.object("version", child -> selection.apply(new GitLabCdVersionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R versionSet(
            final Function<GitLabCdVersionSetSelector, R> selection) {
        return cursor.object("versionSet", child -> selection.apply(new GitLabCdVersionSetSelectorImpl(child)));
    }
}
