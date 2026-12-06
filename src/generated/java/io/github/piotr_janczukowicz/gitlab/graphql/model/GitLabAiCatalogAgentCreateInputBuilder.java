package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiCatalogAgentCreateInputBuilder {

    private String clientMutationId;
    private String description;
    private String name;
    private String projectId;
    private Boolean isPublic;
    private GitLabAiCatalogItemVisibility visibility;
    private Boolean release;
    private String systemPrompt;
    private List<String> tools;
    private List<String> mcpTools;
    private String userPrompt;
    private List<String> mcpServers;

    private GitLabAiCatalogAgentCreateInputBuilder() {}

    public static GitLabAiCatalogAgentCreateInputBuilder builder() {
        return new GitLabAiCatalogAgentCreateInputBuilder();
    }

    public static GitLabAiCatalogAgentCreateInputBuilder builder(final GitLabAiCatalogAgentCreateInput from) {
        return new GitLabAiCatalogAgentCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .name(from.name())
                .projectId(from.projectId())
                .isPublic(from.isPublic())
                .visibility(from.visibility())
                .release(from.release())
                .systemPrompt(from.systemPrompt())
                .tools(from.tools())
                .mcpTools(from.mcpTools())
                .userPrompt(from.userPrompt())
                .mcpServers(from.mcpServers());
    }

    public GitLabAiCatalogAgentCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder visibility(final GitLabAiCatalogItemVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder release(final Boolean release) {
        this.release = release;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder systemPrompt(final String systemPrompt) {
        this.systemPrompt = systemPrompt;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder tools(final List<String> tools) {
        this.tools = tools;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder mcpTools(final List<String> mcpTools) {
        this.mcpTools = mcpTools;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder userPrompt(final String userPrompt) {
        this.userPrompt = userPrompt;
        return this;
    }

    public GitLabAiCatalogAgentCreateInputBuilder mcpServers(final List<String> mcpServers) {
        this.mcpServers = mcpServers;
        return this;
    }

    public GitLabAiCatalogAgentCreateInput build() {
        return new GitLabAiCatalogAgentCreateInput(clientMutationId, description, name, projectId, isPublic, visibility, release, systemPrompt, tools, mcpTools, userPrompt, mcpServers);
    }
}
