package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationFailureReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationItemState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabCiVariablesSecretsMigrationItemSelectorImpl implements GitLabCiVariablesSecretsMigrationItemSelector {

    private final Cursor cursor;

    GitLabCiVariablesSecretsMigrationItemSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String branch() {
        return cursor.scalar("branch", LeafType.STRING);
    }

    @Override
    public String environment() {
        return cursor.requiredScalar("environment", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiVariablesSecretsMigrationFailureReason failureReason() {
        return cursor.scalar(
                "failureReason",
                LeafType.ofEnum(
                        GitLabCiVariablesSecretsMigrationFailureReason::of,
                        GitLabCiVariablesSecretsMigrationFailureReason.SECRET_OPERATION_IN_PROGRESS));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String secretName() {
        return cursor.requiredScalar("secretName", LeafType.STRING);
    }

    @Override
    public GitLabCiVariablesSecretsMigrationItemState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(
                        GitLabCiVariablesSecretsMigrationItemState::of,
                        GitLabCiVariablesSecretsMigrationItemState.WAITING));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String variableKey() {
        return cursor.requiredScalar("variableKey", LeafType.STRING);
    }

    @Override
    public GitLabCiVariableType variableType() {
        return cursor.requiredScalar(
                "variableType", LeafType.ofEnum(GitLabCiVariableType::of, GitLabCiVariableType.ENV_VAR));
    }
}
