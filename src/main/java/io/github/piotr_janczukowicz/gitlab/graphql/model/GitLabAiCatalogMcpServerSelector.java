package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiCatalogMcpServerSelector {

    GitLabAiCatalogMcpServerAuthType authType();

    GitLabAiCatalogMcpServerBlockStatus blockStatus(GitLabAiCatalogMcpServerBlockStatusFilter filter);

    GitLabAiCatalogMcpServerBlockStatus blockStatus();

    Instant createdAt();

    boolean currentUserConnected();

    @Nullable String description();

    @Nullable String homepageUrl();

    String id();

    String name();

    @Nullable String oauthClientId();

    <R extends @Nullable Object> R organization(Function<GitLabOrganizationSelector, R> selection);

    GitLabAiCatalogMcpServerTransport transport();

    Instant updatedAt();

    String url();
}
