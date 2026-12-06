package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceVariableSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkspaceSelectorImpl implements GitLabWorkspaceSelector {

    private final Cursor cursor;

    GitLabWorkspaceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String actualState() {
        return cursor.requiredScalar("actualState", LeafType.STRING);
    }

    @Override
    public Instant actualStateUpdatedAt() {
        return cursor.requiredScalar("actualStateUpdatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R clusterAgent(final Function<GitLabClusterAgentSelector, R> selection) {
        return cursor.requiredObject(
                "clusterAgent", child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer deploymentResourceVersion() {
        return cursor.scalar("deploymentResourceVersion", LeafType.INT);
    }

    @Override
    public String desiredState() {
        return cursor.requiredScalar("desiredState", LeafType.STRING);
    }

    @Override
    public Instant desiredStateUpdatedAt() {
        return cursor.requiredScalar("desiredStateUpdatedAt", LeafType.INSTANT);
    }

    @Override
    public String devfile() {
        return cursor.requiredScalar("devfile", LeafType.STRING);
    }

    @Override
    public @Nullable String devfilePath() {
        return cursor.scalar("devfilePath", LeafType.STRING);
    }

    @Deprecated(since = "17.8")
    @Override
    public String devfileRef() {
        return cursor.requiredScalar("devfileRef", LeafType.STRING);
    }

    @Deprecated(since = "17.8")
    @Override
    public @Nullable String devfileWebUrl() {
        return cursor.scalar("devfileWebUrl", LeafType.STRING);
    }

    @Deprecated(since = "17.5")
    @Override
    public String editor() {
        return cursor.requiredScalar("editor", LeafType.STRING);
    }

    @Override
    public boolean forceIncludeAllResources() {
        return cursor.requiredScalar("forceIncludeAllResources", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Deprecated(since = "17.9")
    @Override
    public int maxHoursBeforeTermination() {
        return cursor.requiredScalar("maxHoursBeforeTermination", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String namespace() {
        return cursor.requiredScalar("namespace", LeafType.STRING);
    }

    @Override
    public String processedDevfile() {
        return cursor.requiredScalar("processedDevfile", LeafType.STRING);
    }

    @Override
    public String projectId() {
        return cursor.requiredScalar("projectId", LeafType.STRING);
    }

    @Override
    public String projectRef() {
        return cursor.requiredScalar("projectRef", LeafType.STRING);
    }

    @Override
    public @Nullable Instant respondedToAgentAt() {
        return cursor.scalar("respondedToAgentAt", LeafType.INSTANT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workspaceVariables(
            final Paging paging, final Function<GitLabWorkspaceVariableSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "workspaceVariables",
                child -> selection.apply(new GitLabWorkspaceVariableSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public int workspacesAgentConfigVersion() {
        return cursor.requiredScalar("workspacesAgentConfigVersion", LeafType.INT);
    }
}
