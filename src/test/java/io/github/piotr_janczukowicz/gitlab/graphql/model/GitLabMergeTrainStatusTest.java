package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMergeTrainStatusTest extends AbstractClosedStringEnumTest<GitLabMergeTrainStatus> {

    GitLabMergeTrainStatusTest() {
        super(GitLabMergeTrainStatus.class, GitLabMergeTrainStatus::of, GitLabMergeTrainStatus::value, "unknown-value");
    }
}
