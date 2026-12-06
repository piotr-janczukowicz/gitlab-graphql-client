package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogAgentCreateInput(
        @Nullable String clientMutationId,
        String description,
        String name,
        String projectId,
        @Deprecated(since = "19.2") @Nullable Boolean isPublic,
        @Experimental @Nullable GitLabAiCatalogItemVisibility visibility,
        @Nullable Boolean release,
        String systemPrompt,
        @Nullable List<String> tools,
        @Experimental @Nullable List<String> mcpTools,
        @Nullable String userPrompt,
        @Experimental @Nullable List<String> mcpServers) {
    public GitLabAiCatalogAgentCreateInput {
        requireNonNull(description, "description");
        requireNonNull(name, "name");
        requireNonNull(projectId, "projectId");
        requireNonNull(systemPrompt, "systemPrompt");
        tools = ListUtils.copy(tools);
        mcpTools = ListUtils.copy(mcpTools);
        mcpServers = ListUtils.copy(mcpServers);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("name", name)
                .value("projectId", projectId)
                .value("public", isPublic)
                .value("visibility", visibility, GitLabAiCatalogItemVisibility::value)
                .value("release", release)
                .value("systemPrompt", systemPrompt)
                .value("tools", tools)
                .value("mcpTools", mcpTools)
                .value("userPrompt", userPrompt)
                .value("mcpServers", mcpServers)
                .build();
    }
}
