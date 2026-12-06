package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresencePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSourceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowTriggerSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowAgentPresenceSelectorImpl implements GitLabDuoWorkflowAgentPresenceSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowAgentPresenceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String agentCatalogWebPath() {
        return cursor.scalar("agentCatalogWebPath", LeafType.STRING);
    }

    @Override
    public @Nullable String agentName() {
        return cursor.scalar("agentName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R flowTrigger(
            final Function<GitLabAiFlowTriggerTypeSelector, R> selection) {
        return cursor.object("flowTrigger", child -> selection.apply(new GitLabAiFlowTriggerTypeSelectorImpl(child)));
    }

    @Override
    public String sessionId() {
        return cursor.requiredScalar("sessionId", LeafType.STRING);
    }

    @Override
    public @Nullable String sessionWebPath() {
        return cursor.scalar("sessionWebPath", LeafType.STRING);
    }

    @Override
    public @Nullable String sourceLink() {
        return cursor.scalar("sourceLink", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDuoWorkflowSourceType sourceType() {
        return cursor.scalar(
                "sourceType", LeafType.ofEnum(GitLabDuoWorkflowSourceType::of, GitLabDuoWorkflowSourceType.SLACK));
    }

    @Override
    public @Nullable GitLabDuoWorkflowTriggerSource triggerSource() {
        return cursor.scalar(
                "triggerSource",
                LeafType.ofEnum(GitLabDuoWorkflowTriggerSource::of, GitLabDuoWorkflowTriggerSource.HUMAN));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabDuoWorkflowAgentPresencePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabDuoWorkflowAgentPresencePermissionsSelectorImpl(child)));
    }
}
