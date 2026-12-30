package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationDuoSessionErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationDuoSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiVariablesSecretsMigrationDuoSessionSelectorImpl
        implements GitLabCiVariablesSecretsMigrationDuoSessionSelector {

    private final Cursor cursor;

    GitLabCiVariablesSecretsMigrationDuoSessionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String error() {
        return cursor.scalar("error", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiVariablesSecretsMigrationDuoSessionErrorReason errorReason() {
        return cursor.scalar(
                "errorReason",
                LeafType.ofEnum(
                        GitLabCiVariablesSecretsMigrationDuoSessionErrorReason::of,
                        GitLabCiVariablesSecretsMigrationDuoSessionErrorReason.NO_SECRETS_CREATED));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequest(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.object("mergeRequest", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public List<String> secretNames() {
        return cursor.requiredScalarList("secretNames", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDuoWorkflowStatus status() {
        return cursor.scalar("status", LeafType.ofEnum(GitLabDuoWorkflowStatus::of, GitLabDuoWorkflowStatus.CREATED));
    }

    @Override
    public @Nullable String workflowId() {
        return cursor.scalar("workflowId", LeafType.STRING);
    }
}
