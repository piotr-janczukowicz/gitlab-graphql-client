package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOncallRotationActivePeriodInputTypeBuilder {

    private String startTime;
    private String endTime;

    private GitLabOncallRotationActivePeriodInputTypeBuilder() {}

    public static GitLabOncallRotationActivePeriodInputTypeBuilder builder() {
        return new GitLabOncallRotationActivePeriodInputTypeBuilder();
    }

    public static GitLabOncallRotationActivePeriodInputTypeBuilder builder(final GitLabOncallRotationActivePeriodInputType from) {
        return new GitLabOncallRotationActivePeriodInputTypeBuilder()
                .startTime(from.startTime())
                .endTime(from.endTime());
    }

    public GitLabOncallRotationActivePeriodInputTypeBuilder startTime(final String startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabOncallRotationActivePeriodInputTypeBuilder endTime(final String endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabOncallRotationActivePeriodInputType build() {
        return new GitLabOncallRotationActivePeriodInputType(startTime, endTime);
    }
}
