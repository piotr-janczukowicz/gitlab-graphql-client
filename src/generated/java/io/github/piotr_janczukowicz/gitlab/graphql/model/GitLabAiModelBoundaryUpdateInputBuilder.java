package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiModelBoundaryUpdateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private Boolean instance;
    private List<String> excludedDeveloperCountries;
    private List<String> blockedFamilies;
    private List<String> blockedProviders;
    private List<GitLabAiModelBoundaryBlockedModelInput> blockedModels;

    private GitLabAiModelBoundaryUpdateInputBuilder() {}

    public static GitLabAiModelBoundaryUpdateInputBuilder builder() {
        return new GitLabAiModelBoundaryUpdateInputBuilder();
    }

    public static GitLabAiModelBoundaryUpdateInputBuilder builder(final GitLabAiModelBoundaryUpdateInput from) {
        return new GitLabAiModelBoundaryUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .instance(from.instance())
                .excludedDeveloperCountries(from.excludedDeveloperCountries())
                .blockedFamilies(from.blockedFamilies())
                .blockedProviders(from.blockedProviders())
                .blockedModels(from.blockedModels());
    }

    public GitLabAiModelBoundaryUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiModelBoundaryUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabAiModelBoundaryUpdateInputBuilder instance(final Boolean instance) {
        this.instance = instance;
        return this;
    }

    public GitLabAiModelBoundaryUpdateInputBuilder excludedDeveloperCountries(final List<String> excludedDeveloperCountries) {
        this.excludedDeveloperCountries = excludedDeveloperCountries;
        return this;
    }

    public GitLabAiModelBoundaryUpdateInputBuilder blockedFamilies(final List<String> blockedFamilies) {
        this.blockedFamilies = blockedFamilies;
        return this;
    }

    public GitLabAiModelBoundaryUpdateInputBuilder blockedProviders(final List<String> blockedProviders) {
        this.blockedProviders = blockedProviders;
        return this;
    }

    public GitLabAiModelBoundaryUpdateInputBuilder blockedModels(final List<GitLabAiModelBoundaryBlockedModelInput> blockedModels) {
        this.blockedModels = blockedModels;
        return this;
    }

    public GitLabAiModelBoundaryUpdateInput build() {
        return new GitLabAiModelBoundaryUpdateInput(clientMutationId, fullPath, instance, excludedDeveloperCountries, blockedFamilies, blockedProviders, blockedModels);
    }
}
