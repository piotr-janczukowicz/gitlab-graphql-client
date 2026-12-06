package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabRequirementLegacyFilterInputBuilder {

    private List<String> legacyIids;

    private GitLabRequirementLegacyFilterInputBuilder() {}

    public static GitLabRequirementLegacyFilterInputBuilder builder() {
        return new GitLabRequirementLegacyFilterInputBuilder();
    }

    public static GitLabRequirementLegacyFilterInputBuilder builder(final GitLabRequirementLegacyFilterInput from) {
        return new GitLabRequirementLegacyFilterInputBuilder()
                .legacyIids(from.legacyIids());
    }

    public GitLabRequirementLegacyFilterInputBuilder legacyIids(final List<String> legacyIids) {
        this.legacyIids = legacyIids;
        return this;
    }

    public GitLabRequirementLegacyFilterInput build() {
        return new GitLabRequirementLegacyFilterInput(legacyIids);
    }
}
