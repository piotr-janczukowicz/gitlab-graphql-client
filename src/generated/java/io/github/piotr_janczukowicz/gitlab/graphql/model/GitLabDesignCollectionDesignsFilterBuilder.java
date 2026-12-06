package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDesignCollectionDesignsFilterBuilder {

    private String atVersion;
    private List<String> filenames;
    private List<String> ids;

    private GitLabDesignCollectionDesignsFilterBuilder() {}

    public static GitLabDesignCollectionDesignsFilterBuilder builder() {
        return new GitLabDesignCollectionDesignsFilterBuilder();
    }

    public static GitLabDesignCollectionDesignsFilterBuilder builder(final GitLabDesignCollectionDesignsFilter from) {
        return new GitLabDesignCollectionDesignsFilterBuilder()
                .atVersion(from.atVersion())
                .filenames(from.filenames())
                .ids(from.ids());
    }

    public GitLabDesignCollectionDesignsFilterBuilder atVersion(final String atVersion) {
        this.atVersion = atVersion;
        return this;
    }

    public GitLabDesignCollectionDesignsFilterBuilder filenames(final List<String> filenames) {
        this.filenames = filenames;
        return this;
    }

    public GitLabDesignCollectionDesignsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabDesignCollectionDesignsFilter build() {
        return new GitLabDesignCollectionDesignsFilter(atVersion, filenames, ids);
    }
}
