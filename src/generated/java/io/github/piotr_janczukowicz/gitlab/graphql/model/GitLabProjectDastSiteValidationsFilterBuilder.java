package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectDastSiteValidationsFilterBuilder {

    private List<String> normalizedTargetUrls;
    private GitLabDastSiteValidationStatusEnum status;

    private GitLabProjectDastSiteValidationsFilterBuilder() {}

    public static GitLabProjectDastSiteValidationsFilterBuilder builder() {
        return new GitLabProjectDastSiteValidationsFilterBuilder();
    }

    public static GitLabProjectDastSiteValidationsFilterBuilder builder(final GitLabProjectDastSiteValidationsFilter from) {
        return new GitLabProjectDastSiteValidationsFilterBuilder()
                .normalizedTargetUrls(from.normalizedTargetUrls())
                .status(from.status());
    }

    public GitLabProjectDastSiteValidationsFilterBuilder normalizedTargetUrls(final List<String> normalizedTargetUrls) {
        this.normalizedTargetUrls = normalizedTargetUrls;
        return this;
    }

    public GitLabProjectDastSiteValidationsFilterBuilder status(final GitLabDastSiteValidationStatusEnum status) {
        this.status = status;
        return this;
    }

    public GitLabProjectDastSiteValidationsFilter build() {
        return new GitLabProjectDastSiteValidationsFilter(normalizedTargetUrls, status);
    }
}
