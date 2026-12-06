package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabComplianceRequirementsControlInputBuilder {

    private String name;
    private String expression;
    private String controlType;
    private String externalControlName;
    private String externalUrl;
    private String secretToken;
    private Boolean pingEnabled;

    private GitLabComplianceRequirementsControlInputBuilder() {}

    public static GitLabComplianceRequirementsControlInputBuilder builder() {
        return new GitLabComplianceRequirementsControlInputBuilder();
    }

    public static GitLabComplianceRequirementsControlInputBuilder builder(final GitLabComplianceRequirementsControlInput from) {
        return new GitLabComplianceRequirementsControlInputBuilder()
                .name(from.name())
                .expression(from.expression())
                .controlType(from.controlType())
                .externalControlName(from.externalControlName())
                .externalUrl(from.externalUrl())
                .secretToken(from.secretToken())
                .pingEnabled(from.pingEnabled());
    }

    public GitLabComplianceRequirementsControlInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabComplianceRequirementsControlInputBuilder expression(final String expression) {
        this.expression = expression;
        return this;
    }

    public GitLabComplianceRequirementsControlInputBuilder controlType(final String controlType) {
        this.controlType = controlType;
        return this;
    }

    public GitLabComplianceRequirementsControlInputBuilder externalControlName(final String externalControlName) {
        this.externalControlName = externalControlName;
        return this;
    }

    public GitLabComplianceRequirementsControlInputBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabComplianceRequirementsControlInputBuilder secretToken(final String secretToken) {
        this.secretToken = secretToken;
        return this;
    }

    public GitLabComplianceRequirementsControlInputBuilder pingEnabled(final Boolean pingEnabled) {
        this.pingEnabled = pingEnabled;
        return this;
    }

    public GitLabComplianceRequirementsControlInput build() {
        return new GitLabComplianceRequirementsControlInput(name, expression, controlType, externalControlName, externalUrl, secretToken, pingEnabled);
    }
}
