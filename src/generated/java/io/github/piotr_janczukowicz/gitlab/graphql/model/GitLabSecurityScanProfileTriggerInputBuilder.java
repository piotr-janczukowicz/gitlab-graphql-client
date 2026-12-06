package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityScanProfileTriggerInputBuilder {

    private GitLabScanProfileTriggerType triggerType;
    private GitLabSecurityScanProfileConfigurationInput configuration;

    private GitLabSecurityScanProfileTriggerInputBuilder() {}

    public static GitLabSecurityScanProfileTriggerInputBuilder builder() {
        return new GitLabSecurityScanProfileTriggerInputBuilder();
    }

    public static GitLabSecurityScanProfileTriggerInputBuilder builder(final GitLabSecurityScanProfileTriggerInput from) {
        return new GitLabSecurityScanProfileTriggerInputBuilder()
                .triggerType(from.triggerType())
                .configuration(from.configuration());
    }

    public GitLabSecurityScanProfileTriggerInputBuilder triggerType(final GitLabScanProfileTriggerType triggerType) {
        this.triggerType = triggerType;
        return this;
    }

    public GitLabSecurityScanProfileTriggerInputBuilder configuration(final GitLabSecurityScanProfileConfigurationInput configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitLabSecurityScanProfileTriggerInput build() {
        return new GitLabSecurityScanProfileTriggerInput(triggerType, configuration);
    }
}
