package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeAllowlistEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopePolicies;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeTargetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobTokenScopeAllowlistEntrySelectorImpl implements GitLabCiJobTokenScopeAllowlistEntrySelector {

    private final Cursor cursor;

    GitLabCiJobTokenScopeAllowlistEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R addedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("addedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean autopopulated() {
        return cursor.scalar("autopopulated", LeafType.BOOLEAN);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Boolean defaultPermissions() {
        return cursor.scalar("defaultPermissions", LeafType.BOOLEAN);
    }

    @Deprecated(since = "18.0")
    @Override
    public @Nullable String direction() {
        return cursor.scalar("direction", LeafType.STRING);
    }

    @Override
    public List<GitLabCiJobTokenScopePolicies> jobTokenPolicies() {
        return cursor.scalarList(
                "jobTokenPolicies",
                LeafType.ofEnum(GitLabCiJobTokenScopePolicies::of, GitLabCiJobTokenScopePolicies.READ_BADGES));
    }

    @Override
    public <R extends @Nullable Object> R sourceProject(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("sourceProject", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R target(
            final Function<GitLabCiJobTokenScopeTargetSelector, R> selection) {
        return cursor.object("target", child -> selection.apply(new GitLabCiJobTokenScopeTargetSelectorImpl(child)));
    }
}
