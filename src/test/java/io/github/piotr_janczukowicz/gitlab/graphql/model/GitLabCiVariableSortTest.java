package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiVariableSortTest extends AbstractClosedStringEnumTest<GitLabCiVariableSort> {

    GitLabCiVariableSortTest() {
        super(GitLabCiVariableSort.class, GitLabCiVariableSort::of, GitLabCiVariableSort::value, "unknown-value");
    }
}
