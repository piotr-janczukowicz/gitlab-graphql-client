package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyAttributesUnionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScheduleTestRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyTypeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityPolicyTypeSelectorImpl implements GitLabSecurityPolicyTypeSelector {

    private final Cursor cursor;

    GitLabSecurityPolicyTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean csp() {
        return cursor.requiredScalar("csp", LeafType.BOOLEAN);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String editPath() {
        return cursor.requiredScalar("editPath", LeafType.STRING);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer linkedProjectsCount() {
        return cursor.scalar("linkedProjectsCount", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R policyAttributes(
            final Function<GitLabPolicyAttributesUnionSelector, R> selection) {
        return cursor.requiredObject(
                "policyAttributes", child -> selection.apply(new GitLabPolicyAttributesUnionSelectorImpl(child)));
    }

    @Override
    public @Nullable String policyConfigurationId() {
        return cursor.scalar("policyConfigurationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R policyScope(
            final Function<GitLabPolicyScopeSelector, R> selection) {
        return cursor.object("policyScope", child -> selection.apply(new GitLabPolicyScopeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> testRuns(
            final Paging paging, final Function<GitLabPolicyScheduleTestRunSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "testRuns",
                child -> selection.apply(new GitLabPolicyScheduleTestRunSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String type() {
        return cursor.scalar("type", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String yaml() {
        return cursor.requiredScalar("yaml", LeafType.STRING);
    }
}
