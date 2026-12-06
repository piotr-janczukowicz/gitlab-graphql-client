package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupDataTransferFilterBuilder {

    private LocalDate from;
    private LocalDate to;

    private GitLabGroupDataTransferFilterBuilder() {}

    public static GitLabGroupDataTransferFilterBuilder builder() {
        return new GitLabGroupDataTransferFilterBuilder();
    }

    public static GitLabGroupDataTransferFilterBuilder builder(final GitLabGroupDataTransferFilter source) {
        return new GitLabGroupDataTransferFilterBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitLabGroupDataTransferFilterBuilder from(final LocalDate from) {
        this.from = from;
        return this;
    }

    public GitLabGroupDataTransferFilterBuilder to(final LocalDate to) {
        this.to = to;
        return this;
    }

    public GitLabGroupDataTransferFilter build() {
        return new GitLabGroupDataTransferFilter(from, to);
    }
}
