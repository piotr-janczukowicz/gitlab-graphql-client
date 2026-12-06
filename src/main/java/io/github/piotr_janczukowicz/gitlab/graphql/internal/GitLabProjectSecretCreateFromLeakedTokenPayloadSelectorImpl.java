package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretCreateFromLeakedTokenPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSecretCreateFromLeakedTokenPayloadSelectorImpl
        implements GitLabProjectSecretCreateFromLeakedTokenPayloadSelector {

    private final Cursor cursor;

    GitLabProjectSecretCreateFromLeakedTokenPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R projectSecret(
            final Function<GitLabProjectSecretSelector, R> selection) {
        return cursor.object("projectSecret", child -> selection.apply(new GitLabProjectSecretSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabSecretsManagerWriteDenialReason reason() {
        return cursor.scalar(
                "reason",
                LeafType.ofEnum(
                        GitLabSecretsManagerWriteDenialReason::of, GitLabSecretsManagerWriteDenialReason.INELIGIBLE));
    }
}
