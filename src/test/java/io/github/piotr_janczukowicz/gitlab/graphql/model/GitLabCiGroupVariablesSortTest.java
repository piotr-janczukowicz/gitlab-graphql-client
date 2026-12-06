package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiGroupVariablesSortTest extends AbstractClosedStringEnumTest<GitLabCiGroupVariablesSort> {

    GitLabCiGroupVariablesSortTest() {
        super(
                GitLabCiGroupVariablesSort.class,
                GitLabCiGroupVariablesSort::of,
                GitLabCiGroupVariablesSort::value,
                "unknown-value");
    }
}
