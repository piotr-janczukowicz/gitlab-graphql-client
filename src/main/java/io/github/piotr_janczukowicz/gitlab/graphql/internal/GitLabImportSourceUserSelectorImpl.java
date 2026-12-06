package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabImportSourceUserSelectorImpl implements GitLabImportSourceUserSelector {

    private final Cursor cursor;

    GitLabImportSourceUserSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public GitLabImportSource importType() {
        return cursor.requiredScalar("importType", LeafType.ofEnum(GitLabImportSource::of, GitLabImportSource.NONE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R placeholderUser(
            final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("placeholderUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R reassignToUser(
            final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("reassignToUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R reassignedByUser(
            final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("reassignedByUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String reassignmentError() {
        return cursor.scalar("reassignmentError", LeafType.STRING);
    }

    @Override
    public String sourceHostname() {
        return cursor.requiredScalar("sourceHostname", LeafType.STRING);
    }

    @Override
    public @Nullable String sourceName() {
        return cursor.scalar("sourceName", LeafType.STRING);
    }

    @Override
    public String sourceUserIdentifier() {
        return cursor.requiredScalar("sourceUserIdentifier", LeafType.STRING);
    }

    @Override
    public @Nullable String sourceUsername() {
        return cursor.scalar("sourceUsername", LeafType.STRING);
    }

    @Override
    public GitLabImportSourceUserStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(GitLabImportSourceUserStatus::of, GitLabImportSourceUserStatus.PENDING_REASSIGNMENT));
    }
}
