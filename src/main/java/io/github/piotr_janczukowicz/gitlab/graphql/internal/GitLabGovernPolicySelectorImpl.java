package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyViolationDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGovernPolicySelectorImpl implements GitLabGovernPolicySelector {

    private final Cursor cursor;

    GitLabGovernPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<GitLabJson> actions() {
        return cursor.scalarList("actions", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean inherited() {
        return cursor.requiredScalar("inherited", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String lifecycleState() {
        return cursor.scalar("lifecycleState", LeafType.STRING);
    }

    @Override
    public @Nullable String mode() {
        return cursor.scalar("mode", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Integer namespaceId() {
        return cursor.scalar("namespaceId", LeafType.INT);
    }

    @Override
    public int organizationId() {
        return cursor.requiredScalar("organizationId", LeafType.INT);
    }

    @Override
    public @Nullable String policyRego() {
        return cursor.scalar("policyRego", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabJson policyScope() {
        return cursor.scalar("policyScope", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public List<GitLabJson> rules() {
        return cursor.scalarList("rules", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public List<String> scopeDimensions() {
        return cursor.scalarList("scopeDimensions", LeafType.STRING);
    }

    @Override
    public @Nullable String scopeRego() {
        return cursor.scalar("scopeRego", LeafType.STRING);
    }

    @Override
    public String triggerType() {
        return cursor.requiredScalar("triggerType", LeafType.STRING);
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer version() {
        return cursor.scalar("version", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> violationDetails(
            final Function<GitLabGovernPolicyViolationDetailSelector, R> selection) {
        return cursor.list(
                "violationDetails", child -> selection.apply(new GitLabGovernPolicyViolationDetailSelectorImpl(child)));
    }
}
