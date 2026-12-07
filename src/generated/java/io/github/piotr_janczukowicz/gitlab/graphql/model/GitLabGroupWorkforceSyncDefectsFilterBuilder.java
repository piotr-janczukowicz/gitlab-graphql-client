package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkforceSyncDefectsFilterBuilder {

    private GitLabWorkforceSyncDefectSubjectKind subjectKind;

    private GitLabGroupWorkforceSyncDefectsFilterBuilder() {}

    public static GitLabGroupWorkforceSyncDefectsFilterBuilder builder() {
        return new GitLabGroupWorkforceSyncDefectsFilterBuilder();
    }

    public static GitLabGroupWorkforceSyncDefectsFilterBuilder builder(final GitLabGroupWorkforceSyncDefectsFilter from) {
        return new GitLabGroupWorkforceSyncDefectsFilterBuilder()
                .subjectKind(from.subjectKind());
    }

    public GitLabGroupWorkforceSyncDefectsFilterBuilder subjectKind(final GitLabWorkforceSyncDefectSubjectKind subjectKind) {
        this.subjectKind = subjectKind;
        return this;
    }

    public GitLabGroupWorkforceSyncDefectsFilter build() {
        return new GitLabGroupWorkforceSyncDefectsFilter(subjectKind);
    }
}
