package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCommitActionModeTest extends AbstractClosedStringEnumTest<GitLabCommitActionMode> {

    GitLabCommitActionModeTest() {
        super(GitLabCommitActionMode.class, GitLabCommitActionMode::of, GitLabCommitActionMode::value, "unknown-value");
    }
}
