package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabComplianceFrameworkProjectInputBuilder {

    private List<Integer> addProjects;
    private List<Integer> removeProjects;

    private GitLabComplianceFrameworkProjectInputBuilder() {}

    public static GitLabComplianceFrameworkProjectInputBuilder builder() {
        return new GitLabComplianceFrameworkProjectInputBuilder();
    }

    public static GitLabComplianceFrameworkProjectInputBuilder builder(final GitLabComplianceFrameworkProjectInput from) {
        return new GitLabComplianceFrameworkProjectInputBuilder()
                .addProjects(from.addProjects())
                .removeProjects(from.removeProjects());
    }

    public GitLabComplianceFrameworkProjectInputBuilder addProjects(final List<Integer> addProjects) {
        this.addProjects = addProjects;
        return this;
    }

    public GitLabComplianceFrameworkProjectInputBuilder removeProjects(final List<Integer> removeProjects) {
        this.removeProjects = removeProjects;
        return this;
    }

    public GitLabComplianceFrameworkProjectInput build() {
        return new GitLabComplianceFrameworkProjectInput(addProjects, removeProjects);
    }
}
