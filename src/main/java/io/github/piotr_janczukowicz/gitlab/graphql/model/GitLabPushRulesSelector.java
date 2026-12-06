package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPushRulesSelector {

    @Nullable String authorEmailRegex();

    @Nullable String branchNameRegex();

    boolean commitCommitterCheck();

    boolean commitCommitterNameCheck();

    @Nullable String commitMessageNegativeRegex();

    @Nullable String commitMessageRegex();

    @Nullable Boolean denyDeleteTag();

    @Nullable String fileNameRegex();

    @Nullable Integer maxFileSize();

    @Nullable Boolean memberCheck();

    @Nullable Boolean preventSecrets();

    boolean rejectNonDcoCommits();

    boolean rejectUnsignedCommits();
}
