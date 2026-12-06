package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiCatalogAgentUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String description;
    private String name;
    private Boolean isPublic;
    private GitLabAiCatalogItemVisibility visibility;
    private Boolean release;
    private String systemPrompt;
    private List<String> tools;
    private List<String> mcpTools;
    private String userPrompt;
    private GitLabAiCatalogVersionBump versionBump;
    private List<String> mcpServers;

    private GitLabAiCatalogAgentUpdateInputBuilder() {}

    public static GitLabAiCatalogAgentUpdateInputBuilder builder() {
        return new GitLabAiCatalogAgentUpdateInputBuilder();
    }

    public static GitLabAiCatalogAgentUpdateInputBuilder builder(final GitLabAiCatalogAgentUpdateInput from) {
        return new GitLabAiCatalogAgentUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .description(from.description())
                .name(from.name())
                .isPublic(from.isPublic())
                .visibility(from.visibility())
                .release(from.release())
                .systemPrompt(from.systemPrompt())
                .tools(from.tools())
                .mcpTools(from.mcpTools())
                .userPrompt(from.userPrompt())
                .versionBump(from.versionBump())
                .mcpServers(from.mcpServers());
    }

    public GitLabAiCatalogAgentUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder visibility(final GitLabAiCatalogItemVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder release(final Boolean release) {
        this.release = release;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder systemPrompt(final String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder mcpTools(final List<String> mcpTools) {
        this.mcpTools = mcpTools;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder userPrompt(final String userPrompt) {
        this.userPrompt = userPrompt;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder versionBump(final GitLabAiCatalogVersionBump versionBump) {
        this.versionBump = versionBump;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInputBuilder mcpServers(final List<String> mcpServers) {
        this.mcpServers = mcpServers;
        return this;
    }

    public GitLabAiCatalogAgentUpdateInput build() {
        return new GitLabAiCatalogAgentUpdateInput(clientMutationId, id, description, name, isPublic, visibility, release, systemPrompt, tools, mcpTools, userPrompt, versionBump, mcpServers);
    }
}
