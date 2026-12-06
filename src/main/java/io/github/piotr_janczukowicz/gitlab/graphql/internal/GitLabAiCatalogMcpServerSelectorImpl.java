package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerAuthType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerBlockStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerBlockStatusFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerBlockStatusFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerTransport;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogMcpServerSelectorImpl implements GitLabAiCatalogMcpServerSelector {

    private final Cursor cursor;

    GitLabAiCatalogMcpServerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAiCatalogMcpServerAuthType authType() {
        return cursor.requiredScalar(
                "authType",
                LeafType.ofEnum(GitLabAiCatalogMcpServerAuthType::of, GitLabAiCatalogMcpServerAuthType.OAUTH));
    }

    @Override
    public GitLabAiCatalogMcpServerBlockStatus blockStatus(final GitLabAiCatalogMcpServerBlockStatusFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.requiredScalar(
                "blockStatus",
                LeafType.ofEnum(GitLabAiCatalogMcpServerBlockStatus::of, GitLabAiCatalogMcpServerBlockStatus.ACTIVE),
                Argument.of("groupFullPath", "ID", filter.groupFullPath()),
                Argument.of("projectFullPath", "ID", filter.projectFullPath()));
    }

    @Override
    public GitLabAiCatalogMcpServerBlockStatus blockStatus() {
        return blockStatus(
                GitLabAiCatalogMcpServerBlockStatusFilterBuilder.builder().build());
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean currentUserConnected() {
        return cursor.requiredScalar("currentUserConnected", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String homepageUrl() {
        return cursor.scalar("homepageUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String oauthClientId() {
        return cursor.scalar("oauthClientId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R organization(final Function<GitLabOrganizationSelector, R> selection) {
        return cursor.requiredObject(
                "organization", child -> selection.apply(new GitLabOrganizationSelectorImpl(child)));
    }

    @Override
    public GitLabAiCatalogMcpServerTransport transport() {
        return cursor.requiredScalar(
                "transport",
                LeafType.ofEnum(GitLabAiCatalogMcpServerTransport::of, GitLabAiCatalogMcpServerTransport.HTTP));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
