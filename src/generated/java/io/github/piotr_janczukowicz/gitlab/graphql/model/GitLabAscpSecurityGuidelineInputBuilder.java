package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAscpSecurityGuidelineInputBuilder {

    private String name;
    private String operation;
    private String legitimateUse;
    private String securityBoundary;
    private String businessContext;
    private GitLabAscpSeverity severityIfViolated;

    private GitLabAscpSecurityGuidelineInputBuilder() {}

    public static GitLabAscpSecurityGuidelineInputBuilder builder() {
        return new GitLabAscpSecurityGuidelineInputBuilder();
    }

    public static GitLabAscpSecurityGuidelineInputBuilder builder(final GitLabAscpSecurityGuidelineInput from) {
        return new GitLabAscpSecurityGuidelineInputBuilder()
                .name(from.name())
                .operation(from.operation())
                .legitimateUse(from.legitimateUse())
                .securityBoundary(from.securityBoundary())
                .businessContext(from.businessContext())
                .severityIfViolated(from.severityIfViolated());
    }

    public GitLabAscpSecurityGuidelineInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAscpSecurityGuidelineInputBuilder operation(final String operation) {
        this.operation = operation;
        return this;
    }

    public GitLabAscpSecurityGuidelineInputBuilder legitimateUse(final String legitimateUse) {
        this.legitimateUse = legitimateUse;
        return this;
    }

    public GitLabAscpSecurityGuidelineInputBuilder securityBoundary(final String securityBoundary) {
        this.securityBoundary = securityBoundary;
        return this;
    }

    public GitLabAscpSecurityGuidelineInputBuilder businessContext(final String businessContext) {
        this.businessContext = businessContext;
        return this;
    }

    public GitLabAscpSecurityGuidelineInputBuilder severityIfViolated(final GitLabAscpSeverity severityIfViolated) {
        this.severityIfViolated = severityIfViolated;
        return this;
    }

    public GitLabAscpSecurityGuidelineInput build() {
        return new GitLabAscpSecurityGuidelineInput(name, operation, legitimateUse, securityBoundary, businessContext, severityIfViolated);
    }
}
