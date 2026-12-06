package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabTimestampRangeBuilder {

    private Instant start;
    private Instant end;

    private GitLabTimestampRangeBuilder() {}

    public static GitLabTimestampRangeBuilder builder() {
        return new GitLabTimestampRangeBuilder();
    }

    public static GitLabTimestampRangeBuilder builder(final GitLabTimestampRange from) {
        return new GitLabTimestampRangeBuilder()
                .start(from.start())
                .end(from.end());
    }

    public GitLabTimestampRangeBuilder start(final Instant start) {
        this.start = start;
        return this;
    }

    public GitLabTimestampRangeBuilder end(final Instant end) {
        this.end = end;
        return this;
    }

    public GitLabTimestampRange build() {
        return new GitLabTimestampRange(start, end);
    }
}
