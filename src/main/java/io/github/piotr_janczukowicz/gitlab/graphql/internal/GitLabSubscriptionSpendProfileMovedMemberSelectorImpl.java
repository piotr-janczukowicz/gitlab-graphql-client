package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMovedMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionSpendProfileMovedMemberSelectorImpl
        implements GitLabSubscriptionSpendProfileMovedMemberSelector {

    private final Cursor cursor;

    GitLabSubscriptionSpendProfileMovedMemberSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R previousSpendProfile(
            final Function<GitLabSubscriptionSpendProfileSelector, R> selection) {
        return cursor.requiredObject(
                "previousSpendProfile",
                child -> selection.apply(new GitLabSubscriptionSpendProfileSelectorImpl(child)));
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
