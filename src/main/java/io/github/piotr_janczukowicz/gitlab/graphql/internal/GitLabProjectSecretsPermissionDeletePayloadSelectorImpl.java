package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsPermissionDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSecretsPermissionDeletePayloadSelectorImpl
        implements GitLabProjectSecretsPermissionDeletePayloadSelector {

    private final Cursor cursor;

    GitLabProjectSecretsPermissionDeletePayloadSelectorImpl(final Cursor cursor) {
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
            final Function<GitLabProjectSecretsPermissionSelector, R> selection) {
        return cursor.object(
                "secretsPermission", child -> selection.apply(new GitLabProjectSecretsPermissionSelectorImpl(child)));
    }
}
