package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerDeprovisionPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupSecretsManagerDeprovisionPayloadSelectorImpl
        implements GitLabGroupSecretsManagerDeprovisionPayloadSelector {

    private final Cursor cursor;

    GitLabGroupSecretsManagerDeprovisionPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R groupSecretsManager(
            final Function<GitLabGroupSecretsManagerSelector, R> selection) {
        return cursor.object(
                "groupSecretsManager", child -> selection.apply(new GitLabGroupSecretsManagerSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabSecretsManagerWriteDenialReason reason() {
        return cursor.scalar(
                "reason",
                LeafType.ofEnum(
                        GitLabSecretsManagerWriteDenialReason::of, GitLabSecretsManagerWriteDenialReason.INELIGIBLE));
    }
}
