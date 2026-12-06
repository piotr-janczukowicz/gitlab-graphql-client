package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabTimeframeBuilder {

    private LocalDate start;
    private LocalDate end;

    private GitLabTimeframeBuilder() {}

    public static GitLabTimeframeBuilder builder() {
        return new GitLabTimeframeBuilder();
    }

    public static GitLabTimeframeBuilder builder(final GitLabTimeframe from) {
        return new GitLabTimeframeBuilder()
                .start(from.start())
                .end(from.end());
    }

    public GitLabTimeframeBuilder start(final LocalDate start) {
        this.start = start;
        return this;
    }

    public GitLabTimeframeBuilder end(final LocalDate end) {
        this.end = end;
        return this;
    }

    public GitLabTimeframe build() {
        return new GitLabTimeframe(start, end);
    }
}
