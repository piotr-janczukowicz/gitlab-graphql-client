package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder {

    private String parentId;
    private Boolean includeDescendants;
    private Boolean adminLocked;
    private List<GitLabDuoAvailability> duoAvailability;
    private String search;

    private GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder() {}

    public static GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder builder() {
        return new GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder();
    }

    public static GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder builder(final GitLabQueryAdminDuoAvailabilityNamespacesFilter from) {
        return new GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder()
                .parentId(from.parentId())
                .includeDescendants(from.includeDescendants())
                .adminLocked(from.adminLocked())
                .duoAvailability(from.duoAvailability())
                .search(from.search());
    }

    public GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder parentId(final String parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder adminLocked(final Boolean adminLocked) {
        this.adminLocked = adminLocked;
        return this;
    }

    public GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder duoAvailability(final List<GitLabDuoAvailability> duoAvailability) {
        this.duoAvailability = duoAvailability;
        return this;
    }

    public GitLabQueryAdminDuoAvailabilityNamespacesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryAdminDuoAvailabilityNamespacesFilter build() {
        return new GitLabQueryAdminDuoAvailabilityNamespacesFilter(parentId, includeDescendants, adminLocked, duoAvailability, search);
    }
}
