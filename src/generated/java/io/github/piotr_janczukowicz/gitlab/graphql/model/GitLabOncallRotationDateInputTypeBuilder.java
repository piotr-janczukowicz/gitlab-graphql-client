package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOncallRotationDateInputTypeBuilder {

    private String date;
    private String time;

    private GitLabOncallRotationDateInputTypeBuilder() {}

    public static GitLabOncallRotationDateInputTypeBuilder builder() {
        return new GitLabOncallRotationDateInputTypeBuilder();
    }

    public static GitLabOncallRotationDateInputTypeBuilder builder(final GitLabOncallRotationDateInputType from) {
        return new GitLabOncallRotationDateInputTypeBuilder()
                .date(from.date())
                .time(from.time());
    }

    public GitLabOncallRotationDateInputTypeBuilder date(final String date) {
        this.date = date;
        return this;
    }

    public GitLabOncallRotationDateInputTypeBuilder time(final String time) {
        this.time = time;
        return this;
    }

    public GitLabOncallRotationDateInputType build() {
        return new GitLabOncallRotationDateInputType(date, time);
    }
}
