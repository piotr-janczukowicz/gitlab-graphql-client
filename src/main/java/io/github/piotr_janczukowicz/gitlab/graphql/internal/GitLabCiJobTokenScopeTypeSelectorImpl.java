package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobTokenScopeTypeSelectorImpl implements GitLabCiJobTokenScopeTypeSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabCiJobTokenScopeTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> groupAllowlistAutopopulatedIds() {
        return cursor.requiredScalarList("groupAllowlistAutopopulatedIds", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupsAllowlist(
            final Paging paging, final Function<GitLabCiJobTokenAccessibleGroupSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "groupsAllowlist",
                child -> selection.apply(new GitLabCiJobTokenAccessibleGroupSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int groupsAllowlistCount() {
        return cursor.requiredScalar("groupsAllowlistCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> inboundAllowlist(
            final Paging paging, final Function<GitLabCiJobTokenAccessibleProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "inboundAllowlist",
                child -> selection.apply(new GitLabCiJobTokenAccessibleProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public List<String> inboundAllowlistAutopopulatedIds() {
        return cursor.requiredScalarList("inboundAllowlistAutopopulatedIds", LeafType.STRING);
    }

    @Override
    public int inboundAllowlistCount() {
        return cursor.requiredScalar("inboundAllowlistCount", LeafType.INT);
    }

    @Deprecated(since = "18.0")
    @Override
    public <R extends @Nullable Object> Connection<R> outboundAllowlist(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "outboundAllowlist",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Deprecated(since = "15.9")
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }
}
