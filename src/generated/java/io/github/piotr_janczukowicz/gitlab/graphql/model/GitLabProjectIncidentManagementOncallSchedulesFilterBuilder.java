package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectIncidentManagementOncallSchedulesFilterBuilder {

    private List<String> iids;

    private GitLabProjectIncidentManagementOncallSchedulesFilterBuilder() {}

    public static GitLabProjectIncidentManagementOncallSchedulesFilterBuilder builder() {
        return new GitLabProjectIncidentManagementOncallSchedulesFilterBuilder();
    }

    public static GitLabProjectIncidentManagementOncallSchedulesFilterBuilder builder(final GitLabProjectIncidentManagementOncallSchedulesFilter from) {
        return new GitLabProjectIncidentManagementOncallSchedulesFilterBuilder()
                .iids(from.iids());
    }

    public GitLabProjectIncidentManagementOncallSchedulesFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectIncidentManagementOncallSchedulesFilter build() {
        return new GitLabProjectIncidentManagementOncallSchedulesFilter(iids);
    }
}
