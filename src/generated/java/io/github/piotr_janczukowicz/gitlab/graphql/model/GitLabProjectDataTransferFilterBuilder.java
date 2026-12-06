package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectDataTransferFilterBuilder {

    private LocalDate from;
    private LocalDate to;

    private GitLabProjectDataTransferFilterBuilder() {}

    public static GitLabProjectDataTransferFilterBuilder builder() {
        return new GitLabProjectDataTransferFilterBuilder();
    }

    public static GitLabProjectDataTransferFilterBuilder builder(final GitLabProjectDataTransferFilter source) {
        return new GitLabProjectDataTransferFilterBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitLabProjectDataTransferFilterBuilder from(final LocalDate from) {
        this.from = from;
        return this;
    }

    public GitLabProjectDataTransferFilterBuilder to(final LocalDate to) {
        this.to = to;
        return this;
    }

    public GitLabProjectDataTransferFilter build() {
        return new GitLabProjectDataTransferFilter(from, to);
    }
}
