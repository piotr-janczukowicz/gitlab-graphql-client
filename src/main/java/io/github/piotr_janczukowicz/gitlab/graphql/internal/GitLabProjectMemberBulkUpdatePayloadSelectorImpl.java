package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberApprovalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectMemberBulkUpdatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectMemberSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectMemberBulkUpdatePayloadSelectorImpl implements GitLabProjectMemberBulkUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabProjectMemberBulkUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> projectMembers(
            final Function<GitLabProjectMemberSelector, R> selection) {
        return cursor.list("projectMembers", child -> selection.apply(new GitLabProjectMemberSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> queuedMemberApprovals(
            final Paging paging, final Function<GitLabMemberApprovalSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "queuedMemberApprovals",
                child -> selection.apply(new GitLabMemberApprovalSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
