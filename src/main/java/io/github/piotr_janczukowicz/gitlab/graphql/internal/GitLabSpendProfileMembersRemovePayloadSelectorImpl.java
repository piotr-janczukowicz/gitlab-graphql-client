package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSpendProfileMembersRemovePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSpendProfileMembersRemovePayloadSelectorImpl
        implements GitLabSpendProfileMembersRemovePayloadSelector {

    private final Cursor cursor;

    GitLabSpendProfileMembersRemovePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> notMembers(
            final Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection) {
        return cursor.list(
                "notMembers", child -> selection.apply(new GitLabSubscriptionSpendProfileMemberSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> removedMembers(
            final Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection) {
        return cursor.list(
                "removedMembers",
                child -> selection.apply(new GitLabSubscriptionSpendProfileMemberSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R spendProfile(
            final Function<GitLabSubscriptionSpendProfileSelector, R> selection) {
        return cursor.object(
                "spendProfile", child -> selection.apply(new GitLabSubscriptionSpendProfileSelectorImpl(child)));
    }
}
