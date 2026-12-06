package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabComplianceRequirementInputBuilder {

    private String name;
    private String description;
    private List<GitLabComplianceRequirementsControlInput> complianceRequirementsControls;

    private GitLabComplianceRequirementInputBuilder() {}

    public static GitLabComplianceRequirementInputBuilder builder() {
        return new GitLabComplianceRequirementInputBuilder();
    }

    public static GitLabComplianceRequirementInputBuilder builder(final GitLabComplianceRequirementInput from) {
        return new GitLabComplianceRequirementInputBuilder()
                .name(from.name())
                .description(from.description())
                .complianceRequirementsControls(from.complianceRequirementsControls());
    }

    public GitLabComplianceRequirementInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabComplianceRequirementInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabComplianceRequirementInputBuilder complianceRequirementsControls(final List<GitLabComplianceRequirementsControlInput> complianceRequirementsControls) {
        this.complianceRequirementsControls = complianceRequirementsControls;
        return this;
    }

    public GitLabComplianceRequirementInput build() {
        return new GitLabComplianceRequirementInput(name, description, complianceRequirementsControls);
    }
}
