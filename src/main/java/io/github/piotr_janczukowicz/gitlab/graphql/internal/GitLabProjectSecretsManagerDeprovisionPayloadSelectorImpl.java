package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerDeprovisionPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSecretsManagerDeprovisionPayloadSelectorImpl
        implements GitLabProjectSecretsManagerDeprovisionPayloadSelector {

    private final Cursor cursor;

    GitLabProjectSecretsManagerDeprovisionPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R projectSecretsManager(
            final Function<GitLabProjectSecretsManagerSelector, R> selection) {
        return cursor.object(
                "projectSecretsManager", child -> selection.apply(new GitLabProjectSecretsManagerSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabSecretsManagerWriteDenialReason reason() {
        return cursor.scalar(
                "reason",
                LeafType.ofEnum(
                        GitLabSecretsManagerWriteDenialReason::of, GitLabSecretsManagerWriteDenialReason.INELIGIBLE));
    }
}
