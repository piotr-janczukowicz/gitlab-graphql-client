package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCdRolloutStatusTest extends AbstractClosedStringEnumTest<GitLabCdRolloutStatus> {

    GitLabCdRolloutStatusTest() {
        super(GitLabCdRolloutStatus.class, GitLabCdRolloutStatus::of, GitLabCdRolloutStatus::value, "unknown-value");
    }
}
