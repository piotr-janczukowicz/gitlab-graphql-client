package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsPermissionUpdatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupSecretsPermissionUpdatePayloadSelectorImpl
        implements GitLabGroupSecretsPermissionUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabGroupSecretsPermissionUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabSecretsManagerWriteDenialReason reason() {
        return cursor.scalar(
                "reason",
                LeafType.ofEnum(
                        GitLabSecretsManagerWriteDenialReason::of, GitLabSecretsManagerWriteDenialReason.INELIGIBLE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R secretsPermission(
            final Function<GitLabGroupSecretsPermissionSelector, R> selection) {
        return cursor.object(
                "secretsPermission", child -> selection.apply(new GitLabGroupSecretsPermissionSelectorImpl(child)));
    }
}
