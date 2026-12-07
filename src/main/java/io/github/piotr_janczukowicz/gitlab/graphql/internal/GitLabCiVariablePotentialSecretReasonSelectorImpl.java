package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiVariablePotentialSecretReasonSelectorImpl implements GitLabCiVariablePotentialSecretReasonSelector {

    private final Cursor cursor;

    GitLabCiVariablePotentialSecretReasonSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabCiVariablePotentialSecretReasonKind kind() {
        return cursor.requiredScalar(
                "kind",
                LeafType.ofEnum(
                        GitLabCiVariablePotentialSecretReasonKind::of,
                        GitLabCiVariablePotentialSecretReasonKind.SECRET_DETECTION_RULE));
    }

    @Override
    public @Nullable String ruleId() {
        return cursor.scalar("ruleId", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }
}
