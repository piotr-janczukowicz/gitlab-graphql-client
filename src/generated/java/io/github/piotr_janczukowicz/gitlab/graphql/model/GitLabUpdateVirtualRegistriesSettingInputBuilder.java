package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateVirtualRegistriesSettingInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private Boolean enabled;

    private GitLabUpdateVirtualRegistriesSettingInputBuilder() {}

    public static GitLabUpdateVirtualRegistriesSettingInputBuilder builder() {
        return new GitLabUpdateVirtualRegistriesSettingInputBuilder();
    }

    public static GitLabUpdateVirtualRegistriesSettingInputBuilder builder(final GitLabUpdateVirtualRegistriesSettingInput from) {
        return new GitLabUpdateVirtualRegistriesSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .enabled(from.enabled());
    }

    public GitLabUpdateVirtualRegistriesSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateVirtualRegistriesSettingInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabUpdateVirtualRegistriesSettingInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabUpdateVirtualRegistriesSettingInput build() {
        return new GitLabUpdateVirtualRegistriesSettingInput(clientMutationId, fullPath, enabled);
    }
}
