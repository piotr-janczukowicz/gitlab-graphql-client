package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSoftwareFactorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogItemConsumerSelectorImpl implements GitLabAiCatalogItemConsumerSelector {

    private final Cursor cursor;

    GitLabAiCatalogItemConsumerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAiCatalogItemConsumerKind consumerKind() {
        return cursor.requiredScalar(
                "consumerKind",
                LeafType.ofEnum(GitLabAiCatalogItemConsumerKind::of, GitLabAiCatalogItemConsumerKind.DIRECT));
    }

    @Override
    public @Nullable Boolean enabled() {
        return cursor.scalar("enabled", LeafType.BOOLEAN);
    }

    @Deprecated(since = "19.4")
    @Override
    public <R extends @Nullable Object> @Nullable R flowTrigger(
            final Function<GitLabAiFlowTriggerTypeSelector, R> selection) {
        return cursor.object("flowTrigger", child -> selection.apply(new GitLabAiFlowTriggerTypeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> flowTriggers(
            final Function<GitLabAiFlowTriggerTypeSelector, R> selection) {
        return cursor.list("flowTriggers", child -> selection.apply(new GitLabAiFlowTriggerTypeSelectorImpl(child)));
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
    public <R extends @Nullable Object> @Nullable R item(final Function<GitLabAiCatalogItemSelector, R> selection) {
        return cursor.object("item", child -> selection.apply(new GitLabAiCatalogItemSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organization(
            final Function<GitLabOrganizationSelector, R> selection) {
        return cursor.object("organization", child -> selection.apply(new GitLabOrganizationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R parentItemConsumer(
            final Function<GitLabAiCatalogItemConsumerSelector, R> selection) {
        return cursor.object(
                "parentItemConsumer", child -> selection.apply(new GitLabAiCatalogItemConsumerSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pinnedItemVersion(
            final Function<GitLabAiCatalogItemVersionSelector, R> selection) {
        return cursor.object(
                "pinnedItemVersion", child -> selection.apply(new GitLabAiCatalogItemVersionSelectorImpl(child)));
    }

    @Override
    public @Nullable String pinnedVersionPrefix() {
        return cursor.scalar("pinnedVersionPrefix", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R serviceAccount(
            final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("serviceAccount", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R softwareFactory(
            final Function<GitLabAiCatalogItemConsumerSoftwareFactorySelector, R> selection) {
        return cursor.object(
                "softwareFactory",
                child -> selection.apply(new GitLabAiCatalogItemConsumerSoftwareFactorySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabAiCatalogItemConsumerPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabAiCatalogItemConsumerPermissionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> variables(
            final Function<GitLabAiCatalogItemConsumerVariableSelector, R> selection) {
        return cursor.list(
                "variables", child -> selection.apply(new GitLabAiCatalogItemConsumerVariableSelectorImpl(child)));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }
}
