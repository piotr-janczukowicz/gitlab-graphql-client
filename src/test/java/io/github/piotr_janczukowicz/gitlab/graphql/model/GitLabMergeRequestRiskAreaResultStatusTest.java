package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeRequestRiskAreaResultStatusTest
        extends AbstractOpenStringEnumTest<GitLabMergeRequestRiskAreaResultStatus> {

    GitLabMergeRequestRiskAreaResultStatusTest() {
        super(
                GitLabMergeRequestRiskAreaResultStatus.class,
                GitLabMergeRequestRiskAreaResultStatus::of,
                GitLabMergeRequestRiskAreaResultStatus::value,
                "unknown-value",
                GitLabMergeRequestRiskAreaResultStatus.UNRECOGNIZED);
    }
}
