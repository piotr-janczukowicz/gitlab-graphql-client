package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabFlowTypeSortTest extends AbstractClosedStringEnumTest<GitLabFlowTypeSort> {

    GitLabFlowTypeSortTest() {
        super(GitLabFlowTypeSort.class, GitLabFlowTypeSort::of, GitLabFlowTypeSort::value, "unknown-value");
    }
}
