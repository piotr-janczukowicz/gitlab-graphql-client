package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMlModelVersionSelectorImpl implements GitLabMlModelVersionSelector {

    private final Cursor cursor;

    GitLabMlModelVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R links(final Function<GitLabMlModelVersionLinksSelector, R> selection) {
        return cursor.requiredObject(
                "_links", child -> selection.apply(new GitLabMlModelVersionLinksSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer artifactsCount() {
        return cursor.scalar("artifactsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R candidate(final Function<GitLabMlCandidateSelector, R> selection) {
        return cursor.requiredObject("candidate", child -> selection.apply(new GitLabMlCandidateSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String packageId() {
        return cursor.requiredScalar("packageId", LeafType.STRING);
    }

    @Override
    public String version() {
        return cursor.requiredScalar("version", LeafType.STRING);
    }
}
