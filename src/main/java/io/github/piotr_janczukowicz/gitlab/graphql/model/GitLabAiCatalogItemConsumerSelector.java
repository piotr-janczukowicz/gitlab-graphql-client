package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiCatalogItemConsumerSelector {

    GitLabAiCatalogItemConsumerKind consumerKind();

    @Nullable Boolean enabled();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.4")
    <R extends @Nullable Object> @Nullable R flowTrigger(Function<GitLabAiFlowTriggerTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> flowTriggers(Function<GitLabAiFlowTriggerTypeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R item(Function<GitLabAiCatalogItemSelector, R> selection);

    <R extends @Nullable Object> @Nullable R organization(Function<GitLabOrganizationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R parentItemConsumer(
            Function<GitLabAiCatalogItemConsumerSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pinnedItemVersion(
            Function<GitLabAiCatalogItemVersionSelector, R> selection);

    @Nullable String pinnedVersionPrefix();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R serviceAccount(Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R softwareFactoryUpdate(
            Function<GitLabAiCatalogSoftwareFactoryUpdateSelector, R> selection);

    <R extends @Nullable Object> R userPermissions(
            Function<GitLabAiCatalogItemConsumerPermissionsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> variables(Function<GitLabAiCatalogItemConsumerVariableSelector, R> selection);

    @Nullable String webPath();
}
