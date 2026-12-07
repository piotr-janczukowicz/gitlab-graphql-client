package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionSpendProfileMemberErrorSelectorImpl
        implements GitLabSubscriptionSpendProfileMemberErrorSelector {

    private final Cursor cursor;

    GitLabSubscriptionSpendProfileMemberErrorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R currentSpendProfile(
            final Function<GitLabSubscriptionSpendProfileSelector, R> selection) {
        return cursor.object(
                "currentSpendProfile", child -> selection.apply(new GitLabSubscriptionSpendProfileSelectorImpl(child)));
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public GitLabSubscriptionSpendProfileMemberErrorReason reason() {
        return cursor.requiredScalar(
                "reason",
                LeafType.ofEnum(
                        GitLabSubscriptionSpendProfileMemberErrorReason::of,
                        GitLabSubscriptionSpendProfileMemberErrorReason.IN_OTHER_SPEND_PROFILE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String userId() {
        return cursor.requiredScalar("userId", LeafType.STRING);
    }
}
