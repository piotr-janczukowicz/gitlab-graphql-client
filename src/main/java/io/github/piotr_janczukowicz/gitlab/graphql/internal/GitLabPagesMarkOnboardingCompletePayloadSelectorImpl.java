package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPagesMarkOnboardingCompletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabPagesMarkOnboardingCompletePayloadSelectorImpl
        implements GitLabPagesMarkOnboardingCompletePayloadSelector {

    private final Cursor cursor;

    GitLabPagesMarkOnboardingCompletePayloadSelectorImpl(final Cursor cursor) {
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
    public boolean onboardingComplete() {
        return cursor.requiredScalar("onboardingComplete", LeafType.BOOLEAN);
    }
}
