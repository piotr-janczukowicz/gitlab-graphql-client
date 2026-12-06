package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabTestCaseStatusTest extends AbstractOpenStringEnumTest<GitLabTestCaseStatus> {

    GitLabTestCaseStatusTest() {
        super(
                GitLabTestCaseStatus.class,
                GitLabTestCaseStatus::of,
                GitLabTestCaseStatus::value,
                "unknown-value",
                GitLabTestCaseStatus.UNRECOGNIZED);
    }
}
