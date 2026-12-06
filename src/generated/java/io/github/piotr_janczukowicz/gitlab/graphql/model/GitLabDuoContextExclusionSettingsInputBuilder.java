package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoContextExclusionSettingsInputBuilder {

    private List<String> exclusionRules;

    private GitLabDuoContextExclusionSettingsInputBuilder() {}

    public static GitLabDuoContextExclusionSettingsInputBuilder builder() {
        return new GitLabDuoContextExclusionSettingsInputBuilder();
    }

    public static GitLabDuoContextExclusionSettingsInputBuilder builder(final GitLabDuoContextExclusionSettingsInput from) {
        return new GitLabDuoContextExclusionSettingsInputBuilder()
                .exclusionRules(from.exclusionRules());
    }

    public GitLabDuoContextExclusionSettingsInputBuilder exclusionRules(final List<String> exclusionRules) {
        this.exclusionRules = exclusionRules;
        return this;
    }

    public GitLabDuoContextExclusionSettingsInput build() {
        return new GitLabDuoContextExclusionSettingsInput(exclusionRules);
    }
}
