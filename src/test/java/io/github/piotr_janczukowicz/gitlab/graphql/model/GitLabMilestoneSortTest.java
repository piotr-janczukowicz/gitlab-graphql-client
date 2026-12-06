package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMilestoneSortTest extends AbstractClosedStringEnumTest<GitLabMilestoneSort> {

    GitLabMilestoneSortTest() {
        super(GitLabMilestoneSort.class, GitLabMilestoneSort::of, GitLabMilestoneSort::value, "unknown-value");
    }
}
