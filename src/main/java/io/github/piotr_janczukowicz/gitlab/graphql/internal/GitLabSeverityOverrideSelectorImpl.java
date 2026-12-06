package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSeverityOverrideSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSeverityOverrideSelectorImpl implements GitLabSeverityOverrideSelector {

    private final Cursor cursor;

    GitLabSeverityOverrideSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public GitLabVulnerabilitySeverity newSeverity() {
        return cursor.requiredScalar(
                "newSeverity", LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }

    @Override
    public GitLabVulnerabilitySeverity originalSeverity() {
        return cursor.requiredScalar(
                "originalSeverity", LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }
}
