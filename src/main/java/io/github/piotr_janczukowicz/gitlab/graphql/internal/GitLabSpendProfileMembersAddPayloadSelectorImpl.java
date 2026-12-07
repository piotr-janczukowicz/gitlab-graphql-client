package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSpendProfileMembersAddPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMovedMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSpendProfileMembersAddPayloadSelectorImpl implements GitLabSpendProfileMembersAddPayloadSelector {

    private final Cursor cursor;

    GitLabSpendProfileMembersAddPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> addedMembers(
            final Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection) {
        return cursor.list(
                "addedMembers", child -> selection.apply(new GitLabSubscriptionSpendProfileMemberSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> alreadyMembers(
            final Function<GitLabSubscriptionSpendProfileMemberSelector, R> selection) {
        return cursor.list(
                "alreadyMembers",
                child -> selection.apply(new GitLabSubscriptionSpendProfileMemberSelectorImpl(child)));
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
    public <R extends @Nullable Object> List<R> memberErrors(
            final Function<GitLabSubscriptionSpendProfileMemberErrorSelector, R> selection) {
        return cursor.requiredList(
                "memberErrors",
                child -> selection.apply(new GitLabSubscriptionSpendProfileMemberErrorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> movedMembers(
            final Function<GitLabSubscriptionSpendProfileMovedMemberSelector, R> selection) {
        return cursor.list(
                "movedMembers",
                child -> selection.apply(new GitLabSubscriptionSpendProfileMovedMemberSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R spendProfile(
            final Function<GitLabSubscriptionSpendProfileSelector, R> selection) {
        return cursor.object(
                "spendProfile", child -> selection.apply(new GitLabSubscriptionSpendProfileSelectorImpl(child)));
    }
}
