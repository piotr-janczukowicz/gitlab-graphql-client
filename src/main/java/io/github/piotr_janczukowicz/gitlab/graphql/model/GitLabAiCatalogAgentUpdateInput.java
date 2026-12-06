package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogAgentUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String description,
        @Nullable String name,
        @Deprecated(since = "19.2") @Nullable Boolean isPublic,
        @Experimental @Nullable GitLabAiCatalogItemVisibility visibility,
        @Nullable Boolean release,
        @Nullable String systemPrompt,
        @Nullable List<String> tools,
        @Experimental @Nullable List<String> mcpTools,
        @Nullable String userPrompt,
        @Nullable GitLabAiCatalogVersionBump versionBump,
        @Experimental @Nullable List<String> mcpServers) {
    public GitLabAiCatalogAgentUpdateInput {
        requireNonNull(id, "id");
        tools = ListUtils.copy(tools);
        mcpTools = ListUtils.copy(mcpTools);
        mcpServers = ListUtils.copy(mcpServers);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("description", description)
                .value("name", name)
                .value("public", isPublic)
                .value("visibility", visibility, GitLabAiCatalogItemVisibility::value)
                .value("release", release)
                .value("systemPrompt", systemPrompt)
                .value("tools", tools)
                .value("mcpTools", mcpTools)
                .value("userPrompt", userPrompt)
                .value("versionBump", versionBump, GitLabAiCatalogVersionBump::value)
                .value("mcpServers", mcpServers)
                .build();
    }
}
