package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPersonalAccessTokenScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPersonalAccessTokenSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPersonalAccessTokenSelectorImpl implements GitLabPersonalAccessTokenSelector {

    private final Cursor cursor;

    GitLabPersonalAccessTokenSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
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
    public @Nullable LocalDate expiresAt() {
        return cursor.scalar("expiresAt", LeafType.LOCAL_DATE);
    }

    @Override
    public boolean granular() {
        return cursor.requiredScalar("granular", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastUsedAt() {
        return cursor.scalar("lastUsedAt", LeafType.INSTANT);
    }

    @Override
    public List<String> lastUsedIps() {
        return cursor.requiredScalarList("lastUsedIps", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public boolean revoked() {
        return cursor.requiredScalar("revoked", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> scopes(
            final Function<GitLabPersonalAccessTokenScopeSelector, R> selection) {
        return cursor.requiredList(
                "scopes", child -> selection.apply(new GitLabPersonalAccessTokenScopeSelectorImpl(child)));
    }

    @Override
    public boolean sudo() {
        return cursor.requiredScalar("sudo", LeafType.BOOLEAN);
    }
}
