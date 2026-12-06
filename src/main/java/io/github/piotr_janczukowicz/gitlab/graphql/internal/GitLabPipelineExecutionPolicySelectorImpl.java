package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineExecutionPolicySelectorImpl implements GitLabPipelineExecutionPolicySelector {

    private final Cursor cursor;

    GitLabPipelineExecutionPolicySelectorImpl(final Cursor cursor) {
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
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String policyBlobFilePath() {
        return cursor.requiredScalar("policyBlobFilePath", LeafType.STRING);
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
    public <R extends @Nullable Object> R source(final Function<GitLabSecurityPolicySourceSelector, R> selection) {
        return cursor.requiredObject(
                "source", child -> selection.apply(new GitLabSecurityPolicySourceSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public List<String> warnings() {
        return cursor.requiredScalarList("warnings", LeafType.STRING);
    }

    @Override
    public String yaml() {
        return cursor.requiredScalar("yaml", LeafType.STRING);
    }
}
