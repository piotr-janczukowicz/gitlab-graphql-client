package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabComplianceStandardsAdherenceInputBuilder {

    private GitLabComplianceStandardsAdherenceCheckName checkName;
    private GitLabComplianceStandardsAdherenceStandard standard;
    private List<String> projectIds;

    private GitLabComplianceStandardsAdherenceInputBuilder() {}

    public static GitLabComplianceStandardsAdherenceInputBuilder builder() {
        return new GitLabComplianceStandardsAdherenceInputBuilder();
    }

    public static GitLabComplianceStandardsAdherenceInputBuilder builder(final GitLabComplianceStandardsAdherenceInput from) {
        return new GitLabComplianceStandardsAdherenceInputBuilder()
                .checkName(from.checkName())
                .standard(from.standard())
                .projectIds(from.projectIds());
    }

    public GitLabComplianceStandardsAdherenceInputBuilder checkName(final GitLabComplianceStandardsAdherenceCheckName checkName) {
        this.checkName = checkName;
        return this;
    }

    public GitLabComplianceStandardsAdherenceInputBuilder standard(final GitLabComplianceStandardsAdherenceStandard standard) {
        this.standard = standard;
        return this;
    }

    public GitLabComplianceStandardsAdherenceInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabComplianceStandardsAdherenceInput build() {
        return new GitLabComplianceStandardsAdherenceInput(checkName, standard, projectIds);
    }
}
