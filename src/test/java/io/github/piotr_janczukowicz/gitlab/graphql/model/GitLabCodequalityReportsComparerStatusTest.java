package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCodequalityReportsComparerStatusTest
        extends AbstractOpenStringEnumTest<GitLabCodequalityReportsComparerStatus> {

    GitLabCodequalityReportsComparerStatusTest() {
        super(
                GitLabCodequalityReportsComparerStatus.class,
                GitLabCodequalityReportsComparerStatus::of,
                GitLabCodequalityReportsComparerStatus::value,
                "unknown-value",
                GitLabCodequalityReportsComparerStatus.UNRECOGNIZED);
    }
}
