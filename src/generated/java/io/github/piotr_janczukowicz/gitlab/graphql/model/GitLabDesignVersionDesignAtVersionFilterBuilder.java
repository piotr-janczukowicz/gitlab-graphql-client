package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDesignVersionDesignAtVersionFilterBuilder {

    private String designId;
    private String filename;
    private String id;

    private GitLabDesignVersionDesignAtVersionFilterBuilder() {}

    public static GitLabDesignVersionDesignAtVersionFilterBuilder builder() {
        return new GitLabDesignVersionDesignAtVersionFilterBuilder();
    }

    public static GitLabDesignVersionDesignAtVersionFilterBuilder builder(final GitLabDesignVersionDesignAtVersionFilter from) {
        return new GitLabDesignVersionDesignAtVersionFilterBuilder()
                .designId(from.designId())
                .filename(from.filename())
                .id(from.id());
    }

    public GitLabDesignVersionDesignAtVersionFilterBuilder designId(final String designId) {
        this.designId = designId;
        return this;
    }

    public GitLabDesignVersionDesignAtVersionFilterBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabDesignVersionDesignAtVersionFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDesignVersionDesignAtVersionFilter build() {
        return new GitLabDesignVersionDesignAtVersionFilter(designId, filename, id);
    }
}
