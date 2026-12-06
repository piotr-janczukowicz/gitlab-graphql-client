package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDependencySortTest extends AbstractClosedStringEnumTest<GitLabDependencySort> {

    GitLabDependencySortTest() {
        super(GitLabDependencySort.class, GitLabDependencySort::of, GitLabDependencySort::value, "unknown-value");
    }
}
