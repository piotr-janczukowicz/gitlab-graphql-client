package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabFindingReportsComparerStatusTest extends AbstractOpenStringEnumTest<GitLabFindingReportsComparerStatus> {

    GitLabFindingReportsComparerStatusTest() {
        super(
                GitLabFindingReportsComparerStatus.class,
                GitLabFindingReportsComparerStatus::of,
                GitLabFindingReportsComparerStatus::value,
                "unknown-value",
                GitLabFindingReportsComparerStatus.UNRECOGNIZED);
    }
}
