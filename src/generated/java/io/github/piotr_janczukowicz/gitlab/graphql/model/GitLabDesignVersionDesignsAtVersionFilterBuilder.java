package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDesignVersionDesignsAtVersionFilterBuilder {

    private List<String> filenames;
    private List<String> ids;

    private GitLabDesignVersionDesignsAtVersionFilterBuilder() {}

    public static GitLabDesignVersionDesignsAtVersionFilterBuilder builder() {
        return new GitLabDesignVersionDesignsAtVersionFilterBuilder();
    }

    public static GitLabDesignVersionDesignsAtVersionFilterBuilder builder(final GitLabDesignVersionDesignsAtVersionFilter from) {
        return new GitLabDesignVersionDesignsAtVersionFilterBuilder()
                .filenames(from.filenames())
                .ids(from.ids());
    }

    public GitLabDesignVersionDesignsAtVersionFilterBuilder filenames(final List<String> filenames) {
        this.filenames = filenames;
        return this;
    }

    public GitLabDesignVersionDesignsAtVersionFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabDesignVersionDesignsAtVersionFilter build() {
        return new GitLabDesignVersionDesignsAtVersionFilter(filenames, ids);
    }
}
